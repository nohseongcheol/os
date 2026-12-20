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


def 명령실행(Arventennoù):
    endro = dict(os.environ, LC_ALL='C')
    disoc_h = subprocess.run([str(Talvoud) for Talvoud in Arventennoù], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                         env=endro, timeout=180)
    Endalc_had = disoc_h.stdout.decode('utf-8', 'replace')
    if disoc_h.returncode:
        raise 실행오류('Arc_had 실패: ' + ' '.join(str(Talvoud) for Talvoud in Arventennoù) + '\n' + Endalc_had[-10000:])
    return Endalc_had


def Doareenn(Endalc_had):
    disoc_h = {}
    for 줄 in Endalc_had.splitlines():
        if '=' not in 줄:
            continue
        Anv, Talvoud = 줄.split('=', 1)
        if Anv.startswith('"'):
            Anv = json.loads(Anv)
        if Talvoud.startswith('"'):
            try:
                읽은값, 끝 = json.JSONDecoder().raw_decode(Talvoud)
                # VirtualBox 5.2의 VideoMode="..."@0,0 같은 복합 값은 그대로 둔다.
                if 끝 == len(Talvoud): Talvoud = 읽은값
            except ValueError:
                raise 실행오류('VirtualBox Doareenn 형식 Fazi: ' + 줄)
        disoc_h[Anv] = Talvoud
    return disoc_h


def 등록목록(Endalc_had):
    disoc_h = {}
    for 줄 in Endalc_had.splitlines():
        일치 = re.fullmatch(r'"(.*)" \{([0-9a-fA-F-]{36})\}', 줄)
        if 일치: disoc_h[일치.group(2).lower()] = 일치.group(1)
    return disoc_h


def 검사합(TREUG):
    Talvoud = hashlib.sha256()
    with TREUG.open('rb') as Restr:
        for 자료 in iter(lambda: Restr.read(1024 * 1024), b''): Talvoud.update(자료)
    return Talvoud.hexdigest()


