#!/usr/bin/env python3
"""fsync, 재부팅, 미동기화 손실, 손상 보존본 회피, 다른 디스크 비변경을 검사한다."""
import hashlib
import importlib.util
import json
from pathlib import Path
import struct
import tempfile
from 사용자통신시험 import 가상기계

Аҭагылазаашьа = Path(__file__).resolve().parents[1]
명세 = importlib.util.spec_from_file_location('매체도구', Аҭагылазаашьа / 'Амаругақәа/저장매체만들기.py')
매체도구 = importlib.util.module_from_spec(명세)
명세.loader.exec_module(매체도구)

def Ариашара(기계, Иаҵанакуа):
    시작 = len(기계.기록)
    기계.직렬.sendall(('edit note.txt\n' + Иаҵанакуа + '\n.save\n').encode())
    return 기계.기다림('jkoros> ', 시작)

def 실행():
    Алҵшәа = {}
    with tempfile.TemporaryDirectory(prefix='jkoros-store-') as 임시:
        매체 = Path(임시) / 'files.img'
        매체도구.만들기(매체)
        기계 = 가상기계(Аҭагылазаашьа / 'build/kernel.elf', 저장매체=매체)
        try:
            기계.명령('run posixstore', ['POSIX FSYNC PASS', 'Exit: 0'])
            Ариашара(기계, 'generation-one')
            기계.명령('sync', ['Sync: 0'])
            Ариашара(기계, 'generation-two')
            기계.명령('sync', ['Sync: 0'])
            Ариашара(기계, 'unsynced-three')
            Алҵшәа['save'] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Аркра()
        기계 = 가상기계(Аҭагылазаашьа / 'build/kernel.iso', 'iso', 저장매체=매체)
        try:
            Аҭыгара = 기계.명령('cat note.txt', ['generation-two'])
            assert 'unsynced-three' not in Аҭыгара
            기계.명령('cat stored.txt', ['saved-from-C'])
            Алҵшәа['restore'] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Аркра()
        자료 = bytearray(매체.read_bytes())
        세대들 = [struct.unpack_from('<I', 자료, (1 + аиндекс * 259) * 512 + 4)[0] for аиндекс in (0, 1)]
        최신 = 0 if 세대들[0] > 세대들[1] else 1
        자료[(1 + 최신 * 259 + 3) * 512] ^= 1
        매체.write_bytes(자료)
        기계 = 가상기계(Аҭагылазаашьа / 'build/kernel.elf', 저장매체=매체)
        try:
            기계.명령('cat note.txt', ['generation-one'])
            기계.명령('cat stored.txt', ['saved-from-C'])
            Алҵшәа['checksum_fallback'] = 기계.기록.decode('utf-8', 'replace')
        finally:
            기계.Аркра()
        다른매체 = Path(임시) / 'foreign.img'
        다른매체.write_bytes(bytes([0x5a]) * (2048 * 512))
        이전 = hashlib.sha256(다른매체.read_bytes()).hexdigest()
        기계 = 가상기계(Аҭагылазаашьа / 'build/kernel.elf', 저장매체=다른매체)
        try:
            기계.명령('sync', ['Sync: -19'])
        finally:
            기계.Аркра()
        assert hashlib.sha256(다른매체.read_bytes()).hexdigest() == 이전
        Алҵшәа['foreign_disk_unchanged'] = True
    (Аҭагылазаашьа / 'build/보존시험.json').write_text(json.dumps(Алҵшәа, ensure_ascii=False, indent=2))
    print('PASS: POSIX fsync/IDE Аиқәырхара/ISO 재부팅/검사합 복구/다른 매체 비변경', flush=True)

if __name__ == '__main__':
    실행()
