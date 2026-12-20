#!/usr/bin/env python3
"""fsync, 재부팅, 미동기화 손실, 손상 보존본 회피, 다른 디스크 비변경을 검사한다."""
import hashlib
import importlib.util
import json
from pathlib import Path
import struct
import tempfile
from 사용자통신시험 import 가상기계

poziciono = Path(__file__).resolve().parents[1]
명세 = importlib.util.spec_from_file_location('매체도구', poziciono / 'Utensili/저장매체만들기.py')
매체도구 = importlib.util.module_from_spec(명세)
명세.loader.exec_module(매체도구)

def 편집(mashino, kontenajo):
    시작 = len(mashino.기록)
    mashino.직렬.sendall(('edit note.txt\n' + kontenajo + '\n.save\n').encode())
    return mashino.기다림('jkoros> ', 시작)

def 실행():
    rezultajo = {}
    with tempfile.TemporaryDirectory(prefix='jkoros-store-') as 임시:
        매체 = Path(임시) / 'files.img'
        매체도구.만들기(매체)
        mashino = 가상기계(poziciono / 'build/kernel.elf', 저장매체=매체)
        try:
            mashino.명령('run posixstore', ['POSIX FSYNC PASS', 'Exit: 0'])
            편집(mashino, 'generation-one')
            mashino.명령('sync', ['Sync: 0'])
            편집(mashino, 'generation-two')
            mashino.명령('sync', ['Sync: 0'])
            편집(mashino, 'unsynced-three')
            rezultajo['save'] = mashino.기록.decode('utf-8', 'replace')
        finally:
            mashino.Klozez()
        mashino = 가상기계(poziciono / 'build/kernel.iso', 'iso', 저장매체=매체)
        try:
            출력 = mashino.명령('cat note.txt', ['generation-two'])
            assert 'unsynced-three' not in 출력
            mashino.명령('cat stored.txt', ['saved-from-C'])
            rezultajo['restore'] = mashino.기록.decode('utf-8', 'replace')
        finally:
            mashino.Klozez()
        datumi = bytearray(매체.read_bytes())
        세대들 = [struct.unpack_from('<I', datumi, (1 + 번호 * 259) * 512 + 4)[0] for 번호 in (0, 1)]
        최신 = 0 if 세대들[0] > 세대들[1] else 1
        datumi[(1 + 최신 * 259 + 3) * 512] ^= 1
        매체.write_bytes(datumi)
        mashino = 가상기계(poziciono / 'build/kernel.elf', 저장매체=매체)
        try:
            mashino.명령('cat note.txt', ['generation-one'])
            mashino.명령('cat stored.txt', ['saved-from-C'])
            rezultajo['checksum_fallback'] = mashino.기록.decode('utf-8', 'replace')
        finally:
            mashino.Klozez()
        다른매체 = Path(임시) / 'foreign.img'
        다른매체.write_bytes(bytes([0x5a]) * (2048 * 512))
        이전 = hashlib.sha256(다른매체.read_bytes()).hexdigest()
        mashino = 가상기계(poziciono / 'build/kernel.elf', 저장매체=다른매체)
        try:
            mashino.명령('sync', ['Sync: -19'])
        finally:
            mashino.Klozez()
        assert hashlib.sha256(다른매체.read_bytes()).hexdigest() == 이전
        rezultajo['foreign_disk_unchanged'] = True
    (poziciono / 'build/보존시험.json').write_text(json.dumps(rezultajo, ensure_ascii=False, indent=2))
    print('PASS: POSIX fsync/IDE 저장/ISO 재부팅/검사합 복구/다른 매체 비변경', flush=True)

if __name__ == '__main__':
    실행()
