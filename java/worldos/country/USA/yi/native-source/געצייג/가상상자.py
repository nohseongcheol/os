#!/usr/bin/env python3
"""jkoros 전용 VirtualBox 실행기. 기존 VM/디스크/היט_אפ 상태는 삭제하지 않는다."""
import argparse
import fcntl
import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import sys
import tempfile
import uuid


class 실행오류(RuntimeError):
    pass


def 명령실행(인수):
    환경 = dict(os.environ, LC_ALL='C')
    רעזולטאַט = subprocess.run([str(ווערט) for ווערט in 인수], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                         env=환경, timeout=180)
    אינהאַלט = רעזולטאַט.stdout.decode('utf-8', 'replace')
    if רעזולטאַט.returncode:
        raise 실행오류('명령 실패: ' + ' '.join(str(ווערט) for ווערט in 인수) + '\n' + אינהאַלט[-10000:])
    return אינהאַלט


def 속성(אינהאַלט):
    רעזולטאַט = {}
    for 줄 in אינהאַלט.splitlines():
        if '=' not in 줄:
            continue
        נאָמען, ווערט = 줄.split('=', 1)
        if נאָמען.startswith('"'):
            נאָמען = json.loads(נאָמען)
        if ווערט.startswith('"'):
            try:
                읽은값, 끝 = json.JSONDecoder().raw_decode(ווערט)
                # VirtualBox 5.2의 VideoMode="..."@0,0 같은 복합 값은 그대로 둔다.
                if 끝 == len(ווערט): ווערט = 읽은값
            except ValueError:
                raise 실행오류('VirtualBox 속성 형식 טעות: ' + 줄)
        רעזולטאַט[נאָמען] = ווערט
    return רעזולטאַט


def 등록목록(אינהאַלט):
    רעזולטאַט = {}
    for 줄 in אינהאַלט.splitlines():
        일치 = re.fullmatch(r'"(.*)" \{([0-9a-fA-F-]{36})\}', 줄)
        if 일치: רעזולטאַט[일치.group(2).lower()] = 일치.group(1)
    return רעזולטאַט


def 검사합(경로):
    ווערט = hashlib.sha256()
    with 경로.open('rb') as טעקע:
        for דאַטן in iter(lambda: טעקע.read(1024 * 1024), b''): ווערט.update(דאַטן)
    return ווערט.hexdigest()


