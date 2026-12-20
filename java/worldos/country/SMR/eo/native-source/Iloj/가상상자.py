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


def 명령실행(Argumentoj):
    Medio = dict(os.environ, LC_ALL='C')
    rezulto = subprocess.run([str(Valoro) for Valoro in Argumentoj], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                         env=Medio, timeout=180)
    enhavo = rezulto.stdout.decode('utf-8', 'replace')
    if rezulto.returncode:
        raise 실행오류('Komando malsukceso: ' + ' '.join(str(Valoro) for Valoro in Argumentoj) + '\n' + enhavo[-10000:])
    return enhavo


def Atributo(enhavo):
    rezulto = {}
    for Linio in enhavo.splitlines():
        if '=' not in Linio:
            continue
        Nomo, Valoro = Linio.split('=', 1)
        if Nomo.startswith('"'):
            Nomo = json.loads(Nomo)
        if Valoro.startswith('"'):
            try:
                읽은값, 끝 = json.JSONDecoder().raw_decode(Valoro)
                # VirtualBox 5.2의 VideoMode="..."@0,0 같은 복합 값은 그대로 둔다.
                if 끝 == len(Valoro): Valoro = 읽은값
            except ValueError:
                raise 실행오류('VirtualBox Atributo 형식 eraro: ' + Linio)
        rezulto[Nomo] = Valoro
    return rezulto


def 등록목록(enhavo):
    rezulto = {}
    for Linio in enhavo.splitlines():
        일치 = re.fullmatch(r'"(.*)" \{([0-9a-fA-F-]{36})\}', Linio)
        if 일치: rezulto[일치.group(2).lower()] = 일치.group(1)
    return rezulto


def kontrolsumo(Vojo):
    Valoro = hashlib.sha256()
    with Vojo.open('rb') as Dosiero:
        for datumo in iter(lambda: Dosiero.read(1024 * 1024), b''): Valoro.update(datumo)
    return Valoro.hexdigest()