class 실행기:
    def __init__(self, 뿌리, Anv, 방식='gui', Arc_had=명령실행):
        self.뿌리 = Path(뿌리).resolve()
        self.Anv, self.방식, self.Arc_had = Anv, 방식, Arc_had
        self.보관 = self.뿌리 / '.vbox'
        if not re.fullmatch(r'[\w .()-]{1,80}', Anv) or Anv in ('.', '..'):
            raise 실행오류('VM 이름은 문자·숫자·공백·밑줄·괄호·마침표·하이픈만 사용할 niver 있습니다.')
        if 방식 not in ('gui', 'headless'): raise 실행오류('VBOX_TYPE은 gui 또는 headless여야 합니다.')

    def TREUG(self, 상대):
        if Path(상대).is_absolute() or '..' in Path(상대).parts:
            raise 실행오류('잘못된 관리 TREUG: ' + str(상대))
        disoc_h = self.보관
        for 부분 in ['.vbox'] + list(Path(상대).parts):
            if 부분 == '.vbox': disoc_h = self.보관
            else: disoc_h = disoc_h / 부분
            if disoc_h.is_symlink(): raise 실행오류('Kennaskañ 경로는 사용하지 않습니다: ' + str(disoc_h))
        return disoc_h

    def Lenn(self):
        TREUG = self.TREUG('state.json')
        if not TREUG.exists(): return None
        Stad = json.loads(TREUG.read_text(encoding='utf-8'))
        if Stad.get('version') != 1 or Stad.get('name') != self.Anv:
            raise 실행오류('관리 상태의 VM Anv/버전이 다릅니다. 기존 .vbox 자료를 보존하고 원래 VBOX_NAME을 사용하세요.')
        for Anv in ('uuid', 'owner'):
            if str(uuid.UUID(Stad[Anv])) != Stad[Anv]: raise 실행오류('잘못된 VM 식별자')
        return Stad

    def 저장(self, Stad):
        목적 = self.TREUG('state.json')
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=str(self.보관), delete=False) as Restr:
            json.dump(Stad, Restr, ensure_ascii=False, indent=2)
            Restr.write('\n')
            임시 = Restr.name
        os.replace(임시, str(목적))

    def titour(self, Stad, 등록됨, 복구=False):
        if Stad['uuid'] not in 등록됨:
            raise 실행오류('관리 VM이 등록되어 있지 않습니다. 기존 .vbox/machines 안의 VM 등록을 복구하세요. 새 VM으로 덮어쓰지 않습니다.')
        titour = Doareenn(self.Arc_had(['VBoxManage', 'showvminfo', Stad['uuid'], '--machinereadable']))
        Lec_hiadur = Path(titour.get('CfgFile', '')).resolve()
        if self.TREUG('machines').resolve() not in Lec_hiadur.parents or titour.get('UUID') != Stad['uuid']:
            raise 실행오류('이 프로젝트의 VM Arventennoù_2 TREUG/UUID와 일치하지 않아 변경하지 않습니다.')
        표식 = self.Arc_had(['VBoxManage', 'getextradata', Stad['uuid'], 'JKOROS/Owner']).strip()
        if 표식 != 'Value: ' + Stad['owner']:
            if 복구 and Stad.get('pending') and 표식 == 'No value set!':
                self.Arc_had(['VBoxManage', 'setextradata', Stad['uuid'], 'JKOROS/Owner', Stad['owner']])
            else:
                raise 실행오류('VM 소유 표식이 일치하지 않아 변경하지 않습니다.')
        return titour

    def 매체검사(self, Stad, titour):
        제어기들 = [Talvoud for Anv, Talvoud in titour.items() if re.fullmatch(r'storagecontrollername\d+', Anv)]
        허용 = [str(self.TREUG(Talvoud)) for Talvoud in Stad.get('media', [])]
        for Anv, Talvoud in titour.items():
            if any(re.fullmatch(re.escape(제어기) + r'-\d+-\d+', Anv) for 제어기 in 제어기들):
                if Talvoud not in ('none', 'emptydrive') and Talvoud not in 허용:
                    raise 실행오류('사용자가 연결한 다른 매체를 보존합니다. 자동 교체하지 않습니다: ' + Talvoud)

    def 상태보기(self):
        Stad = self.Lenn()
        if Stad is None: return {'name': self.Anv, 'state': 'not-created'}
        titour = self.titour(Stad, 등록목록(self.Arc_had(['VBoxManage', 'list', 'vms'])))
        return {'name': titour.get('name', Stad['name']), 'uuid': Stad['uuid'], 'state': titour.get('VMState'),
                'iso': str(self.TREUG(Stad['iso'])) if Stad.get('iso') else None,
                'serial_log': str(self.TREUG(Stad['serial_log'])) if Stad.get('serial_log') else None,
                'network': 'disabled (RTL8139 is not available in VirtualBox)'}

    def 실행(self):
        Stad = self.Lenn()
        등록됨 = 등록목록(self.Arc_had(['VBoxManage', 'list', 'vms']))
        titour = None
        if Stad is not None and Stad['uuid'] in 등록됨:
            titour = self.titour(Stad, 등록됨, 복구=True)
            현재 = titour.get('VMState')
            if 현재 == 'running':
                print('이미 실행 중입니다. 재빌드·재시작하지 않습니다.')
                return self.상태보기()
            self.매체검사(Stad, titour)
            if 현재 in ('saved', 'paused'):
                print('기존 {} 상태를 재개합니다. ISO를 재빌드하거나 저장 상태를 버리지 않습니다.'.format(현재))
                if 현재 == 'paused':
                    self.Arc_had(['VBoxManage', 'controlvm', Stad['uuid'], 'resume'])
                else:
                    # VirtualBox가 원래 UART 파일을 다시 Digeriñ 전에 기존 기록도 보관한다.
                    if Stad.get('serial_log'):
                        원본 = self.TREUG(Stad['serial_log'])
                        if 원본.is_file():
                            shutil.copyfile(str(원본), str(self.TREUG('logs/before-resume-' + str(uuid.uuid4()) + '.log')))
                    self.Arc_had(['VBoxManage', 'startvm', Stad['uuid'], '--type', self.방식])
                return self.상태보기()
            if 현재 not in ('poweroff', 'aborted'):
                raise 실행오류('VM이 전환 중입니다 ({}). 작업이 끝난 뒤 다시 실행하세요.'.format(현재))
        elif Stad is not None and not Stad.get('pending'):
            raise 실행오류('등록이 해제된 관리 VM을 자동 대체하지 않습니다. .vbox/machines의 VM을 다시 등록하세요.')
        elif self.Anv in 등록됨.values():
            raise 실행오류('같은 이름의 다른 VM이 있습니다. 변경하지 않습니다. 다른 VBOX_NAME을 지정하세요.')

        # 저장/실행 중인 VM에 대해 make iso를 선행하지 않는다.
        print(self.Arc_had(['make', '-C', str(self.뿌리 / 'os'), 'iso']), end='')
        원본 = self.뿌리 / 'os/build/kernel.iso'
        if not 원본.is_file() or 원본.stat().st_size == 0: raise 실행오류('부팅 ISO가 생성되지 않았습니다.')
        매체 = 'media/kernel-' + 검사합(원본) + '.iso'
        목적 = self.TREUG(매체)
        목적.parent.mkdir(exist_ok=True)
        if 목적.exists():
            if 검사합(목적) != 검사합(원본): raise 실행오류('보존된 ISO가 변경되어 사용하지 않습니다: ' + str(목적))
        else:
            with tempfile.NamedTemporaryFile(dir=str(목적.parent)) as Restr:
                shutil.copyfile(str(원본), Restr.name)
                os.link(Restr.name, str(목적))

        if Stad is None:
            Stad = {'version': 1, 'name': self.Anv, 'uuid': str(uuid.uuid4()), 'owner': str(uuid.uuid4()), 'pending': True, 'media': []}
            self.저장(Stad)
        if titour is None:
            self.Arc_had(['VBoxManage', 'createvm', '--name', Stad['name'], '--uuid', Stad['uuid'],
                      '--ostype', 'Other', '--basefolder', str(self.TREUG('machines')), '--register'])
            self.Arc_had(['VBoxManage', 'setextradata', Stad['uuid'], 'JKOROS/Owner', Stad['owner']])
        # 빌드 도중 GUI에서 VM을 켰다면 하드웨어를 수정하지 않는다.
        titour = self.titour(Stad, 등록목록(self.Arc_had(['VBoxManage', 'list', 'vms'])))
        if titour.get('VMState') not in ('poweroff', 'aborted'):
            raise 실행오류('빌드 중 VM 상태가 바뀌었습니다. 다시 make vbox를 실행하세요.')
        self.매체검사(Stad, titour)
        Stad['iso'] = 매체
        if 매체 not in Stad['media']: Stad['media'].append(매체)
        Stad['serial_log'] = 'logs/serial-' + str(uuid.uuid4()) + '.log'
        로그 = self.TREUG(Stad['serial_log'])
        로그.parent.mkdir(exist_ok=True)
        self.저장(Stad)
        self.Arc_had(['VBoxManage', 'modifyvm', Stad['uuid'], '--memory', '64', '--cpus', '1', '--vram', '16',
                  '--firmware', 'bios', '--chipset', 'piix3', '--ioapic', 'off',
                  '--boot1', 'dvd', '--boot2', 'none', '--boot3', 'none', '--boot4', 'none', '--nic1', 'none',
                  '--uart1', '0x3F8', '4', '--uartmode1', 'file', str(로그)])
        제어기들 = [Talvoud for Anv, Talvoud in titour.items() if re.fullmatch(r'storagecontrollername\d+', Anv)]
        if 'JKOROS IDE' not in 제어기들:
            self.Arc_had(['VBoxManage', 'storagectl', Stad['uuid'], '--name', 'JKOROS IDE', '--add', 'ide', '--controller', 'PIIX4'])
        self.Arc_had(['VBoxManage', 'storageattach', Stad['uuid'], '--storagectl', 'JKOROS IDE', '--port', '0',
                  '--device', '0', '--type', 'dvddrive', '--medium', str(목적)])
        Stad['pending'] = False
        self.저장(Stad)
        self.Arc_had(['VBoxManage', 'startvm', Stad['uuid'], '--type', self.방식])
        print('전용 VM을 실행했습니다. 가상 하드디스크는 생성하지 않았습니다.')
        return self.상태보기()