class 실행기:
    def __init__(self, 뿌리, נאָמען, 방식='gui', 명령=명령실행):
        self.뿌리 = Path(뿌리).resolve()
        self.נאָמען, self.방식, self.명령 = נאָמען, 방식, 명령
        self.보관 = self.뿌리 / '.vbox'
        if not re.fullmatch(r'[\w .()-]{1,80}', נאָמען) or נאָמען in ('.', '..'):
            raise 실행오류('VM 이름은 문자·숫자·공백·밑줄·괄호·마침표·하이픈만 사용할 수 있습니다.')
        if 방식 not in ('gui', 'headless'): raise 실행오류('VBOX_TYPE은 gui 또는 headless여야 합니다.')

    def 경로(self, 상대):
        if Path(상대).is_absolute() or '..' in Path(상대).parts:
            raise 실행오류('잘못된 관리 경로: ' + str(상대))
        רעזולטאַט = self.보관
        for 부분 in ['.vbox'] + list(Path(상대).parts):
            if 부분 == '.vbox': רעזולטאַט = self.보관
            else: רעזולטאַט = רעזולטאַט / 부분
            if רעזולטאַט.is_symlink(): raise 실행오류('연결 경로는 사용하지 않습니다: ' + str(רעזולטאַט))
        return רעזולטאַט

    def 읽기(self):
        경로 = self.경로('state.json')
        if not 경로.exists(): return None
        상태 = json.loads(경로.read_text(encoding='utf-8'))
        if 상태.get('version') != 1 or 상태.get('name') != self.נאָמען:
            raise 실행오류('관리 상태의 VM נאָמען/버전이 다릅니다. 기존 .vbox 자료를 보존하고 원래 VBOX_NAME을 사용하세요.')
        for נאָמען in ('uuid', 'owner'):
            if str(uuid.UUID(상태[נאָמען])) != 상태[נאָמען]: raise 실행오류('잘못된 VM 식별자')
        return 상태

    def היט_אפ(self, 상태):
        목적 = self.경로('state.json')
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=str(self.보관), delete=False) as טעקע:
            json.dump(상태, טעקע, ensure_ascii=False, indent=2)
            טעקע.write('\n')
            임시 = טעקע.name
        os.replace(임시, str(목적))

    def אינפֿאָרמאַציע(self, 상태, 등록됨, 복구=False):
        if 상태['uuid'] not in 등록됨:
            raise 실행오류('관리 VM이 등록되어 있지 않습니다. 기존 .vbox/machines 안의 VM 등록을 복구하세요. 새 VM으로 덮어쓰지 않습니다.')
        אינפֿאָרמאַציע = 속성(self.명령(['VBoxManage', 'showvminfo', 상태['uuid'], '--machinereadable']))
        פּאָזיציע = Path(אינפֿאָרמאַציע.get('CfgFile', '')).resolve()
        if self.경로('machines').resolve() not in פּאָזיציע.parents or אינפֿאָרמאַציע.get('UUID') != 상태['uuid']:
            raise 실행오류('이 프로젝트의 VM איינשטעלונגען 경로/UUID와 일치하지 않아 변경하지 않습니다.')
        표식 = self.명령(['VBoxManage', 'getextradata', 상태['uuid'], 'JKOROS/Owner']).strip()
        if 표식 != 'Value: ' + 상태['owner']:
            if 복구 and 상태.get('pending') and 표식 == 'No value set!':
                self.명령(['VBoxManage', 'setextradata', 상태['uuid'], 'JKOROS/Owner', 상태['owner']])
            else:
                raise 실행오류('VM 소유 표식이 일치하지 않아 변경하지 않습니다.')
        return אינפֿאָרמאַציע

    def 매체검사(self, 상태, אינפֿאָרמאַציע):
        제어기들 = [ווערט for נאָמען, ווערט in אינפֿאָרמאַציע.items() if re.fullmatch(r'storagecontrollername\d+', נאָמען)]
        허용 = [str(self.경로(ווערט)) for ווערט in 상태.get('media', [])]
        for נאָמען, ווערט in אינפֿאָרמאַציע.items():
            if any(re.fullmatch(re.escape(제어기) + r'-\d+-\d+', נאָמען) for 제어기 in 제어기들):
                if ווערט not in ('none', 'emptydrive') and ווערט not in 허용:
                    raise 실행오류('사용자가 연결한 다른 매체를 보존합니다. 자동 교체하지 않습니다: ' + ווערט)

    def 상태보기(self):
        상태 = self.읽기()
        if 상태 is None: return {'name': self.נאָמען, 'state': 'not-created'}
        אינפֿאָרמאַציע = self.אינפֿאָרמאַציע(상태, 등록목록(self.명령(['VBoxManage', 'list', 'vms'])))
        return {'name': אינפֿאָרמאַציע.get('name', 상태['name']), 'uuid': 상태['uuid'], 'state': אינפֿאָרמאַציע.get('VMState'),
                'iso': str(self.경로(상태['iso'])) if 상태.get('iso') else None,
                'serial_log': str(self.경로(상태['serial_log'])) if 상태.get('serial_log') else None,
                'network': 'disabled (RTL8139 is not available in VirtualBox)'}

    def 실행(self):
        상태 = self.읽기()
        등록됨 = 등록목록(self.명령(['VBoxManage', 'list', 'vms']))
        אינפֿאָרמאַציע = None
        if 상태 is not None and 상태['uuid'] in 등록됨:
            אינפֿאָרמאַציע = self.אינפֿאָרמאַציע(상태, 등록됨, 복구=True)
            현재 = אינפֿאָרמאַציע.get('VMState')
            if 현재 == 'running':
                print('이미 실행 중입니다. 재빌드·재시작하지 않습니다.')
                return self.상태보기()
            self.매체검사(상태, אינפֿאָרמאַציע)
            if 현재 in ('saved', 'paused'):
                print('기존 {} 상태를 재개합니다. ISO를 재빌드하거나 היט_אפ 상태를 버리지 않습니다.'.format(현재))
                if 현재 == 'paused':
                    self.명령(['VBoxManage', 'controlvm', 상태['uuid'], 'resume'])
                else:
                    # VirtualBox가 원래 UART 파일을 다시 עפֿן 전에 기존 기록도 보관한다.
                    if 상태.get('serial_log'):
                        원본 = self.경로(상태['serial_log'])
                        if 원본.is_file():
                            shutil.copyfile(str(원본), str(self.경로('logs/before-resume-' + str(uuid.uuid4()) + '.log')))
                    self.명령(['VBoxManage', 'startvm', 상태['uuid'], '--type', self.방식])
                return self.상태보기()
            if 현재 not in ('poweroff', 'aborted'):
                raise 실행오류('VM이 전환 중입니다 ({}). 작업이 끝난 뒤 다시 실행하세요.'.format(현재))
        elif 상태 is not None and not 상태.get('pending'):
            raise 실행오류('등록이 해제된 관리 VM을 자동 대체하지 않습니다. .vbox/machines의 VM을 다시 등록하세요.')
        elif self.נאָמען in 등록됨.values():
            raise 실행오류('같은 이름의 다른 VM이 있습니다. 변경하지 않습니다. 다른 VBOX_NAME을 지정하세요.')

        # היט_אפ/실행 중인 VM에 대해 make iso를 선행하지 않는다.
        print(self.명령(['make', '-C', str(self.뿌리 / 'os'), 'iso']), end='')
        원본 = self.뿌리 / 'os/build/kernel.iso'
        if not 원본.is_file() or 원본.stat().st_size == 0: raise 실행오류('부팅 ISO가 생성되지 않았습니다.')
        매체 = 'media/kernel-' + 검사합(원본) + '.iso'
        목적 = self.경로(매체)
        목적.parent.mkdir(exist_ok=True)
        if 목적.exists():
            if 검사합(목적) != 검사합(원본): raise 실행오류('보존된 ISO가 변경되어 사용하지 않습니다: ' + str(목적))
        else:
            with tempfile.NamedTemporaryFile(dir=str(목적.parent)) as טעקע:
                shutil.copyfile(str(원본), טעקע.name)
                os.link(טעקע.name, str(목적))

        if 상태 is None:
            상태 = {'version': 1, 'name': self.נאָמען, 'uuid': str(uuid.uuid4()), 'owner': str(uuid.uuid4()), 'pending': True, 'media': []}
            self.היט_אפ(상태)
        if אינפֿאָרמאַציע is None:
            self.명령(['VBoxManage', 'createvm', '--name', 상태['name'], '--uuid', 상태['uuid'],
                      '--ostype', 'Other', '--basefolder', str(self.경로('machines')), '--register'])
            self.명령(['VBoxManage', 'setextradata', 상태['uuid'], 'JKOROS/Owner', 상태['owner']])
        # 빌드 도중 GUI에서 VM을 켰다면 하드웨어를 수정하지 않는다.
        אינפֿאָרמאַציע = self.אינפֿאָרמאַציע(상태, 등록목록(self.명령(['VBoxManage', 'list', 'vms'])))
        if אינפֿאָרמאַציע.get('VMState') not in ('poweroff', 'aborted'):
            raise 실행오류('빌드 중 VM 상태가 바뀌었습니다. 다시 make vbox를 실행하세요.')
        self.매체검사(상태, אינפֿאָרמאַציע)
        상태['iso'] = 매체
        if 매체 not in 상태['media']: 상태['media'].append(매체)
        상태['serial_log'] = 'logs/serial-' + str(uuid.uuid4()) + '.log'
        로그 = self.경로(상태['serial_log'])
        로그.parent.mkdir(exist_ok=True)
        self.היט_אפ(상태)
        self.명령(['VBoxManage', 'modifyvm', 상태['uuid'], '--memory', '64', '--cpus', '1', '--vram', '16',
                  '--firmware', 'bios', '--chipset', 'piix3', '--ioapic', 'off',
                  '--boot1', 'dvd', '--boot2', 'none', '--boot3', 'none', '--boot4', 'none', '--nic1', 'none',
                  '--uart1', '0x3F8', '4', '--uartmode1', 'file', str(로그)])
        제어기들 = [ווערט for נאָמען, ווערט in אינפֿאָרמאַציע.items() if re.fullmatch(r'storagecontrollername\d+', נאָמען)]
        if 'JKOROS IDE' not in 제어기들:
            self.명령(['VBoxManage', 'storagectl', 상태['uuid'], '--name', 'JKOROS IDE', '--add', 'ide', '--controller', 'PIIX4'])
        self.명령(['VBoxManage', 'storageattach', 상태['uuid'], '--storagectl', 'JKOROS IDE', '--port', '0',
                  '--device', '0', '--type', 'dvddrive', '--medium', str(목적)])
        상태['pending'] = False
        self.היט_אפ(상태)
        self.명령(['VBoxManage', 'startvm', 상태['uuid'], '--type', self.방식])
        print('전용 VM을 실행했습니다. 가상 하드디스크는 생성하지 않았습니다.')
        return self.상태보기()


