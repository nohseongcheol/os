#!/usr/bin/env python3
"""fsync, 재부팅, 미동기화 손실, 손상 보존본 회피, 다른 디스크 비변경을 검사한다."""
import hashlib
import importlib.util
import json
from pathlib import Path
import struct
import tempfile
from 사용자통신시험 import 가상기계

Posición = Path(__file__).resolve().parents[1]
명세 = importlib.util.spec_from_file_location('매체도구', Posición / 'Ferramientes/저장매체만들기.py')
매체도구 = importlib.util.module_from_spec(명세)
명세.loader.exec_module(매체도구)

def Editar(máquina, Conteníu):
    Executar_2 = len(máquina.기록)
    máquina.직렬.sendall(('edit note.txt\n' + Conteníu + '\n.save\n').encode())
    return máquina.기다림('jkoros> ', Executar_2)

def 실행():
    resultáu = {}
    with tempfile.TemporaryDirectory(prefix='jkoros-store-') as 임시:
        매체 = Path(임시) / 'files.img'
        매체도구.만들기(매체)
        máquina = 가상기계(Posición / 'build/kernel.elf', 저장매체=매체)
        try:
            máquina.Comandu('run posixstore', ['POSIX FSYNC PASS', 'Exit: 0'])
            Editar(máquina, 'generation-one')
            máquina.Comandu('sync', ['Sync: 0'])
            Editar(máquina, 'generation-two')
            máquina.Comandu('sync', ['Sync: 0'])
            Editar(máquina, 'unsynced-three')
            resultáu['save'] = máquina.기록.decode('utf-8', 'replace')
        finally:
            máquina.Zarrar()
        máquina = 가상기계(Posición / 'build/kernel.iso', 'iso', 저장매체=매체)
        try:
            Salida = máquina.Comandu('cat note.txt', ['generation-two'])
            assert 'unsynced-three' not in Salida
            máquina.Comandu('cat stored.txt', ['saved-from-C'])
            resultáu['restore'] = máquina.기록.decode('utf-8', 'replace')
        finally:
            máquina.Zarrar()
        자료 = bytearray(매체.read_bytes())
        세대들 = [struct.unpack_from('<I', 자료, (1 + 번호 * 259) * 512 + 4)[0] for 번호 in (0, 1)]
        최신 = 0 if 세대들[0] > 세대들[1] else 1
        자료[(1 + 최신 * 259 + 3) * 512] ^= 1
        매체.write_bytes(자료)
        máquina = 가상기계(Posición / 'build/kernel.elf', 저장매체=매체)
        try:
            máquina.Comandu('cat note.txt', ['generation-one'])
            máquina.Comandu('cat stored.txt', ['saved-from-C'])
            resultáu['checksum_fallback'] = máquina.기록.decode('utf-8', 'replace')
        finally:
            máquina.Zarrar()
        다른매체 = Path(임시) / 'foreign.img'
        다른매체.write_bytes(bytes([0x5a]) * (2048 * 512))
        이전 = hashlib.sha256(다른매체.read_bytes()).hexdigest()
        máquina = 가상기계(Posición / 'build/kernel.elf', 저장매체=다른매체)
        try:
            máquina.Comandu('sync', ['Sync: -19'])
        finally:
            máquina.Zarrar()
        assert hashlib.sha256(다른매체.read_bytes()).hexdigest() == 이전
        resultáu['foreign_disk_unchanged'] = True
    (Posición / 'build/보존시험.json').write_text(json.dumps(resultáu, ensure_ascii=False, indent=2))
    print('PASS: POSIX fsync/IDE 저장/ISO 재부팅/검사합 복구/다른 매체 비변경', flush=True)

if __name__ == '__main__':
    실행()
