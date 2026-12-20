#!/usr/bin/env python3
"""jkoros 전용 VirtualBox 실행기. 기존 VM/디스크/저장 상태는 삭제하지 않는다."""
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


def 명령실행(Аргументи):
    Окружење = dict(os.environ, LC_ALL='C')
    ИСХОД = subprocess.run([str(Вредност) for Вредност in Аргументи], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                         env=Окружење, timeout=180)
    Садржај = ИСХОД.stdout.decode('utf-8', 'replace')
    if ИСХОД.returncode:
        raise 실행오류('Наредба 실패: ' + ' '.join(str(Вредност) for Вредност in Аргументи) + '\n' + Садржај[-10000:])
    return Садржај


def Атрибут(Садржај):
    ИСХОД = {}
    for Ред in Садржај.splitlines():
        if '=' not in Ред:
            continue
        Назив, Вредност = Ред.split('=', 1)
        if Назив.startswith('"'):
            Назив = json.loads(Назив)
        if Вредност.startswith('"'):
            try:
                읽은값, 끝 = json.JSONDecoder().raw_decode(Вредност)
                # VirtualBox 5.2의 VideoMode="..."@0,0 같은 복합 값은 그대로 둔다.
                if 끝 == len(Вредност): Вредност = 읽은값
            except ValueError:
                raise 실행오류('VirtualBox Атрибут 형식 ГРЕШКА: ' + Ред)
        ИСХОД[Назив] = Вредност
    return ИСХОД


def 등록목록(Садржај):
    ИСХОД = {}
    for Ред in Садржај.splitlines():
        일치 = re.fullmatch(r'"(.*)" \{([0-9a-fA-F-]{36})\}', Ред)
        if 일치: ИСХОД[일치.group(2).lower()] = 일치.group(1)
    return ИСХОД


def 검사합(ПУТАЊА):
    Вредност = hashlib.sha256()
    with ПУТАЊА.open('rb') as Датотека:
        for податак in iter(lambda: Датотека.read(1024 * 1024), b''): Вредност.update(податак)
    return Вредност.hexdigest()


