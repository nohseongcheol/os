#!/usr/bin/env python3
"""Inventory Korean code identifiers and path components in each shipped edition."""
import argparse
from concurrent.futures import ThreadPoolExecutor
import csv
import hashlib
import fcntl
import json
from pathlib import Path
import re
import sys
import sqlite3

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT/'native'))
from generate import identifiers

HANGUL = re.compile(r'[\u1100-\u11ff\u3131-\u318e\ua960-\ua97f\uac00-\ud7ff]')
C_TYPES = {'.c','.cpp','.h','.java'}
CODE_TYPES = C_TYPES | {'.py','.s','.S','.sh','.mk','.ld'}
FIELDS = ('edition','language','layer','korean_identifiers','korean_filenames','korean_directories',
          'example_identifier','example_file','example_directory','tracked_files_verified')


def code_kind(name, data):
    if name.name == 'Makefile':
        return '.mk'
    if name.suffix == '.inc':
        return '.c'
    if name.suffix:
        return name.suffix
    first = data.partition(b'\n')[0]
    if first.startswith(b'#!'):
        if b'python' in first:
            return '.py'
        if re.search(rb'(?:/|\s)(?:ba|da|a)?sh(?:\s|$)', first):
            return '.sh'
    if name.name == 'profile' and name.parent.name == 'runtime':
        return '.sh'
    return ''


def korean_identifiers(kind, data):
    source = data.decode('utf-8')
    tokens = []
    if HANGUL.search(source):
        if kind in ('.sh','.mk'):
            body = re.sub(r'(?m)(?:^|\s)#.*$', '', source)
            tokens = re.findall(r'(?m)^\s*(?:export\s+|local\s+|readonly\s+)?([\w]+)\s*(?:\(\)|[:+?]?=)',body)
            tokens += re.findall(r'\$[{(]?([\w]+)', body)
            if kind == '.mk':
                tokens += re.findall(r'(?m)^([\w-]+)\s*:(?!=)', body)
        elif kind in ('.s','.S','.ld'):
            body = re.sub(r'/\*[\s\S]*?\*/|//[^\n]*|^[ \t]*[@#;][^\n]*|"(?:\\.|[^"\\])*"', '', source, flags=re.M)
            tokens = re.findall(r'[\w$]+', body)
        else:
            tokens = identifiers('source'+kind, source)
    return frozenset(t for t in tokens if HANGUL.search(t))


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('output', type=Path)
    parser.add_argument('--layer', choices=('native','hosted','all'), default='all')
    args = parser.parse_args()
    (ROOT/'build').mkdir(exist_ok=True)
    guard = (ROOT/'build/native-residual-names.lock').open('a')
    fcntl.flock(guard,fcntl.LOCK_SH)
    cache_path = ROOT/'build/korean-identifier-cache.sqlite'
    cache = sqlite3.connect(str(cache_path))
    cache.execute('CREATE TABLE IF NOT EXISTS code (kind TEXT, digest TEXT, words TEXT, PRIMARY KEY (kind,digest))')
    by_blob = {(kind,digest):frozenset(words.split()) for kind,digest,words in cache.execute('SELECT kind,digest,words FROM code')}
    pending = []
    readers = ThreadPoolExecutor(max_workers=16)
    def checkpoint():
        cache.executemany('INSERT OR IGNORE INTO code VALUES (?,?,?)', pending)
        cache.commit()
        pending.clear()
    def inspect(folder, entries, layer, language):
        words, files, directories = set(), set(), set()
        def read_owned(rel):
            source_file = folder/rel
            if source_file.is_symlink():
                raise ValueError('Owned source is a symlink: '+str(source_file))
            data = source_file.read_bytes()
            if hashlib.sha256(data).hexdigest() != entries[rel]:
                raise ValueError('Source hash mismatch in '+str(source_file))
            return data
        for rel, data in zip(entries, readers.map(read_owned, entries)):
            name = Path(rel)
            expected = entries[rel]
            if HANGUL.search(name.name):
                files.add(name.name)
            directories.update(p for p in name.parts[:-1] if HANGUL.search(p))
            if name.suffix and name.suffix not in CODE_TYPES and name.suffix != '.inc':
                continue
            kind = code_kind(name, data)
            if kind not in CODE_TYPES:
                continue
            key = (kind, expected)
            if key not in by_blob:
                by_blob[key] = korean_identifiers(kind, data)
                pending.append((key[0],key[1],' '.join(sorted(by_blob[key]))))
            words.update(by_blob[key])
        return [str(folder.relative_to(ROOT)), language, layer, len(words), len(files), len(directories),
                min(words, default=''), min(files, default=''), min(directories, default=''), len(entries)]

    rows = []
    native_configs = sorted((ROOT/'country').glob('*/native.json'))+sorted((ROOT/'country').glob('*/*/native.json'))
    for f in native_configs if args.layer != 'hosted' else ():
        config = json.loads(f.read_text()); entries = json.loads((f.parent/'native-generated.json').read_text())
        rows.append(inspect(f.parent, entries, 'native', config['language']))
        if len(rows) % 25 == 0:
            checkpoint()
        if len(rows) % 100 == 0:
            print('Audited',len(rows),'native editions',flush=True)
    groups = {}
    for path, digest in json.loads((ROOT/'naming/generated-files.json').read_text()).items():
        parts = Path(path).parts
        groups.setdefault(parts[:3], {})[str(Path(*parts[3:]))] = digest
    for parts, entries in sorted(groups.items()) if args.layer != 'native' else ():
        rows.append(inspect(ROOT.joinpath(*parts), entries, 'hosted', parts[2]))
    checkpoint()
    readers.shutdown()
    cache.close()
    with args.output.open('w', encoding='utf-8', newline='') as stream:
        writer=csv.writer(stream, delimiter='\t', lineterminator='\n')
        writer.writerow(FIELDS); writer.writerows(rows)
    print('Audited',len(rows),'edition layers and',len(by_blob),'distinct code blobs',flush=True)

if __name__ == '__main__':
    main()
