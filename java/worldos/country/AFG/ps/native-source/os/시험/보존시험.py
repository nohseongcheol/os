#!/usr/bin/env python3
"""fsync, 재부팅, 미동기화 손실, 손상 보존본 회피, 다른 디스크 비변경을 검사한다."""
import hashlib
import importlib.util
import json
from pathlib import Path
import struct
import tempfile
from 사용자통신시험 import 가상기계

ځای = Path(__file__).resolve().parents[1]
명세 = importlib.util.spec_from_file_location('رسنۍ_توکى', ځای / 'توکي/저장매체만들기.py')
رسنۍ_توکى = importlib.util.module_from_spec(명세)
명세.loader.exec_module(رسنۍ_توکى)

def سمون_ارزښت(ماشين, منځپانګه_ارزښت):
    ځغلول = len(ماشين.خبرال_کیل)
    ماشين.직렬.sendall(('edit note.txt\n' + منځپانګه_ارزښت + '\n.save\n').encode())
    return ماشين.기다림('jkoros> ', ځغلول)

def 실행():
    نتيجه = {}
    with tempfile.TemporaryDirectory(prefix='jkoros-store-') as 임시:
        رسنۍ_ارزښت = Path(임시) / 'files.img'
        رسنۍ_توکى.만들기(رسنۍ_ارزښت)
        ماشين = 가상기계(ځای / 'build/kernel.elf', 저장매체=رسنۍ_ارزښت)
        try:
            ماشين.بولۍ('run posixstore', ['POSIX FSYNC PASS', 'Exit: 0'])
            سمون_ارزښت(ماشين, 'generation-one')
            ماشين.بولۍ('sync', ['Sync: 0'])
            سمون_ارزښت(ماشين, 'generation-two')
            ماشين.بولۍ('sync', ['Sync: 0'])
            سمون_ارزښت(ماشين, 'unsynced-three')
            نتيجه['save'] = ماشين.خبرال_کیل.decode('utf-8', 'replace')
        finally:
            ماشين.بندول()
        ماشين = 가상기계(ځای / 'build/kernel.iso', 'iso', 저장매체=رسنۍ_ارزښت)
        try:
            출력 = ماشين.بولۍ('cat note.txt', ['generation-two'])
            assert 'unsynced-three' not in 출력
            ماشين.بولۍ('cat stored.txt', ['saved-from-C'])
            نتيجه['restore'] = ماشين.خبرال_کیل.decode('utf-8', 'replace')
        finally:
            ماشين.بندول()
        اومتوک = bytearray(رسنۍ_ارزښت.read_bytes())
        세대들 = [struct.unpack_from('<I', اومتوک, (1 + لړیال * 259) * 512 + 4)[0] for لړیال in (0, 1)]
        최신 = 0 if 세대들[0] > 세대들[1] else 1
        اومتوک[(1 + 최신 * 259 + 3) * 512] ^= 1
        رسنۍ_ارزښت.write_bytes(اومتوک)
        ماشين = 가상기계(ځای / 'build/kernel.elf', 저장매체=رسنۍ_ارزښت)
        try:
            ماشين.بولۍ('cat note.txt', ['generation-one'])
            ماشين.بولۍ('cat stored.txt', ['saved-from-C'])
            نتيجه['checksum_fallback'] = ماشين.خبرال_کیل.decode('utf-8', 'replace')
        finally:
            ماشين.بندول()
        다른매체 = Path(임시) / 'foreign.img'
        다른매체.write_bytes(bytes([0x5a]) * (2048 * 512))
        이전 = hashlib.sha256(다른매체.read_bytes()).hexdigest()
        ماشين = 가상기계(ځای / 'build/kernel.elf', 저장매체=다른매체)
        try:
            ماشين.بولۍ('sync', ['Sync: -19'])
        finally:
            ماشين.بندول()
        assert hashlib.sha256(다른매체.read_bytes()).hexdigest() == 이전
        نتيجه['foreign_disk_unchanged'] = True
    (ځای / 'build/보존시험.json').write_text(json.dumps(نتيجه, ensure_ascii=False, indent=2))
    print('PASS: POSIX fsync/IDE خوندي_کړئ/ISO 재부팅/검사합 복구/다른 رسنۍ_ارزښت 비변경', flush=True)

if __name__ == '__main__':
    실행()