class 실행기:
    def __init__(self, 뿌리, Назив, 방식='gui', Наредба=명령실행):
        self.뿌리 = Path(뿌리).resolve()
        self.Назив, self.방식, self.Наредба = Назив, 방식, Наредба
        self.보관 = self.뿌리 / '.vbox'
        if not re.fullmatch(r'[\w .()-]{1,80}', Назив) or Назив in ('.', '..'):
            raise 실행오류('VM 이름은 문자·숫자·공백·밑줄·괄호·마침표·하이픈만 사용할 број 있습니다.')
        if 방식 not in ('gui', 'headless'): raise 실행오류('VBOX_TYPE은 gui 또는 headless여야 합니다.')

    def ПУТАЊА(self, 상대):
        if Path(상대).is_absolute() or '..' in Path(상대).parts:
            raise 실행오류('잘못된 관리 ПУТАЊА: ' + str(상대))
        ИСХОД = self.보관
        for 부분 in ['.vbox'] + list(Path(상대).parts):
            if 부분 == '.vbox': ИСХОД = self.보관
            else: ИСХОД = ИСХОД / 부분
            if ИСХОД.is_symlink(): raise 실행오류('Повежи_се 경로는 사용하지 않습니다: ' + str(ИСХОД))
        return ИСХОД

    def Чита(self):
        ПУТАЊА = self.ПУТАЊА('state.json')
        if not ПУТАЊА.exists(): return None
        상태 = json.loads(ПУТАЊА.read_text(encoding='utf-8'))
        if 상태.get('version') != 1 or 상태.get('name') != self.Назив:
            raise 실행오류('관리 상태의 VM Назив/버전이 다릅니다. 기존 .vbox 자료를 보존하고 원래 VBOX_NAME을 사용하세요.')
        for Назив in ('uuid', 'owner'):
            if str(uuid.UUID(상태[Назив])) != 상태[Назив]: raise 실행오류('잘못된 VM 식별자')
        return 상태

    def 저장(self, 상태):
        목적 = self.ПУТАЊА('state.json')
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=str(self.보관), delete=False) as Датотека:
            json.dump(상태, Датотека, ensure_ascii=False, indent=2)
            Датотека.write('\n')
            임시 = Датотека.name
        os.replace(임시, str(목적))

    def информација(self, 상태, 등록됨, 복구=False):
        if 상태['uuid'] not in 등록됨:
            raise 실행오류('관리 VM이 등록되어 있지 않습니다. 기존 .vbox/machines 안의 VM 등록을 복구하세요. 새 VM으로 덮어쓰지 않습니다.')
        информација = Атрибут(self.Наредба(['VBoxManage', 'showvminfo', 상태['uuid'], '--machinereadable']))
        Положај = Path(информација.get('CfgFile', '')).resolve()
        if self.ПУТАЊА('machines').resolve() not in Положај.parents or информација.get('UUID') != 상태['uuid']:
            raise 실행오류('이 프로젝트의 VM Поставке ПУТАЊА/UUID와 일치하지 않아 변경하지 않습니다.')
        표식 = self.Наредба(['VBoxManage', 'getextradata', 상태['uuid'], 'JKOROS/Owner']).strip()
        if 표식 != 'Value: ' + 상태['owner']:
            if 복구 and 상태.get('pending') and 표식 == 'No value set!':
                self.Наредба(['VBoxManage', 'setextradata', 상태['uuid'], 'JKOROS/Owner', 상태['owner']])
            else:
                raise 실행오류('VM 소유 표식이 일치하지 않아 변경하지 않습니다.')
        return информација

    def 매체검사(self, 상태, информација):
        제어기들 = [Вредност for Назив, Вредност in информација.items() if re.fullmatch(r'storagecontrollername\d+', Назив)]
        허용 = [str(self.ПУТАЊА(Вредност)) for Вредност in 상태.get('media', [])]
        for Назив, Вредност in информација.items():
            if any(re.fullmatch(re.escape(제어기) + r'-\d+-\d+', Назив) for 제어기 in 제어기들):
                if Вредност not in ('none', 'emptydrive') and Вредност not in 허용:
                    raise 실행오류('사용자가 연결한 다른 매체를 보존합니다. 자동 교체하지 않습니다: ' + Вредност)

    def 상태보기(self):
        상태 = self.Чита()
        if 상태 is None: return {'name': self.Назив, 'state': 'not-created'}
        информација = self.информација(상태, 등록목록(self.Наредба(['VBoxManage', 'list', 'vms'])))
        return {'name': информација.get('name', 상태['name']), 'uuid': 상태['uuid'], 'state': информација.get('VMState'),
                'iso': str(self.ПУТАЊА(상태['iso'])) if 상태.get('iso') else None,
                'serial_log': str(self.ПУТАЊА(상태['serial_log'])) if 상태.get('serial_log') else None,
                'network': 'disabled (RTL8139 is not available in VirtualBox)'}

    def 실행(self):
        상태 = self.Чита()
        등록됨 = 등록목록(self.Наредба(['VBoxManage', 'list', 'vms']))
        информација = None
        if 상태 is not None and 상태['uuid'] in 등록됨:
            информација = self.информација(상태, 등록됨, 복구=True)
            현재 = информација.get('VMState')
            if 현재 == 'running':
                print('이미 실행 중입니다. 재빌드·재시작하지 않습니다.')
                return self.상태보기()
            self.매체검사(상태, информација)
            if 현재 in ('saved', 'paused'):
                print('기존 {} 상태를 재개합니다. ISO를 재빌드하거나 저장 상태를 버리지 않습니다.'.format(현재))
                if 현재 == 'paused':
                    self.Наредба(['VBoxManage', 'controlvm', 상태['uuid'], 'resume'])
                else:
                    # VirtualBox가 원래 UART 파일을 다시 Отвори 전에 기존 기록도 보관한다.
                    if 상태.get('serial_log'):
                        원본 = self.ПУТАЊА(상태['serial_log'])
                        if 원본.is_file():
                            shutil.copyfile(str(원본), str(self.ПУТАЊА('logs/before-resume-' + str(uuid.uuid4()) + '.log')))
                    self.Наредба(['VBoxManage', 'startvm', 상태['uuid'], '--type', self.방식])
                return self.상태보기()
            if 현재 not in ('poweroff', 'aborted'):
                raise 실행오류('VM이 전환 중입니다 ({}). 작업이 끝난 뒤 다시 실행하세요.'.format(현재))
        elif 상태 is not None and not 상태.get('pending'):
            raise 실행오류('등록이 해제된 관리 VM을 자동 대체하지 않습니다. .vbox/machines의 VM을 다시 등록하세요.')
        elif self.Назив in 등록됨.values():
            raise 실행오류('같은 이름의 다른 VM이 있습니다. 변경하지 않습니다. 다른 VBOX_NAME을 지정하세요.')

        # 저장/실행 중인 VM에 대해 make iso를 선행하지 않는다.
        print(self.Наредба(['make', '-C', str(self.뿌리 / 'os'), 'iso']), end='')
        원본 = self.뿌리 / 'os/build/kernel.iso'
        if not 원본.is_file() or 원본.stat().st_size == 0: raise 실행오류('부팅 ISO가 생성되지 않았습니다.')
        매체 = 'media/kernel-' + 검사합(원본) + '.iso'
        목적 = self.ПУТАЊА(매체)
        목적.parent.mkdir(exist_ok=True)
        if 목적.exists():
            if 검사합(목적) != 검사합(원본): raise 실행오류('보존된 ISO가 변경되어 사용하지 않습니다: ' + str(목적))
        else:
            with tempfile.NamedTemporaryFile(dir=str(목적.parent)) as Датотека:
                shutil.copyfile(str(원본), Датотека.name)
                os.link(Датотека.name, str(목적))

        if 상태 is None:
            상태 = {'version': 1, 'name': self.Назив, 'uuid': str(uuid.uuid4()), 'owner': str(uuid.uuid4()), 'pending': True, 'media': []}
            self.저장(상태)
        if информација is None:
            self.Наредба(['VBoxManage', 'createvm', '--name', 상태['name'], '--uuid', 상태['uuid'],
                      '--ostype', 'Other', '--basefolder', str(self.ПУТАЊА('machines')), '--register'])
            self.Наредба(['VBoxManage', 'setextradata', 상태['uuid'], 'JKOROS/Owner', 상태['owner']])
        # 빌드 도중 GUI에서 VM을 켰다면 하드웨어를 수정하지 않는다.
        информација = self.информација(상태, 등록목록(self.Наредба(['VBoxManage', 'list', 'vms'])))
        if информација.get('VMState') not in ('poweroff', 'aborted'):
            raise 실행오류('빌드 중 VM 상태가 바뀌었습니다. 다시 make vbox를 실행하세요.')
        self.매체검사(상태, информација)
        상태['iso'] = 매체
        if 매체 not in 상태['media']: 상태['media'].append(매체)
        상태['serial_log'] = 'logs/serial-' + str(uuid.uuid4()) + '.log'
        로그 = self.ПУТАЊА(상태['serial_log'])
        로그.parent.mkdir(exist_ok=True)
        self.저장(상태)
        self.Наредба(['VBoxManage', 'modifyvm', 상태['uuid'], '--memory', '64', '--cpus', '1', '--vram', '16',
                  '--firmware', 'bios', '--chipset', 'piix3', '--ioapic', 'off',
                  '--boot1', 'dvd', '--boot2', 'none', '--boot3', 'none', '--boot4', 'none', '--nic1', 'none',
                  '--uart1', '0x3F8', '4', '--uartmode1', 'file', str(로그)])
        제어기들 = [Вредност for Назив, Вредност in информација.items() if re.fullmatch(r'storagecontrollername\d+', Назив)]
        if 'JKOROS IDE' not in 제어기들:
            self.Наредба(['VBoxManage', 'storagectl', 상태['uuid'], '--name', 'JKOROS IDE', '--add', 'ide', '--controller', 'PIIX4'])
        self.Наредба(['VBoxManage', 'storageattach', 상태['uuid'], '--storagectl', 'JKOROS IDE', '--port', '0',
                  '--device', '0', '--type', 'dvddrive', '--medium', str(목적)])
        상태['pending'] = False
        self.저장(상태)
        self.Наредба(['VBoxManage', 'startvm', 상태['uuid'], '--type', self.방식])
        print('전용 VM을 실행했습니다. 가상 하드디스크는 생성하지 않았습니다.')
        return self.상태보기()


def Покрени():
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
        raise 실행오류('/dev/vboxdrv에 접근할 број 없습니다. 호스트 드라이버 또는 샌드박스 권한을 확인하세요. 자동 재설치/권한 변경은 하지 않습니다.')
    os.umask(0o077)
    실행.ПУТАЊА('lock').parent.mkdir(parents=True, exist_ok=True)
    with 실행.ПУТАЊА('lock').open('a') as 잠금:
        try: fcntl.flock(잠금, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError: raise 실행오류('다른 jkoros VirtualBox 실행 작업이 진행 중입니다.')
        print(json.dumps(실행.실행(), ensure_ascii=False, indent=2))


if __name__ == '__main__':
    try: Покрени()
    except (실행오류, OSError, ValueError, KeyError, subprocess.TimeoutExpired) as ГРЕШКА:
        print('VBOX ГРЕШКА: ' + str(ГРЕШКА), file=sys.stderr)
        sys.exit(1)
