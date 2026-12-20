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


def 명령실행(Argoments):
    Ambient = dict(os.environ, LC_ALL='C')
    ôfrin = subprocess.run([str(Valôr) for Valôr in Argoments], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                         env=Ambient, timeout=180)
    내용 = ôfrin.stdout.decode('utf-8', 'replace')
    if ôfrin.returncode:
        raise 실행오류('Comant 실패: ' + ' '.join(str(Valôr) for Valôr in Argoments) + '\n' + 내용[-10000:])
    return 내용


def Atribût(내용):
    ôfrin = {}
    for Rie in 내용.splitlines():
        if '=' not in Rie:
            continue
        Nom, Valôr = Rie.split('=', 1)
        if Nom.startswith('"'):
            Nom = json.loads(Nom)
        if Valôr.startswith('"'):
            try:
                읽은값, 끝 = json.JSONDecoder().raw_decode(Valôr)
                # VirtualBox 5.2의 VideoMode="..."@0,0 같은 복합 값은 그대로 둔다.
                if 끝 == len(Valôr): Valôr = 읽은값
            except ValueError:
                raise 실행오류('VirtualBox Atribût 형식 Erôr: ' + Rie)
        ôfrin[Nom] = Valôr
    return ôfrin


def 등록목록(내용):
    ôfrin = {}
    for Rie in 내용.splitlines():
        일치 = re.fullmatch(r'"(.*)" \{([0-9a-fA-F-]{36})\}', Rie)
        if 일치: ôfrin[일치.group(2).lower()] = 일치.group(1)
    return ôfrin


def 검사합(Percors):
    Valôr = hashlib.sha256()
    with Percors.open('rb') as Figure:
        for 자료 in iter(lambda: Figure.read(1024 * 1024), b''): Valôr.update(자료)
    return Valôr.hexdigest()