def 시작():
    해석 = argparse.ArgumentParser(description='jkoros 전용 VirtualBox 실행 및 상태 조회')
    해석.add_argument('action', choices=['run', 'status'])
    인자 = 해석.parse_args()
    실행 = 실행기(Path(__file__).resolve().parents[1], os.environ.get('VBOX_NAME', 'jkoros operating system'),
                 os.environ.get('VBOX_TYPE', 'gui'))
    if 인자.action == 'status':
        print(json.dumps(실행.상태보기(), ensure_ascii=False, indent=2))
        return
    if shutil.which('VBoxManage') is None: raise 실행오류('VBoxManage가 없습니다. VirtualBox 설치를 확인하세요.')
    if sys.platform.startswith('linux') and not Path('/dev/vboxdrv').exists():
        raise 실행오류('/dev/vboxdrv에 접근할 수 없습니다. 호스트 드라이버 또는 샌드박스 권한을 확인하세요. 자동 재설치/권한 변경은 하지 않습니다.')
    os.umask(0o077)
    실행.경로('lock').parent.mkdir(parents=True, exist_ok=True)
    with 실행.경로('lock').open('a') as 잠금:
        try: fcntl.flock(잠금, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError: raise 실행오류('다른 jkoros VirtualBox 실행 작업이 진행 중입니다.')
        print(json.dumps(실행.실행(), ensure_ascii=False, indent=2))


if __name__ == '__main__':
    try: 시작()
    except (실행오류, OSError, ValueError, KeyError, subprocess.TimeoutExpired) as טעות:
        print('VBOX טעות: ' + str(טעות), file=sys.stderr)
        sys.exit(1)
