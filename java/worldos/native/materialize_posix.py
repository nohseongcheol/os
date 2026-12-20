"""Update existing standalone editions from their actual, owned native interfaces."""
import argparse
import fcntl
import os
import tempfile
import hashlib
import json
from pathlib import Path
from concurrent.futures import ThreadPoolExecutor
from functools import partial
import machine_entries
import memory_entries
from posix_bodies import implement, KOREAN_GUEST_FIXTURES

ROOT = Path(__file__).resolve().parents[1]


def atomic(path, data):
    with tempfile.NamedTemporaryFile(dir=str(path.parent),delete=False) as staged:
        temp = Path(staged.name)
        try:
            os.fchmod(staged.fileno(), path.stat().st_mode & 0o777 if path.exists() else 0o644)
            staged.write(data)
            staged.flush()
            os.replace(str(temp),str(path))
        finally:
            if temp.exists(): temp.unlink()


def publish(folder, records, journal):
    stamp = folder/'native-generated.json'
    manifest = json.loads(stamp.read_bytes())
    writes = {}
    for key, (original, text) in records.items():
        path = folder/key
        path.resolve().relative_to(folder.resolve())
        data = text.encode()
        target = hashlib.sha256(data).hexdigest()
        if key not in manifest or manifest[key] not in (original,target):
            raise ValueError('Manifest changed independently: '+key)
        current = hashlib.sha256(path.read_bytes()).hexdigest()
        if current == original: writes[path] = data
        elif current != target: raise ValueError('Source changed independently: '+str(path))
        manifest[key] = target
    for path,data in writes.items(): atomic(path,data)
    atomic(stamp,(json.dumps(manifest,ensure_ascii=False,indent=2)+'\n').encode())
    journal.unlink()


def update(folder, apply):
    directory = os.open(str(folder),os.O_RDONLY)
    try:
        fcntl.flock(directory,fcntl.LOCK_EX if apply else fcntl.LOCK_SH)
        return update_locked(folder,apply)
    finally:
        os.close(directory)


def update_locked(folder, apply):
    journal = folder/'.posix-update.json'
    if journal.exists():
        if not apply: raise ValueError('Interrupted update; resume with --apply in '+str(folder))
        publish(folder,json.loads(journal.read_bytes()),journal)
    config = json.loads((folder/'native.json').read_bytes())
    manifest = json.loads((folder/'native-generated.json').read_bytes())
    root = folder/config['source']
    before = {p:(root/p).read_bytes() for p in config['owned_files']
              if (p.startswith('posix-kor/') and p.endswith(('.h','.c'))) or
              machine_entries.candidate(p) or (config['language']=='ko' and p in KOREAN_GUEST_FIXTURES)}
    after = before.copy()
    implement(after,config['identifiers'],config['language'])
    machine_entries.implement(after)
    memory_entries.implement(after,config['language'])
    changed = {}
    for path, data in after.items():
        if data == before[path]: continue
        key = config['source']+'/'+path
        if hashlib.sha256(before[path]).hexdigest() != manifest.get(key):
            raise ValueError('Changed independently: '+str(root/path))
        changed[key] = (manifest[key],data.decode())
    if changed and apply:
        atomic(journal,json.dumps(changed,ensure_ascii=False).encode())
        publish(folder,changed,journal)
    return len(changed)


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--apply',action='store_true')
    parser.add_argument('--jobs', type=int, choices=range(1, 9), default=1)
    parser.add_argument('editions',nargs='*')
    args = parser.parse_args()
    editions = [ROOT/'country'/e for e in args.editions] or sorted(
        path.parent for pattern in ('*/native.json','*/*/native.json') for path in (ROOT/'country').glob(pattern))
    touched = 0
    files = 0
    with ThreadPoolExecutor(max_workers=args.jobs) as workers:
        for i,count in enumerate(workers.map(partial(update,apply=args.apply),editions),1):
            touched += bool(count)
            files += count
            if i % 100 == 0:
                print(f'{i}/{len(editions)} editions checked', flush=True)
    print(f'{len(editions)} editions checked, {touched} editions with changes, {files} files')
