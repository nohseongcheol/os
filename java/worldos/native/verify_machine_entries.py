"""Verify machine-entry source ownership and compare board function addresses in ARM64 objects."""
import argparse
from concurrent.futures import ThreadPoolExecutor
import hashlib
import json
from pathlib import Path
import re
import subprocess
import tempfile
from machine_entries import ALIAS, IMPORTS, candidate
from memory_entries import profiles

ROOT = Path(__file__).resolve().parents[1]
EXPORT = re.compile(r'^extern __typeof__\(([^()]+)\) (\w+) __attribute__\(\(alias\("([^"]+)"\)\)\);$', re.M)
INCLUDE = re.compile(rb'^\s*#\s*include\s*"([^"]+)"', re.M)


def inspect(folder):
    cfg = json.loads((folder/'native.json').read_bytes())
    root = folder/cfg['source']
    hashes = json.loads((folder/'native-generated.json').read_bytes())
    board = None
    total = 0
    for path in cfg['owned_files']:
        if not candidate(path):
            continue
        data = (root/path).read_bytes()
        if hashlib.sha256(data).hexdigest() != hashes.get(cfg['source']+'/'+path):
            raise ValueError('Owned source differs: '+str(root/path))
        if path.endswith('.h') and b'board_init' in data:
            if any(abi=='board_init' for _,abi in ALIAS.findall(data.decode())):
                raise ValueError('Machine function macro: '+str(root/path))
        if b'__typeof__(' not in data:
            continue
        pairs = EXPORT.findall(data.decode())
        if any(local!=target or abi in IMPORTS for local,abi,target in pairs):
            raise ValueError('Invalid ABI export: '+str(root/path))
        total += len(pairs)
        if any(abi=='board_init' for _,abi,_ in pairs):
            board = (root/path,[(local,abi) for local,abi,_ in pairs])
    if not board:
        raise ValueError('Missing board initialization: '+str(folder))
    expected = profiles().get(cfg['language'])
    if expected and not {(expected['fill'],'memset'),(expected['copy'],'memcpy')} <= set(board[1]):
        raise ValueError('Missing localized memory routine: '+str(board[0]))
    return total, board


def board_key(path):
    # Include all transitively used edition headers. Ignore absolute location
    # so independent files with identical inputs need only one compiler run.
    digest = hashlib.sha256()
    visited = set()
    def visit(current):
        current = current.resolve()
        if current in visited:
            return
        visited.add(current)
        data = current.read_bytes()
        digest.update(data+b'\0')
        for match in INCLUDE.finditer(data):
            visit(current.parent/match[1].decode())
    visit(path)
    return digest.digest()


def compile_board(board):
    source, pairs = board
    with tempfile.TemporaryDirectory() as tmp:
        obj = str(Path(tmp)/'board.o')
        subprocess.run(['clang','--target=aarch64-none-elf','-mcpu=cortex-a72','-ffreestanding',
                        '-fno-builtin','-Werror=implicit-function-declaration','-c',str(source),'-o',obj],check=True)
        symbols = {}
        for line in subprocess.check_output(['nm','-g','--defined-only',obj]).decode().splitlines():
            address, kind, symbol = line.split()
            if kind=='T':
                symbols[symbol] = address
        for local,abi in pairs:
            if local not in symbols or symbols[local]!=symbols.get(abi):
                raise ValueError('Missing or unequal function addresses: '+str(source)+' '+local+' / '+abi)
        memory = {abi:local for local,abi in pairs if abi in ('memset','memcpy')}
        if memory:
            test_memory(source, memory, Path(tmp))
    return len(pairs)


def test_memory(source, memory, folder):
    functions = []
    text = source.read_text()
    for abi in ('memset','memcpy'):
        name = memory[abi]
        match = re.search(r'^void \*'+re.escape(name)+r'\([^)]*\) \{.*?^\}',text,re.M|re.S)
        if not match:
            raise ValueError('Missing function body: '+name)
        functions.append(match[0])
    fixture = r'''#include <stddef.h>
FUNCTIONS
int main(void) {
    unsigned char dst[6] = {1, 2, 3, 4, 5, 6};
    const unsigned char src[4] = {9, 0, 127, 255};
    if (FILL(dst+1, 0x1ff, 4) != dst+1) return 1;
    if (dst[0]!=1 || dst[1]!=255 || dst[4]!=255 || dst[5]!=6) return 2;
    if (COPY(dst+1, src, 4) != dst+1) return 3;
    for (size_t i=0; i<4; ++i) if (dst[i+1] != src[i]) return 4;
    if (COPY(dst, src, 0)!=dst || FILL(dst, 0, 0)!=dst) return 5;
    return dst[0]!=1 || dst[5]!=6;
}
'''
    test = folder/'memory.c'
    test.write_text(fixture.replace('FUNCTIONS','\n'.join(functions))
                    .replace('COPY',memory['memcpy']).replace('FILL',memory['memset']))
    executable = str(folder/'memory-test')
    subprocess.run(['clang','-std=c11','-Werror','-fno-builtin',str(test),'-o',executable],check=True)
    subprocess.run([executable],check=True)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('editions',nargs='*')
    args = parser.parse_args()
    folders = [ROOT/'country'/name for name in args.editions] or sorted(
        p.parent for pattern in ('*/native.json','*/*/native.json') for p in (ROOT/'country').glob(pattern))
    boards = {}
    total = 0
    with ThreadPoolExecutor(max_workers=4) as workers:
        for count, board in workers.map(inspect,folders):
            total += count
            boards.setdefault(board_key(board[0]),board)
        addresses = sum(workers.map(compile_board,boards.values()))
    print(json.dumps(dict(editions=len(folders), compatibility_exports=total,
                          distinct_board_objects=len(boards), function_address_pairs=addresses),indent=2))


if __name__=='__main__':
    main()