class 실행기:
    def __init__(self, 뿌리, Nomo, 방식='gui', Komando=명령실행):
        self.뿌리 = Path(뿌리).resolve()
        self.Nomo, self.방식, self.Komando = Nomo, 방식, Komando
        self.보관 = self.뿌리 / '.vbox'
        if not re.fullmatch(r'[\w .()-]{1,80}', Nomo) or Nomo in ('.', '..'):
            raise 실행오류('VM 이름은 문자·숫자·공백·밑줄·괄호·마침표·하이픈만 사용할 nombro 있습니다.')
        if 방식 not in ('gui', 'headless'): raise 실행오류('VBOX_TYPE은 gui 또는 headless여야 합니다.')

    def Vojo(self, 상대):
        if Path(상대).is_absolute() or '..' in Path(상대).parts:
            raise 실행오류('잘못된 관리 Vojo: ' + str(상대))
        rezulto = self.보관
        for 부분 in ['.vbox'] + list(Path(상대).parts):
            if 부분 == '.vbox': rezulto = self.보관
            else: rezulto = rezulto / 부분
            if rezulto.is_symlink(): raise 실행오류('Konekti 경로는 사용하지 않습니다: ' + str(rezulto))
        return rezulto

    def Lego(self):
        Vojo = self.Vojo('state.json')
        if not Vojo.exists(): return None
        Stato = json.loads(Vojo.read_text(encoding='utf-8'))
        if Stato.get('version') != 1 or Stato.get('name') != self.Nomo:
            raise 실행오류('관리 상태의 VM Nomo/버전이 다릅니다. 기존 .vbox 자료를 보존하고 원래 VBOX_NAME을 사용하세요.')
        for Nomo in ('uuid', 'owner'):
            if str(uuid.UUID(Stato[Nomo])) != Stato[Nomo]: raise 실행오류('잘못된 VM 식별자')
        return Stato

    def 저장(self, Stato):
        목적 = self.Vojo('state.json')
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=str(self.보관), delete=False) as Dosiero:
            json.dump(Stato, Dosiero, ensure_ascii=False, indent=2)
            Dosiero.write('\n')
            임시 = Dosiero.name
        os.replace(임시, str(목적))

    def 정보(self, Stato, 등록됨, 복구=False):
        if Stato['uuid'] not in 등록됨:
            raise 실행오류('관리 VM이 등록되어 있지 않습니다. 기존 .vbox/machines 안의 VM 등록을 복구하세요. 새 VM으로 덮어쓰지 않습니다.')
        정보 = Atributo(self.Komando(['VBoxManage', 'showvminfo', Stato['uuid'], '--machinereadable']))
        pozicio = Path(정보.get('CfgFile', '')).resolve()
        if self.Vojo('machines').resolve() not in pozicio.parents or 정보.get('UUID') != Stato['uuid']:
            raise 실행오류('이 프로젝트의 VM Agordoj Vojo/UUID와 일치하지 않아 변경하지 않습니다.')
        표식 = self.Komando(['VBoxManage', 'getextradata', Stato['uuid'], 'JKOROS/Owner']).strip()
        if 표식 != 'Value: ' + Stato['owner']:
            if 복구 and Stato.get('pending') and 표식 == 'No value set!':
                self.Komando(['VBoxManage', 'setextradata', Stato['uuid'], 'JKOROS/Owner', Stato['owner']])
            else:
                raise 실행오류('VM 소유 표식이 일치하지 않아 변경하지 않습니다.')
        return 정보

    def 매체검사(self, Stato, 정보):
        제어기들 = [Valoro for Nomo, Valoro in 정보.items() if re.fullmatch(r'storagecontrollername\d+', Nomo)]
        허용 = [str(self.Vojo(Valoro)) for Valoro in Stato.get('media', [])]
        for Nomo, Valoro in 정보.items():
            if any(re.fullmatch(re.escape(제어기) + r'-\d+-\d+', Nomo) for 제어기 in 제어기들):
                if Valoro not in ('none', 'emptydrive') and Valoro not in 허용:
                    raise 실행오류('사용자가 연결한 다른 매체를 보존합니다. 자동 교체하지 않습니다: ' + Valoro)

    def 상태보기(self):
        Stato = self.Lego()
        if Stato is None: return {'name': self.Nomo, 'state': 'not-created'}
        정보 = self.정보(Stato, 등록목록(self.Komando(['VBoxManage', 'list', 'vms'])))
        return {'name': 정보.get('name', Stato['name']), 'uuid': Stato['uuid'], 'state': 정보.get('VMState'),
                'iso': str(self.Vojo(Stato['iso'])) if Stato.get('iso') else None,
                'serial_log': str(self.Vojo(Stato['serial_log'])) if Stato.get('serial_log') else None,
                'network': 'disabled (RTL8139 is not available in VirtualBox)'}

    def 실행(self):
        Stato = self.Lego()
        등록됨 = 등록목록(self.Komando(['VBoxManage', 'list', 'vms']))
        정보 = None
        if Stato is not None and Stato['uuid'] in 등록됨:
            정보 = self.정보(Stato, 등록됨, 복구=True)
            현재 = 정보.get('VMState')
            if 현재 == 'running':
                print('이미 실행 중입니다. 재빌드·재시작하지 않습니다.')
                return self.상태보기()
            self.매체검사(Stato, 정보)
            if 현재 in ('saved', 'paused'):
                print('기존 {} 상태를 재개합니다. ISO를 재빌드하거나 저장 상태를 버리지 않습니다.'.format(현재))
                if 현재 == 'paused':
                    self.Komando(['VBoxManage', 'controlvm', Stato['uuid'], 'resume'])
                else:
                    # VirtualBox가 원래 UART 파일을 다시 Malfermu 전에 기존 기록도 보관한다.
                    if Stato.get('serial_log'):
                        원본 = self.Vojo(Stato['serial_log'])
                        if 원본.is_file():
                            shutil.copyfile(str(원본), str(self.Vojo('logs/before-resume-' + str(uuid.uuid4()) + '.log')))
                    self.Komando(['VBoxManage', 'startvm', Stato['uuid'], '--type', self.방식])
                return self.상태보기()
            if 현재 not in ('poweroff', 'aborted'):
                raise 실행오류('VM이 전환 중입니다 ({}). 작업이 끝난 뒤 다시 실행하세요.'.format(현재))
        elif Stato is not None and not Stato.get('pending'):
            raise 실행오류('등록이 해제된 관리 VM을 자동 대체하지 않습니다. .vbox/machines의 VM을 다시 등록하세요.')
        elif self.Nomo in 등록됨.values():
            raise 실행오류('같은 이름의 다른 VM이 있습니다. 변경하지 않습니다. 다른 VBOX_NAME을 지정하세요.')

        # 저장/실행 중인 VM에 대해 make iso를 선행하지 않는다.
        print(self.Komando(['make', '-C', str(self.뿌리 / 'os'), 'iso']), end='')
        원본 = self.뿌리 / 'os/build/kernel.iso'
        if not 원본.is_file() or 원본.stat().st_size == 0: raise 실행오류('부팅 ISO가 생성되지 않았습니다.')
        매체 = 'media/kernel-' + kontrolsumo(원본) + '.iso'
        목적 = self.Vojo(매체)
        목적.parent.mkdir(exist_ok=True)
        if 목적.exists():
            if kontrolsumo(목적) != kontrolsumo(원본): raise 실행오류('보존된 ISO가 변경되어 사용하지 않습니다: ' + str(목적))
        else:
            with tempfile.NamedTemporaryFile(dir=str(목적.parent)) as Dosiero:
                shutil.copyfile(str(원본), Dosiero.name)
                os.link(Dosiero.name, str(목적))

        if Stato is None:
            Stato = {'version': 1, 'name': self.Nomo, 'uuid': str(uuid.uuid4()), 'owner': str(uuid.uuid4()), 'pending': True, 'media': []}
            self.저장(Stato)
        if 정보 is None:
            self.Komando(['VBoxManage', 'createvm', '--name', Stato['name'], '--uuid', Stato['uuid'],
                      '--ostype', 'Other', '--basefolder', str(self.Vojo('machines')), '--register'])
            self.Komando(['VBoxManage', 'setextradata', Stato['uuid'], 'JKOROS/Owner', Stato['owner']])
        # 빌드 도중 GUI에서 VM을 켰다면 하드웨어를 수정하지 않는다.
        정보 = self.정보(Stato, 등록목록(self.Komando(['VBoxManage', 'list', 'vms'])))
        if 정보.get('VMState') not in ('poweroff', 'aborted'):
            raise 실행오류('빌드 중 VM 상태가 바뀌었습니다. 다시 make vbox를 실행하세요.')
        self.매체검사(Stato, 정보)
        Stato['iso'] = 매체
        if 매체 not in Stato['media']: Stato['media'].append(매체)
        Stato['serial_log'] = 'logs/serial-' + str(uuid.uuid4()) + '.log'
        로그 = self.Vojo(Stato['serial_log'])
        로그.parent.mkdir(exist_ok=True)
        self.저장(Stato)
        self.Komando(['VBoxManage', 'modifyvm', Stato['uuid'], '--memory', '64', '--cpus', '1', '--vram', '16',
                  '--firmware', 'bios', '--chipset', 'piix3', '--ioapic', 'off',
                  '--boot1', 'dvd', '--boot2', 'none', '--boot3', 'none', '--boot4', 'none', '--nic1', 'none',
                  '--uart1', '0x3F8', '4', '--uartmode1', 'file', str(로그)])
        제어기들 = [Valoro for Nomo, Valoro in 정보.items() if re.fullmatch(r'storagecontrollername\d+', Nomo)]
        if 'JKOROS IDE' not in 제어기들:
            self.Komando(['VBoxManage', 'storagectl', Stato['uuid'], '--name', 'JKOROS IDE', '--add', 'ide', '--controller', 'PIIX4'])
        self.Komando(['VBoxManage', 'storageattach', Stato['uuid'], '--storagectl', 'JKOROS IDE', '--port', '0',
                  '--device', '0', '--type', 'dvddrive', '--medium', str(목적)])
        Stato['pending'] = False
        self.저장(Stato)
        self.Komando(['VBoxManage', 'startvm', Stato['uuid'], '--type', self.방식])
        print('전용 VM을 실행했습니다. 가상 하드디스크는 생성하지 않았습니다.')
        return self.상태보기()


