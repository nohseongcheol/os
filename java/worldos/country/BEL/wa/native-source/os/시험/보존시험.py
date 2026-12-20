#!/usr/bin/env python3
"""fsync, 재부팅, 미동기화 손실, 손상 보존본 회피, 다른 디스크 비변경을 검사한다."""
import hashlib
import importlib.util
import json
from pathlib import Path
import struct
import tempfile
from 사용자통신시험 import 가상기계

Eplaeçmint = Path(__file__).resolve().parents[1]
명세 = importlib.util.spec_from_file_location('매체도구', Eplaeçmint / 'Usteyes/저장매체만들기.py')
매체도구 = importlib.util.module_from_spec(명세)
명세.loader.exec_module(매체도구)

def 편집(machene, 내용):
    Enonder_2 = len(machene.기록)
    machene.직렬.sendall(('edit note.txt\n' + 내용 + '\n.save\n').encode())
    return machene.기다림('jkoros> ', Enonder_2)

def 실행():
    rizultat = {}
    with tempfile.TemporaryDirectory(prefix='jkoros-store-') as 임시:
        매체 = Path(임시) / 'files.img'
        매체도구.만들기(매체)
        machene = 가상기계(Eplaeçmint / 'build/kernel.elf', 저장매체=매체)
        try:
            machene.Comande('run posixstore', ['POSIX FSYNC PASS', 'Exit: 0'])
            편집(machene, 'generation-one')
            machene.Comande('sync', ['Sync: 0'])
            편집(machene, 'generation-two')
            machene.Comande('sync', ['Sync: 0'])
            편집(machene, 'unsynced-three')
            rizultat['save'] = machene.기록.decode('utf-8', 'replace')
        finally:
            machene.Clôre()
        machene = 가상기계(Eplaeçmint / 'build/kernel.iso', 'iso', 저장매체=매체)
        try:
            출력 = machene.Comande('cat note.txt', ['generation-two'])
            assert 'unsynced-three' not in 출력
            machene.Comande('cat stored.txt', ['saved-from-C'])
            rizultat['restore'] = machene.기록.decode('utf-8', 'replace')
        finally:
            machene.Clôre()
        자료 = bytearray(매체.read_bytes())
        세대들 = [struct.unpack_from('<I', 자료, (1 + 번호 * 259) * 512 + 4)[0] for 번호 in (0, 1)]
        최신 = 0 if 세대들[0] > 세대들[1] else 1
        자료[(1 + 최신 * 259 + 3) * 512] ^= 1
        매체.write_bytes(자료)
        machene = 가상기계(Eplaeçmint / 'build/kernel.elf', 저장매체=매체)
        try:
            machene.Comande('cat note.txt', ['generation-one'])
            machene.Comande('cat stored.txt', ['saved-from-C'])
            rizultat['checksum_fallback'] = machene.기록.decode('utf-8', 'replace')
        finally:
            machene.Clôre()
        다른매체 = Path(임시) / 'foreign.img'
        다른매체.write_bytes(bytes([0x5a]) * (2048 * 512))
        이전 = hashlib.sha256(다른매체.read_bytes()).hexdigest()
        machene = 가상기계(Eplaeçmint / 'build/kernel.elf', 저장매체=다른매체)
        try:
            machene.Comande('sync', ['Sync: -19'])
        finally:
            machene.Clôre()
        assert hashlib.sha256(다른매체.read_bytes()).hexdigest() == 이전
        rizultat['foreign_disk_unchanged'] = True
    (Eplaeçmint / 'build/보존시험.json').write_text(json.dumps(rizultat, ensure_ascii=False, indent=2))
    print('PASS: POSIX fsync/IDE 저장/ISO 재부팅/검사합 복구/다른 매체 비변경', flush=True)

if __name__ == '__main__':
    실행()
