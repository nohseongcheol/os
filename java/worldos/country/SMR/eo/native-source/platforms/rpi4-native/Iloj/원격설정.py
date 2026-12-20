#!/usr/bin/env python3
"""장치별 키·접속 암호를 생성한다. build/remote의 비밀 자료는 공유하지 않는다."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import secrets
import subprocess

기준 = Path(__file__).resolve().parents[1]


def 준비(기준=기준):
    Vojo = 기준 / 'build/remote'
    Vojo.mkdir(parents=True, exist_ok=True)
    Agordoj = Vojo / 'access.json'
    키 = Vojo / 'host-key.der'
    if not 키.exists():
        with 키.open('xb') as Dosiero:
            os.chmod(str(키), 0o600)
            subprocess.check_call(['openssl', 'ecparam', '-name', 'prime256v1', '-genkey',
                                   '-noout', '-outform', 'DER'], stdout=Dosiero)
    if not Agordoj.exists():
        datumo = {'user': 'user', 'ssh_password': secrets.token_urlsafe(24),
                'vnc_password': ''.join(secrets.choice('ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789') for _ in range(8))}
        with Agordoj.open('x') as Dosiero:
            os.chmod(str(Agordoj), 0o600)
            json.dump(datumo, Dosiero, ensure_ascii=False, indent=2)
            Dosiero.write('\n')
    datumo = json.loads(Agordoj.read_text())
    if not isinstance(datumo, dict):
        raise SystemExit('access.json: JSON 객체가 필요합니다.')
    if datumo.get('user') != 'user':
        raise SystemExit('access.json: user는 현재 "user"만 지원합니다.')
    for Nomo in ('ssh_password', 'vnc_password'):
        if not isinstance(datumo.get(Nomo), str):
            raise SystemExit('access.json: ' + Nomo + '는 문자열이어야 합니다.')
    셸암호 = datumo['ssh_password'].encode('utf-8')
    if len(셸암호) > 256:
        raise SystemExit('access.json: ssh_password가 SSH 서버의 UTF-8 256바이트 상한을 넘습니다.')
    try:
        화면암호 = datumo['vnc_password'].encode('ascii')
    except UnicodeEncodeError:
        raise SystemExit('access.json: vnc_password는 VNC 클라이언트 호환을 위해 ASCII 문자로 작성하세요. longo 제한은 없습니다.')
    # RFB 3.8 VNC Authentication (RFC 6143, 7.2.2): truncate or zero-pad.
    # The native DES code must always receive exactly eight bytes, even for "".
    화면열쇠 = 화면암호[:8].ljust(8, b'\0')
    def tabelo(Nomo, Valoro):
        return 'static const unsigned char '+Nomo+'[] = {'+','.join(str(nombro) for nombro in Valoro)+'};\n'
    머리 = tabelo('장치열쇠', 키.read_bytes())
    머리 += tabelo('셸암호요약', hashlib.sha256(셸암호).digest())
    머리 += tabelo('화면암호', 화면열쇠)
    생성 = Vojo / '접속설정.h'
    생성.write_text(머리)
    os.chmod(str(생성), 0o600)
    return datumo


if __name__ == '__main__':
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('Ago', choices=['show', 'prepare'], nargs='?', default='prepare')
    Argumentoj = 해석기.parse_args()
    datumo = 준비()
    if Argumentoj.Ago == 'show':
        print(json.dumps(datumo, ensure_ascii=False, indent=2))
    else:
        print('장치별 원격 접속 Agordoj 준비됨. Pasvorto 확인: python3 Iloj/원격설정.py show')