def Ruli():
    해석 = argparse.ArgumentParser(description='jkoros 전용 VirtualBox 실행 및 Stato 조회')
    해석.add_argument('action', choices=['run', 'status'])
    인자 = 해석.parse_args()
    실행 = 실행기(Path(__file__).resolve().parents[1], os.environ.get('VBOX_NAME', 'jkoros operating system'),
                 os.environ.get('VBOX_TYPE', 'gui'))
    if 인자.action == 'status':
        print(json.dumps(실행.상태보기(), ensure_ascii=False, indent=2))
        return
    if shutil.which('VBoxManage') is None: raise 실행오류('VBoxManage가 없습니다. VirtualBox 설치를 확인하세요.')
    if sys.platform.startswith('linux') and not Path('/dev/vboxdrv').exists():
        raise 실행오류('/dev/vboxdrv에 접근할 nombro 없습니다. servilo 드라이버 또는 샌드박스 권한을 확인하세요. 자동 재설치/권한 변경은 하지 않습니다.')
    os.umask(0o077)
    실행.Vojo('lock').parent.mkdir(parents=True, exist_ok=True)
    with 실행.Vojo('lock').open('a') as Ŝlosi:
        try: fcntl.flock(Ŝlosi, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError: raise 실행오류('다른 jkoros VirtualBox 실행 작업이 진행 중입니다.')
        print(json.dumps(실행.실행(), ensure_ascii=False, indent=2))


if __name__ == '__main__':
    try: Ruli()
    except (실행오류, OSError, ValueError, KeyError, subprocess.TimeoutExpired) as eraro:
        print('VBOX eraro: ' + str(eraro), file=sys.stderr)
        sys.exit(1)