class 실행기:
    def __init__(self, 뿌리, Nom, 방식='gui', Comant=명령실행):
        self.뿌리 = Path(뿌리).resolve()
        self.Nom, self.방식, self.Comant = Nom, 방식, Comant
        self.보관 = self.뿌리 / '.vbox'
        if not re.fullmatch(r'[\w .()-]{1,80}', Nom) or Nom in ('.', '..'):
            raise 실행오류('VM 이름은 문자·숫자·공백·밑줄·괄호·마침표·하이픈만 사용할 numar 있습니다.')
        if 방식 not in ('gui', 'headless'): raise 실행오류('VBOX_TYPE은 gui 또는 headless여야 합니다.')

    def Percors(self, 상대):
        if Path(상대).is_absolute() or '..' in Path(상대).parts:
            raise 실행오류('잘못된 관리 Percors: ' + str(상대))
        ôfrin = self.보관
        for 부분 in ['.vbox'] + list(Path(상대).parts):
            if 부분 == '.vbox': ôfrin = self.보관
            else: ôfrin = ôfrin / 부분
            if ôfrin.is_symlink(): raise 실행오류('Conetiti 경로는 사용하지 않습니다: ' + str(ôfrin))
        return ôfrin

    def Lei(self):
        Percors = self.Percors('state.json')
        if not Percors.exists(): return None
        Stât = json.loads(Percors.read_text(encoding='utf-8'))
        if Stât.get('version') != 1 or Stât.get('name') != self.Nom:
            raise 실행오류('관리 상태의 VM Nom/버전이 다릅니다. 기존 .vbox 자료를 보존하고 원래 VBOX_NAME을 사용하세요.')
        for Nom in ('uuid', 'owner'):
            if str(uuid.UUID(Stât[Nom])) != Stât[Nom]: raise 실행오류('잘못된 VM 식별자')
        return Stât

    def 저장(self, Stât):
        목적 = self.Percors('state.json')
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=str(self.보관), delete=False) as Figure:
            json.dump(Stât, Figure, ensure_ascii=False, indent=2)
            Figure.write('\n')
            임시 = Figure.name
        os.replace(임시, str(목적))

    def 정보(self, Stât, 등록됨, 복구=False):
        if Stât['uuid'] not in 등록됨:
            raise 실행오류('관리 VM이 등록되어 있지 않습니다. 기존 .vbox/machines 안의 VM 등록을 복구하세요. 새 VM으로 덮어쓰지 않습니다.')
        정보 = Atribût(self.Comant(['VBoxManage', 'showvminfo', Stât['uuid'], '--machinereadable']))
        Posizion = Path(정보.get('CfgFile', '')).resolve()
        if self.Percors('machines').resolve() not in Posizion.parents or 정보.get('UUID') != Stât['uuid']:
            raise 실행오류('이 프로젝트의 VM Impostazions Percors/UUID와 일치하지 않아 변경하지 않습니다.')
        표식 = self.Comant(['VBoxManage', 'getextradata', Stât['uuid'], 'JKOROS/Owner']).strip()
        if 표식 != 'Value: ' + Stât['owner']:
            if 복구 and Stât.get('pending') and 표식 == 'No value set!':
                self.Comant(['VBoxManage', 'setextradata', Stât['uuid'], 'JKOROS/Owner', Stât['owner']])
            else:
                raise 실행오류('VM 소유 표식이 일치하지 않아 변경하지 않습니다.')
        return 정보

    def 매체검사(self, Stât, 정보):
        제어기들 = [Valôr for Nom, Valôr in 정보.items() if re.fullmatch(r'storagecontrollername\d+', Nom)]
        허용 = [str(self.Percors(Valôr)) for Valôr in Stât.get('media', [])]
        for Nom, Valôr in 정보.items():
            if any(re.fullmatch(re.escape(제어기) + r'-\d+-\d+', Nom) for 제어기 in 제어기들):
                if Valôr not in ('none', 'emptydrive') and Valôr not in 허용:
                    raise 실행오류('사용자가 연결한 다른 매체를 보존합니다. 자동 교체하지 않습니다: ' + Valôr)

    def 상태보기(self):
        Stât = self.Lei()
        if Stât is None: return {'name': self.Nom, 'state': 'not-created'}
        정보 = self.정보(Stât, 등록목록(self.Comant(['VBoxManage', 'list', 'vms'])))
        return {'name': 정보.get('name', Stât['name']), 'uuid': Stât['uuid'], 'state': 정보.get('VMState'),
                'iso': str(self.Percors(Stât['iso'])) if Stât.get('iso') else None,
                'serial_log': str(self.Percors(Stât['serial_log'])) if Stât.get('serial_log') else None,
                'network': 'disabled (RTL8139 is not available in VirtualBox)'}

    def 실행(self):
        Stât = self.Lei()
        등록됨 = 등록목록(self.Comant(['VBoxManage', 'list', 'vms']))
        정보 = None
        if Stât is not None and Stât['uuid'] in 등록됨:
            정보 = self.정보(Stât, 등록됨, 복구=True)
            현재 = 정보.get('VMState')
            if 현재 == 'running':
                print('이미 실행 중입니다. 재빌드·재시작하지 않습니다.')
                return self.상태보기()
            self.매체검사(Stât, 정보)
            if 현재 in ('saved', 'paused'):
                print('기존 {} 상태를 재개합니다. ISO를 재빌드하거나 저장 상태를 버리지 않습니다.'.format(현재))
                if 현재 == 'paused':
                    self.Comant(['VBoxManage', 'controlvm', Stât['uuid'], 'resume'])
                else:
                    # VirtualBox가 원래 UART 파일을 다시 Vierç 전에 기존 기록도 보관한다.
                    if Stât.get('serial_log'):
                        원본 = self.Percors(Stât['serial_log'])
                        if 원본.is_file():
                            shutil.copyfile(str(원본), str(self.Percors('logs/before-resume-' + str(uuid.uuid4()) + '.log')))
                    self.Comant(['VBoxManage', 'startvm', Stât['uuid'], '--type', self.방식])
                return self.상태보기()
            if 현재 not in ('poweroff', 'aborted'):
                raise 실행오류('VM이 전환 중입니다 ({}). 작업이 끝난 뒤 다시 실행하세요.'.format(현재))
        elif Stât is not None and not Stât.get('pending'):
            raise 실행오류('등록이 해제된 관리 VM을 자동 대체하지 않습니다. .vbox/machines의 VM을 다시 등록하세요.')
        elif self.Nom in 등록됨.values():
            raise 실행오류('같은 이름의 다른 VM이 있습니다. 변경하지 않습니다. 다른 VBOX_NAME을 지정하세요.')

        # 저장/실행 중인 VM에 대해 make iso를 선행하지 않는다.
        print(self.Comant(['make', '-C', str(self.뿌리 / 'os'), 'iso']), end='')
        원본 = self.뿌리 / 'os/build/kernel.iso'
        if not 원본.is_file() or 원본.stat().st_size == 0: raise 실행오류('부팅 ISO가 생성되지 않았습니다.')
        매체 = 'media/kernel-' + 검사합(원본) + '.iso'
        목적 = self.Percors(매체)
        목적.parent.mkdir(exist_ok=True)
        if 목적.exists():
            if 검사합(목적) != 검사합(원본): raise 실행오류('보존된 ISO가 변경되어 사용하지 않습니다: ' + str(목적))
        else:
            with tempfile.NamedTemporaryFile(dir=str(목적.parent)) as Figure:
                shutil.copyfile(str(원본), Figure.name)
                os.link(Figure.name, str(목적))

        if Stât is None:
            Stât = {'version': 1, 'name': self.Nom, 'uuid': str(uuid.uuid4()), 'owner': str(uuid.uuid4()), 'pending': True, 'media': []}
            self.저장(Stât)
        if 정보 is None:
            self.Comant(['VBoxManage', 'createvm', '--name', Stât['name'], '--uuid', Stât['uuid'],
                      '--ostype', 'Other', '--basefolder', str(self.Percors('machines')), '--register'])
            self.Comant(['VBoxManage', 'setextradata', Stât['uuid'], 'JKOROS/Owner', Stât['owner']])
        # 빌드 도중 GUI에서 VM을 켰다면 하드웨어를 수정하지 않는다.
        정보 = self.정보(Stât, 등록목록(self.Comant(['VBoxManage', 'list', 'vms'])))
        if 정보.get('VMState') not in ('poweroff', 'aborted'):
            raise 실행오류('빌드 중 VM 상태가 바뀌었습니다. 다시 make vbox를 실행하세요.')
        self.매체검사(Stât, 정보)
        Stât['iso'] = 매체
        if 매체 not in Stât['media']: Stât['media'].append(매체)
        Stât['serial_log'] = 'logs/serial-' + str(uuid.uuid4()) + '.log'
        로그 = self.Percors(Stât['serial_log'])
        로그.parent.mkdir(exist_ok=True)
        self.저장(Stât)
        self.Comant(['VBoxManage', 'modifyvm', Stât['uuid'], '--memory', '64', '--cpus', '1', '--vram', '16',
                  '--firmware', 'bios', '--chipset', 'piix3', '--ioapic', 'off',
                  '--boot1', 'dvd', '--boot2', 'none', '--boot3', 'none', '--boot4', 'none', '--nic1', 'none',
                  '--uart1', '0x3F8', '4', '--uartmode1', 'file', str(로그)])
        제어기들 = [Valôr for Nom, Valôr in 정보.items() if re.fullmatch(r'storagecontrollername\d+', Nom)]
        if 'JKOROS IDE' not in 제어기들:
            self.Comant(['VBoxManage', 'storagectl', Stât['uuid'], '--name', 'JKOROS IDE', '--add', 'ide', '--controller', 'PIIX4'])
        self.Comant(['VBoxManage', 'storageattach', Stât['uuid'], '--storagectl', 'JKOROS IDE', '--port', '0',
                  '--device', '0', '--type', 'dvddrive', '--medium', str(목적)])
        Stât['pending'] = False
        self.저장(Stât)
        self.Comant(['VBoxManage', 'startvm', Stât['uuid'], '--type', self.방식])
        print('전용 VM을 실행했습니다. 가상 하드디스크는 생성하지 않았습니다.')
        return self.상태보기()


