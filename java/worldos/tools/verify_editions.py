#!/usr/bin/env python3
"""Validate packaging independence and compile every localized native header."""
from posix_interface import OPERATIONS
import hashlib
import json
from pathlib import Path
import subprocess
import tempfile
import zipfile
ROOT=Path(__file__).resolve().parents[1]
def main():
    editions=json.loads((ROOT/'editions.json').read_text(encoding='utf-8'))
    generated=json.loads((ROOT/'naming/generated-files.json').read_text(encoding='utf-8'))
    failures=[]
    for name,digest in generated.items():
        path=ROOT/name
        if path.is_symlink() or not path.is_file() or hashlib.sha256(path.read_bytes()).hexdigest()!=digest:failures.append(name)
    if failures:raise SystemExit('Generated sources changed or missing: '+repr(failures[:20]))
    for edition in editions:
        root=ROOT/edition['path']
        with zipfile.ZipFile(str(root/'build/edition.jar')) as archive:
            prefix=edition['main'].rsplit('.',1)[0].replace('.','/')+'/'
            classes=[name for name in archive.namelist() if name.endswith('.class')]
            if not classes or any(not name.startswith(prefix) for name in classes):raise AssertionError('Foreign or missing classes: '+edition['path'])
            if edition['main'].replace('.','/')+'.class' not in classes:raise AssertionError('Missing main: '+edition['path'])
    with tempfile.TemporaryDirectory(prefix='worldos-headers-') as temporary:
        filesystem=ROOT/'build/rootfs'
        cc1=next((filesystem/'usr/libexec/gcc').glob('*/*/cc1'))
        compiler_include=next((filesystem/'usr/lib/gcc').glob('*/*/include'))
        command=[str(filesystem/'lib/ld-musl-x86_64.so.1'),'--library-path',str(filesystem/'lib')+':'+str(filesystem/'usr/lib'),str(cc1),
                 '-std=c11','-quiet','-nostdinc','-isystem',str(compiler_include),'-isystem',str(filesystem/'usr/include'),
                 '-Werror=implicit-function-declaration','-fsyntax-only']
        seen = set()
        source = Path(temporary)/'header.c'
        for edition in editions:
            root = ROOT/edition['path']
            names = edition.get('posix_identifiers', edition['identifiers'])
            header = (root/edition['posix']).read_bytes()
            if header in seen: continue
            lines = ['#include "'+str(root/edition['posix'])+'"', 'void verify(void) {']
            for role,_ in OPERATIONS:
                lines.append('    (void)&'+names[role]+';')
            source.write_text('\n'.join(lines+['}'])+'\n', encoding='utf-8')
            subprocess.run(command+[str(source)],check=True)
            seen.add(header)
    report={'countries':len({e['country'] for e in editions}),'editions':len(editions),'isolated_jars':len(editions),'native_headers_compiled':len(editions),'distinct_headers_compiled':len(seen),'generated_files_verified':len(generated)}
    (ROOT/'build/edition-verification.json').write_text(json.dumps(report,indent=2)+'\n');print(json.dumps(report,indent=2))
if __name__=='__main__':main()