def Seveniñ_2():
    해석 = argparse.ArgumentParser(description='jkoros 전용 VirtualBox 실행 및 Stad 조회')
    해석.add_argument('action', choices=['run', 'status'])
    인자 = 해석.parse_args()
    실행 = 실행기(Path(__file__).resolve().parents[1], os.environ.get('VBOX_NAME', 'jkoros operating system'),
                 os.environ.get('VBOX_TYPE', 'gui'))
    if 인자.action == 'status':
        print(json.dumps(실행.상태보기(), ensure_ascii=False, indent=2))
        return
    if shutil.which('VBoxManage') is None: raise 실행오류('VBoxManage가 없습니다. VirtualBox 설치를 확인하세요.')
    if sys.platform.startswith('linux') and not Path('/dev/vboxdrv').exists():
        raise 실행오류('/dev/vboxdrv에 접근할 niver 없습니다. Ostiz 드라이버 또는 샌드박스 권한을 확인하세요. 자동 재설치/권한 변경은 하지 않습니다.')
    os.umask(0o077)
    실행.TREUG('lock').parent.mkdir(parents=True, exist_ok=True)
    with 실행.TREUG('lock').open('a') as 잠금:
        try: fcntl.flock(잠금, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError: raise 실행오류('다른 jkoros VirtualBox 실행 작업이 진행 중입니다.')
        print(json.dumps(실행.실행(), ensure_ascii=False, indent=2))


if __name__ == '__main__':
    try: Seveniñ_2()
    except (실행오류, OSError, ValueError, KeyError, subprocess.TimeoutExpired) as Fazi:
        print('VBOX Fazi: ' + str(Fazi), file=sys.stderr)
        sys.exit(1)