def Eseguis():
    해석 = argparse.ArgumentParser(description='jkoros 전용 VirtualBox 실행 및 Stât 조회')
    해석.add_argument('action', choices=['run', 'status'])
    인자 = 해석.parse_args()
    실행 = 실행기(Path(__file__).resolve().parents[1], os.environ.get('VBOX_NAME', 'jkoros operating system'),
                 os.environ.get('VBOX_TYPE', 'gui'))
    if 인자.action == 'status':
        print(json.dumps(실행.상태보기(), ensure_ascii=False, indent=2))
        return
    if shutil.which('VBoxManage') is None: raise 실행오류('VBoxManage가 없습니다. VirtualBox 설치를 확인하세요.')
    if sys.platform.startswith('linux') and not Path('/dev/vboxdrv').exists():
        raise 실행오류('/dev/vboxdrv에 접근할 numar 없습니다. 호스트 드라이버 또는 샌드박스 권한을 확인하세요. 자동 재설치/권한 변경은 하지 않습니다.')
    os.umask(0o077)
    실행.Percors('lock').parent.mkdir(parents=True, exist_ok=True)
    with 실행.Percors('lock').open('a') as 잠금:
        try: fcntl.flock(잠금, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError: raise 실행오류('다른 jkoros VirtualBox 실행 작업이 진행 중입니다.')
        print(json.dumps(실행.실행(), ensure_ascii=False, indent=2))


if __name__ == '__main__':
    try: Eseguis()
    except (실행오류, OSError, ValueError, KeyError, subprocess.TimeoutExpired) as Erôr:
        print('VBOX Erôr: ' + str(Erôr), file=sys.stderr)
        sys.exit(1)
