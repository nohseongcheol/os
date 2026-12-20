#!/usr/bin/env python3
"""òste libc 없이 연결한 한국어 C 프로그램을 실제 ring 3에서 실행한다."""
import json
from pathlib import Path
import socket
import threading
from 사용자통신시험 import 가상기계

Posicion = Path(__file__).resolve().parents[1]

def 실행():
    resultat = {}
    Servidor = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
    Servidor.bind(('127.0.0.1', 0))
    Servidor.settimeout(0.1)
    Numèro_de_pòrt = Servidor.getsockname()[1]
    받은자료 = []
    끝냄 = threading.Event()
    def 되보내기():
        while not 끝냄.is_set():
            try:
                자료, Adreça = Servidor.recvfrom(4096)
            except socket.timeout:
                continue
            받은자료.append(자료)
            Servidor.sendto(자료, Adreça)
    일꾼 = threading.Thread(target=되보내기, daemon=True)
    일꾼.start()
    try:
        for 종류 in ('elf', 'iso'):
            maquina = 가상기계(Posicion / ('build/kernel.' + 종류), 종류)
            try:
                for 반복 in range(2):
                    maquina.Comanda('run posixcheck check', ['POSIX FILE CHECK PASS', 'Korean identifiers and C ABI PASS', 'Exit: 0'])
                    maquina.Comanda('run posixudp ' + str(Numèro_de_pòrt), ['POSIX UDP CHECK PASS', 'Exit: 0'])
                Executar_2 = len(maquina.기록)
                maquina.직렬.sendall(b'run posixinput\n')
                maquina.기다림('POSIX INPUT READY', Executar_2)
                maquina.직렬.sendall(b'abcdef')
                Sortida = maquina.기다림('jkoros> ', Executar_2)
                assert 'POSIX INPUT PASS' in Sortida and 'Exit: 0' in Sortida, Sortida
                maquina.Comanda('javac Hello.java', ['Exit: 0'])
                maquina.Comanda('java Hello', ['Hello from jkoros JVM!', '55', 'Exit: 0'])
                maquina.Comanda('run hello recovered', ['arg: recovered', 'Exit: 0'])
                resultat[종류] = maquina.기록.decode('utf-8', 'replace')
                print('PASS:', 종류, 'POSIX Fichièr/공유 Posicion/삭제 수명/Adreça Protegir/UDP/표준 Entrada/기존 Java', flush=True)
            finally:
                maquina.Tampar()
        assert b'posix-udp' in 받은자료 and b'truncate' in 받은자료 and b'' in 받은자료
    finally:
        끝냄.set(); 일꾼.join(timeout=2); Servidor.close()
    resultat['host_datagrams'] = [자료.decode() for 자료 in 받은자료]
    (Posicion / 'build/규약시험.json').write_text(json.dumps(resultat, ensure_ascii=False, indent=2))

if __name__ == '__main__':
    실행()
