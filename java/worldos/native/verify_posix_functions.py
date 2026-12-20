"""Cross-compile distinct standalone POSIX sources with each edition's headers."""
import argparse
from concurrent.futures import ThreadPoolExecutor
import hashlib
import json
import os
from pathlib import Path
import re
import subprocess
from posix_bodies import FILE, NET

ROOT = Path(__file__).resolve().parents[1]


def inspect(folder, seen):
    config = json.loads((folder/'native.json').read_bytes())
    root = folder/config['source']
    manifest = json.loads((folder/'native-generated.json').read_bytes())
    sources = {p:(root/p).read_bytes() for p in config['owned_files']
               if p.startswith('posix-kor/') and p.endswith(('.h','.c'))}
    for path, data in sources.items():
        if hashlib.sha256(data).hexdigest()!=manifest.get(config['source']+'/'+path):
            raise ValueError('Source digest mismatch: '+str(root/path))
    jobs = []
    count = 0
    for arm in (False,True):
        units = {p:data for p,data in sources.items() if ('/arm64-native/' in p) == arm}
        headers = {p:data for p,data in units.items() if p.endswith('.h')}
        context = hashlib.sha256()
        extra = {}
        if arm:
            for p, data in units.items():
                if not p.endswith('.c'): continue
                for filename in re.findall(rb'^#include "([^"/]+\.h)"',data,re.M):
                    suffix = '/'+filename.decode()
                    if any(k.endswith(suffix) for k in headers): continue
                    matches = [k for k in config['owned_files'] if k.startswith('platforms/rpi4-native/') and k.endswith(suffix)]
                    if len(matches)==1: extra[matches[0]] = (root/matches[0]).read_bytes()
            headers.update(extra)
        for p, data in sorted(headers.items()):
            context.update(p.encode()+b'\0'+data+b'\0')
            if re.search(rb'^#define\s+\S+\s+(?:'+('|'.join(FILE+NET).encode())+rb'|pk_\w+)\s*$',data,re.M):
                raise ValueError('Found a function alias in '+str(root/p))
        for p, data in units.items():
            if not p.endswith('.c'): continue
            if arm and re.search(rb'^#include "[^"]+\.c"',data,re.M): continue
            if not arm and b'\nint open(' not in data and b'\nint socket(' not in data: continue
            count += 1
            digest = hashlib.sha256(context.digest()+p.encode()+b'\0'+data).digest()
            if digest in seen: continue
            seen.add(digest)
            incl = re.search(rb'^#include [<"]([^<>"/]+)[>"]',data,re.M)
            header = next(k for k in headers if incl and k.endswith('/'+incl[1].decode()))
            cmd = ['clang','-target','aarch64-none-elf' if arm else 'i386-none-elf',
                   '-ffreestanding','-fno-builtin','-std=c11','-Werror=implicit-function-declaration',
                   '-I',str((root/header).parent)]
            for k in extra: cmd.extend(['-I',str((root/k).parent)])
            cmd.extend(['-c',str(root/p),'-o',os.devnull])
            jobs.append(cmd)
    if count!=4: raise ValueError('Unexpected POSIX translation units: '+str(folder)+' '+str(count))
    return jobs


def compile_unit(cmd):
    result = subprocess.run(cmd,stdout=subprocess.PIPE,stderr=subprocess.STDOUT)
    return result.stdout.decode() if result.returncode else None


if __name__ == '__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('editions',nargs='*')
    args=parser.parse_args()
    editions = [ROOT/'country'/e for e in args.editions] or sorted(p.parent for pattern in
        ('*/native.json','*/*/native.json') for p in (ROOT/'country').glob(pattern))
    seen=set()
    jobs=[]
    for folder in editions: jobs.extend(inspect(folder,seen))
    with ThreadPoolExecutor(max_workers=4) as pool: failures=[f for f in pool.map(compile_unit,jobs) if f]
    report = dict(editions=len(editions), translation_units=len(editions)*4, distinct_compilations=len(jobs),
                  failures=failures)
    print(json.dumps(report,indent=2,ensure_ascii=False))
    raise SystemExit(bool(failures))
