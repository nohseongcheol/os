#!/usr/bin/env python3
"""fsync, 재부팅, 미동기화 손실, 손상 보존본 회피, 다른 디스크 비변경을 검사한다."""
import hashlib
import importlib.util
import json
from pathlib import Path
import struct
import tempfile
from 사용자통신시험 import 가상기계

pozicio = Path(__file__).resolve().parents[1]
명세 = importlib.util.spec_from_file_location('매체도구', pozicio / 'Iloj/저장매체만들기.py')
매체도구 = importlib.util.module_from_spec(명세)
명세.loader.exec_module(매체도구)

def Redakti(maŝino, enhavo):
    Ruli = len(maŝino.기록)
    maŝino.직렬.sendall(('edit note.txt\n' + enhavo + '\n.save\n').encode())
    return maŝino.기다림('jkoros> ', Ruli)

def 실행():
    rezulto = {}
    with tempfile.TemporaryDirectory(prefix='jkoros-store-') as 임시:
        매체 = Path(임시) / 'files.img'
        매체도구.만들기(매체)
        maŝino = 가상기계(pozicio / 'build/kernel.elf', 저장매체=매체)
        try:
            maŝino.Komando('run posixstore', ['POSIX FSYNC PASS', 'Exit: 0'])
            Redakti(maŝino, 'generation-one')
            maŝino.Komando('sync', ['Sync: 0'])
            Redakti(maŝino, 'generation-two')
            maŝino.Komando('sync', ['Sync: 0'])
            Redakti(maŝino, 'unsynced-three')
            rezulto['save'] = maŝino.기록.decode('utf-8', 'replace')
        finally:
            maŝino.Fermu()
        maŝino = 가상기계(pozicio / 'build/kernel.iso', 'iso', 저장매체=매체)
        try:
            Eligo = maŝino.Komando('cat note.txt', ['generation-two'])
            assert 'unsynced-three' not in Eligo
            maŝino.Komando('cat stored.txt', ['saved-from-C'])
            rezulto['restore'] = maŝino.기록.decode('utf-8', 'replace')
        finally:
            maŝino.Fermu()
        datumo = bytearray(매체.read_bytes())
        세대들 = [struct.unpack_from('<I', datumo, (1 + indekso * 259) * 512 + 4)[0] for indekso in (0, 1)]
        최신 = 0 if 세대들[0] > 세대들[1] else 1
        datumo[(1 + 최신 * 259 + 3) * 512] ^= 1
        매체.write_bytes(datumo)
        maŝino = 가상기계(pozicio / 'build/kernel.elf', 저장매체=매체)
        try:
            maŝino.Komando('cat note.txt', ['generation-one'])
            maŝino.Komando('cat stored.txt', ['saved-from-C'])
            rezulto['checksum_fallback'] = maŝino.기록.decode('utf-8', 'replace')
        finally:
            maŝino.Fermu()
        다른매체 = Path(임시) / 'foreign.img'
        다른매체.write_bytes(bytes([0x5a]) * (2048 * 512))
        이전 = hashlib.sha256(다른매체.read_bytes()).hexdigest()
        maŝino = 가상기계(pozicio / 'build/kernel.elf', 저장매체=다른매체)
        try:
            maŝino.Komando('sync', ['Sync: -19'])
        finally:
            maŝino.Fermu()
        assert hashlib.sha256(다른매체.read_bytes()).hexdigest() == 이전
        rezulto['foreign_disk_unchanged'] = True
    (pozicio / 'build/보존시험.json').write_text(json.dumps(rezulto, ensure_ascii=False, indent=2))
    print('PASS: POSIX fsync/IDE 저장/ISO 재부팅/kontrolsumo 복구/다른 매체 비변경', flush=True)

if __name__ == '__main__':
    실행()
