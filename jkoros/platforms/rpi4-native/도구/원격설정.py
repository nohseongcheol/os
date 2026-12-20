#!/usr/bin/env python3
"""장치별 키·접속 암호를 생성한다. build/remote의 비밀 자료는 공유하지 않는다."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import secrets
import subprocess
import re
import getpass
import tempfile

기준 = Path(__file__).resolve().parents[1]


def 계정목록(자료):
    if 자료.get('user') != 'user':
        raise SystemExit('access.json: user는 호환 기본 계정 "user"로 유지하세요. 추가 계정은 users에 넣으세요.')
    추가 = 자료.get('users', [])
    if not isinstance(추가, list) or len(추가) > 7:
        raise SystemExit('access.json: users는 최대 7개 추가 계정의 배열이어야 합니다.')
    계정들 = [{'user': 자료['user'], 'ssh_password': 자료.get('ssh_password')}] + 추가
    이름들 = set()
    for 계정 in 계정들:
        if not isinstance(계정, dict):
            raise SystemExit('access.json: users 항목은 객체여야 합니다.')
        이름 = 계정.get('user')
        if not isinstance(이름, str) or not re.fullmatch(r'[a-z_][a-z0-9_-]{0,30}', 이름) or 이름 == 'root' or 이름 in 이름들:
            raise SystemExit('access.json: user 이름은 중복 없는 영문 소문자 계정명(최대 31자, root 제외)이어야 합니다.')
        이름들.add(이름)
        암호 = 계정.get('ssh_password')
        if not isinstance(암호, str) or len(암호.encode('utf-8')) > 256 or '\0' in 암호:
            raise SystemExit('access.json: ssh_password는 NUL 없는 UTF-8 256바이트 이하 문자열이어야 합니다.')
    return 계정들


def 설정저장(경로, 자료):
    with tempfile.NamedTemporaryFile(mode='w', dir=경로.parent, delete=False, encoding='utf-8') as 파일:
        임시 = Path(파일.name)
        os.chmod(임시, 0o600)
        json.dump(자료, 파일, ensure_ascii=False, indent=2)
        파일.write('\n')
    임시.replace(경로)


def 준비(기준=기준):
    경로 = 기준 / 'build/remote'
    경로.mkdir(parents=True, exist_ok=True)
    설정 = 경로 / 'access.json'
    키 = 경로 / 'host-key.der'
    if not 키.exists():
        with 키.open('xb') as 파일:
            os.chmod(str(키), 0o600)
            subprocess.check_call(['openssl', 'ecparam', '-name', 'prime256v1', '-genkey',
                                   '-noout', '-outform', 'DER'], stdout=파일)
    if not 설정.exists():
        자료 = {'user': 'user', 'ssh_password': secrets.token_urlsafe(24),
                'vnc_password': ''.join(secrets.choice('ABCDEFGHJKLMNPQRSTUVWXYZabcdefghijkmnopqrstuvwxyz23456789') for _ in range(8))}
        with 설정.open('x') as 파일:
            os.chmod(str(설정), 0o600)
            json.dump(자료, 파일, ensure_ascii=False, indent=2)
            파일.write('\n')
    자료 = json.loads(설정.read_text())
    if not isinstance(자료, dict):
        raise SystemExit('access.json: JSON 객체가 필요합니다.')
    계정들 = 계정목록(자료)
    for 이름 in ('ssh_password', 'vnc_password'):
        if not isinstance(자료.get(이름), str):
            raise SystemExit('access.json: ' + 이름 + '는 문자열이어야 합니다.')
    셸암호 = 자료['ssh_password'].encode('utf-8')
    if len(셸암호) > 256:
        raise SystemExit('access.json: ssh_password가 SSH 서버의 UTF-8 256바이트 상한을 넘습니다.')
    try:
        화면암호 = 자료['vnc_password'].encode('ascii')
    except UnicodeEncodeError:
        raise SystemExit('access.json: vnc_password는 VNC 클라이언트 호환을 위해 ASCII 문자로 작성하세요. 길이 제한은 없습니다.')
    # RFB 3.8 VNC Authentication (RFC 6143, 7.2.2): truncate or zero-pad.
    # The native DES code must always receive exactly eight bytes, even for "".
    화면열쇠 = 화면암호[:8].ljust(8, b'\0')
    def 배열(이름, 값):
        return 'static const unsigned char '+이름+'[] = {'+','.join(str(수) for 수 in 값)+'};\n'
    머리 = 배열('장치열쇠', 키.read_bytes())
    머리 += 배열('셸암호요약', hashlib.sha256(셸암호).digest())
    머리 += '#define 셸계정수 ' + str(len(계정들)) + '\n'
    머리 += 'static const char 셸계정이름[][32] = {' + ','.join(json.dumps(계정['user']) for 계정 in 계정들) + '};\n'
    머리 += 'static const unsigned char 셸계정요약[][32] = {' + ','.join('{' + ','.join(str(수) for 수 in hashlib.sha256(계정['ssh_password'].encode('utf-8')).digest()) + '}' for 계정 in 계정들) + '};\n'
    머리 += 배열('화면암호', 화면열쇠)
    생성 = 경로 / '접속설정.h'
    생성.write_text(머리)
    os.chmod(str(생성), 0o600)
    return 자료


if __name__ == '__main__':
    해석기 = argparse.ArgumentParser(description=__doc__)
    해석기.add_argument('동작', choices=['show', 'prepare', 'add-user', 'list-users'], nargs='?', default='prepare')
    해석기.add_argument('이름', nargs='?')
    해석기.add_argument('--password-file', type=Path, help='추가 계정 암호 파일(끝의 줄바꿈 하나 제외)')
    인수 = 해석기.parse_args()
    자료 = 준비()
    if 인수.동작 == 'add-user':
        if not 인수.이름:
            해석기.error('추가 계정 이름이 필요합니다.')
        if 인수.password_file:
            암호 = 인수.password_file.read_text(encoding='utf-8')
            if 암호.endswith('\n'): 암호 = 암호[:-1]
        else:
            암호 = getpass.getpass('새 계정 SSH 암호: ')
            if 암호 != getpass.getpass('암호 확인: '):
                raise SystemExit('암호가 일치하지 않습니다.')
        if not 암호:
            raise SystemExit('추가 계정 암호는 비워 둘 수 없습니다.')
        자료.setdefault('users', []).append({'user': 인수.이름, 'ssh_password': 암호})
        계정목록(자료)
        설정저장(기준 / 'build/remote/access.json', 자료)
        준비()
        print('계정 추가됨. make build 후 새 커널로 부팅하세요.')
    elif 인수.동작 == 'list-users':
        for 번호, 계정 in enumerate(계정목록(자료), 1):
            print(str(번호) + '\t' + 계정['user'])
    elif 인수.동작 == 'show':
        print(json.dumps(자료, ensure_ascii=False, indent=2))
    else:
        print('장치별 원격 접속 설정 준비됨. 암호 확인: python3 도구/원격설정.py show')
