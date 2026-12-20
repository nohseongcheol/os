#!/usr/bin/env python3
"""fsync, 재부팅, 미동기화 손실, 손상 보존본 회피, 다른 디스크 비변경을 검사한다."""
import hashlib
import importlib.util
import json
from pathlib import Path
import struct
import tempfile
from 사용자통신시험 import 가상기계

støða = Path(__file__).resolve().parents[1]
명세 = importlib.util.spec_from_file_location('매체도구', støða / 'Tól/저장매체만들기.py')
매체도구 = importlib.util.module_from_spec(명세)
명세.loader.exec_module(매체도구)

def 편집(maskina, 내용):
    Koyr = len(maskina.기록)
    maskina.직렬.sendall(('edit note.txt\n' + 내용 + '\n.save\n').encode())
    return maskina.기다림('jkoros> ', Koyr)

def 실행():
    úrslit = {}
    with tempfile.TemporaryDirectory(prefix='jkoros-store-') as 임시:
        매체 = Path(임시) / 'files.img'
        매체도구.만들기(매체)
        maskina = 가상기계(støða / 'build/kernel.elf', 저장매체=매체)
        try:
            maskina.Stýriboð('run posixstore', ['POSIX FSYNC PASS', 'Exit: 0'])
            편집(maskina, 'generation-one')
            maskina.Stýriboð('sync', ['Sync: 0'])
            편집(maskina, 'generation-two')
            maskina.Stýriboð('sync', ['Sync: 0'])
            편집(maskina, 'unsynced-three')
            úrslit['save'] = maskina.기록.decode('utf-8', 'replace')
        finally:
            maskina.Lat_aftur()
        maskina = 가상기계(støða / 'build/kernel.iso', 'iso', 저장매체=매체)
        try:
            출력 = maskina.Stýriboð('cat note.txt', ['generation-two'])
            assert 'unsynced-three' not in 출력
            maskina.Stýriboð('cat stored.txt', ['saved-from-C'])
            úrslit['restore'] = maskina.기록.decode('utf-8', 'replace')
        finally:
            maskina.Lat_aftur()
        dáta = bytearray(매체.read_bytes())
        세대들 = [struct.unpack_from('<I', dáta, (1 + 번호 * 259) * 512 + 4)[0] for 번호 in (0, 1)]
        최신 = 0 if 세대들[0] > 세대들[1] else 1
        dáta[(1 + 최신 * 259 + 3) * 512] ^= 1
        매체.write_bytes(dáta)
        maskina = 가상기계(støða / 'build/kernel.elf', 저장매체=매체)
        try:
            maskina.Stýriboð('cat note.txt', ['generation-one'])
            maskina.Stýriboð('cat stored.txt', ['saved-from-C'])
            úrslit['checksum_fallback'] = maskina.기록.decode('utf-8', 'replace')
        finally:
            maskina.Lat_aftur()
        다른매체 = Path(임시) / 'foreign.img'
        다른매체.write_bytes(bytes([0x5a]) * (2048 * 512))
        이전 = hashlib.sha256(다른매체.read_bytes()).hexdigest()
        maskina = 가상기계(støða / 'build/kernel.elf', 저장매체=다른매체)
        try:
            maskina.Stýriboð('sync', ['Sync: -19'])
        finally:
            maskina.Lat_aftur()
        assert hashlib.sha256(다른매체.read_bytes()).hexdigest() == 이전
        úrslit['foreign_disk_unchanged'] = True
    (støða / 'build/보존시험.json').write_text(json.dumps(úrslit, ensure_ascii=False, indent=2))
    print('PASS: POSIX fsync/IDE Goym/ISO 재부팅/검사합 복구/다른 매체 비변경', flush=True)

if __name__ == '__main__':
    실행()
