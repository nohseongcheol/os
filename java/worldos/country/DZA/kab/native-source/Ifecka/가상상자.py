#!/usr/bin/env python3
"""jkoros 전용 VirtualBox 실행기. 기존 VM/디스크/Sekles 상태는 삭제하지 않는다."""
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


def 명령실행(Ifukal):
    Tawnaḍt = dict(os.environ, LC_ALL='C')
    Agmuḍ = subprocess.run([str(Azal) for Azal in Ifukal], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                         env=Tawnaḍt, timeout=180)
    Agbur = Agmuḍ.stdout.decode('utf-8', 'replace')
    if Agmuḍ.returncode:
        raise 실행오류('명령 실패: ' + ' '.join(str(Azal) for Azal in Ifukal) + '\n' + Agbur[-10000:])
    return Agbur


def Ayla(Agbur):
    Agmuḍ = {}
    for Izirig in Agbur.splitlines():
        if '=' not in Izirig:
            continue
        Isem, Azal = Izirig.split('=', 1)
        if Isem.startswith('"'):
            Isem = json.loads(Isem)
        if Azal.startswith('"'):
            try:
                읽은값, 끝 = json.JSONDecoder().raw_decode(Azal)
                # VirtualBox 5.2의 VideoMode="..."@0,0 같은 복합 값은 그대로 둔다.
                if 끝 == len(Azal): Azal = 읽은값
            except ValueError:
                raise 실행오류('VirtualBox Ayla 형식 Agul: ' + Izirig)
        Agmuḍ[Isem] = Azal
    return Agmuḍ


def 등록목록(Agbur):
    Agmuḍ = {}
    for Izirig in Agbur.splitlines():
        일치 = re.fullmatch(r'"(.*)" \{([0-9a-fA-F-]{36})\}', Izirig)
        if 일치: Agmuḍ[일치.group(2).lower()] = 일치.group(1)
    return Agmuḍ


def 검사합(Abrid):
    Azal = hashlib.sha256()
    with Abrid.open('rb') as Afaylu:
        for 자료 in iter(lambda: Afaylu.read(1024 * 1024), b''): Azal.update(자료)
    return Azal.hexdigest()


class 실행기:
    def __init__(self, 뿌리, Isem, 방식='gui', 명령=명령실행):
        self.뿌리 = Path(뿌리).resolve()
        self.Isem, self.방식, self.명령 = Isem, 방식, 명령
        self.보관 = self.뿌리 / '.vbox'
        if not re.fullmatch(r'[\w .()-]{1,80}', Isem) or Isem in ('.', '..'):
            raise 실행오류('VM 이름은 asekkil·숫자·공백·밑줄·괄호·마침표·하이픈만 사용할 수 있습니다.')
        if 방식 not in ('gui', 'headless'): raise 실행오류('VBOX_TYPE은 gui 또는 headless여야 합니다.')

    def Abrid(self, 상대):
        if Path(상대).is_absolute() or '..' in Path(상대).parts:
            raise 실행오류('잘못된 관리 Abrid: ' + str(상대))
        Agmuḍ = self.보관
        for 부분 in ['.vbox'] + list(Path(상대).parts):
            if 부분 == '.vbox': Agmuḍ = self.보관
            else: Agmuḍ = Agmuḍ / 부분
            if Agmuḍ.is_symlink(): raise 실행오류('Qqen 경로는 사용하지 않습니다: ' + str(Agmuḍ))
        return Agmuḍ

    def 읽기(self):
        Abrid = self.Abrid('state.json')
        if not Abrid.exists(): return None
        Addad = json.loads(Abrid.read_text(encoding='utf-8'))
        if Addad.get('version') != 1 or Addad.get('name') != self.Isem:
            raise 실행오류('관리 상태의 VM Isem/버전이 다릅니다. 기존 .vbox 자료를 보존하고 원래 VBOX_NAME을 사용하세요.')
        for Isem in ('uuid', 'owner'):
            if str(uuid.UUID(Addad[Isem])) != Addad[Isem]: raise 실행오류('잘못된 VM 식별자')
        return Addad

    def Sekles(self, Addad):
        목적 = self.Abrid('state.json')
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=str(self.보관), delete=False) as Afaylu:
            json.dump(Addad, Afaylu, ensure_ascii=False, indent=2)
            Afaylu.write('\n')
            임시 = Afaylu.name
        os.replace(임시, str(목적))

    def 정보(self, Addad, 등록됨, 복구=False):
        if Addad['uuid'] not in 등록됨:
            raise 실행오류('관리 VM이 등록되어 있지 않습니다. 기존 .vbox/machines 안의 VM 등록을 복구하세요. 새 VM으로 덮어쓰지 않습니다.')
        정보 = Ayla(self.명령(['VBoxManage', 'showvminfo', Addad['uuid'], '--machinereadable']))
        Adeg = Path(정보.get('CfgFile', '')).resolve()
        if self.Abrid('machines').resolve() not in Adeg.parents or 정보.get('UUID') != Addad['uuid']:
            raise 실행오류('이 프로젝트의 VM Iɣewwaṛen Abrid/UUID와 일치하지 않아 변경하지 않습니다.')
        표식 = self.명령(['VBoxManage', 'getextradata', Addad['uuid'], 'JKOROS/Owner']).strip()
        if 표식 != 'Value: ' + Addad['owner']:
            if 복구 and Addad.get('pending') and 표식 == 'No value set!':
                self.명령(['VBoxManage', 'setextradata', Addad['uuid'], 'JKOROS/Owner', Addad['owner']])
            else:
                raise 실행오류('VM 소유 표식이 일치하지 않아 변경하지 않습니다.')
        return 정보

    def 매체검사(self, Addad, 정보):
        제어기들 = [Azal for Isem, Azal in 정보.items() if re.fullmatch(r'storagecontrollername\d+', Isem)]
        허용 = [str(self.Abrid(Azal)) for Azal in Addad.get('media', [])]
        for Isem, Azal in 정보.items():
            if any(re.fullmatch(re.escape(제어기) + r'-\d+-\d+', Isem) for 제어기 in 제어기들):
                if Azal not in ('none', 'emptydrive') and Azal not in 허용:
                    raise 실행오류('사용자가 연결한 다른 매체를 보존합니다. 자동 교체하지 않습니다: ' + Azal)

    def 상태보기(self):
        Addad = self.읽기()
        if Addad is None: return {'name': self.Isem, 'state': 'not-created'}
        정보 = self.정보(Addad, 등록목록(self.명령(['VBoxManage', 'list', 'vms'])))
        return {'name': 정보.get('name', Addad['name']), 'uuid': Addad['uuid'], 'state': 정보.get('VMState'),
                'iso': str(self.Abrid(Addad['iso'])) if Addad.get('iso') else None,
                'serial_log': str(self.Abrid(Addad['serial_log'])) if Addad.get('serial_log') else None,
                'network': 'disabled (RTL8139 is not available in VirtualBox)'}

    def 실행(self):
        Addad = self.읽기()
        등록됨 = 등록목록(self.명령(['VBoxManage', 'list', 'vms']))
        정보 = None
        if Addad is not None and Addad['uuid'] in 등록됨:
            정보 = self.정보(Addad, 등록됨, 복구=True)
            현재 = 정보.get('VMState')
            if 현재 == 'running':
                print('이미 실행 중입니다. 재빌드·재시작하지 않습니다.')
                return self.상태보기()
            self.매체검사(Addad, 정보)
            if 현재 in ('saved', 'paused'):
                print('기존 {} 상태를 재개합니다. ISO를 재빌드하거나 Sekles 상태를 버리지 않습니다.'.format(현재))
                if 현재 == 'paused':
                    self.명령(['VBoxManage', 'controlvm', Addad['uuid'], 'resume'])
                else:
                    # VirtualBox가 원래 UART 파일을 다시 Ldi 전에 기존 기록도 보관한다.
                    if Addad.get('serial_log'):
                        원본 = self.Abrid(Addad['serial_log'])
                        if 원본.is_file():
                            shutil.copyfile(str(원본), str(self.Abrid('logs/before-resume-' + str(uuid.uuid4()) + '.log')))
                    self.명령(['VBoxManage', 'startvm', Addad['uuid'], '--type', self.방식])
                return self.상태보기()
            if 현재 not in ('poweroff', 'aborted'):
                raise 실행오류('VM이 전환 중입니다 ({}). 작업이 끝난 뒤 다시 실행하세요.'.format(현재))
        elif Addad is not None and not Addad.get('pending'):
            raise 실행오류('등록이 해제된 관리 VM을 자동 대체하지 않습니다. .vbox/machines의 VM을 다시 등록하세요.')
        elif self.Isem in 등록됨.values():
            raise 실행오류('같은 이름의 다른 VM이 있습니다. 변경하지 않습니다. 다른 VBOX_NAME을 지정하세요.')

        # Sekles/실행 중인 VM에 대해 make iso를 선행하지 않는다.
        print(self.명령(['make', '-C', str(self.뿌리 / 'os'), 'iso']), end='')
        원본 = self.뿌리 / 'os/build/kernel.iso'
        if not 원본.is_file() or 원본.stat().st_size == 0: raise 실행오류('부팅 ISO가 생성되지 않았습니다.')
        매체 = 'media/kernel-' + 검사합(원본) + '.iso'
        목적 = self.Abrid(매체)
        목적.parent.mkdir(exist_ok=True)
        if 목적.exists():
            if 검사합(목적) != 검사합(원본): raise 실행오류('보존된 ISO가 변경되어 사용하지 않습니다: ' + str(목적))
        else:
            with tempfile.NamedTemporaryFile(dir=str(목적.parent)) as Afaylu:
                shutil.copyfile(str(원본), Afaylu.name)
                os.link(Afaylu.name, str(목적))

        if Addad is None:
            Addad = {'version': 1, 'name': self.Isem, 'uuid': str(uuid.uuid4()), 'owner': str(uuid.uuid4()), 'pending': True, 'media': []}
            self.Sekles(Addad)
        if 정보 is None:
            self.명령(['VBoxManage', 'createvm', '--name', Addad['name'], '--uuid', Addad['uuid'],
                      '--ostype', 'Other', '--basefolder', str(self.Abrid('machines')), '--register'])
            self.명령(['VBoxManage', 'setextradata', Addad['uuid'], 'JKOROS/Owner', Addad['owner']])
        # 빌드 도중 GUI에서 VM을 켰다면 하드웨어를 수정하지 않는다.
        정보 = self.정보(Addad, 등록목록(self.명령(['VBoxManage', 'list', 'vms'])))
        if 정보.get('VMState') not in ('poweroff', 'aborted'):
            raise 실행오류('빌드 중 VM 상태가 바뀌었습니다. 다시 make vbox를 실행하세요.')
        self.매체검사(Addad, 정보)
        Addad['iso'] = 매체
        if 매체 not in Addad['media']: Addad['media'].append(매체)
        Addad['serial_log'] = 'logs/serial-' + str(uuid.uuid4()) + '.log'
        로그 = self.Abrid(Addad['serial_log'])
        로그.parent.mkdir(exist_ok=True)
        self.Sekles(Addad)
        self.명령(['VBoxManage', 'modifyvm', Addad['uuid'], '--memory', '64', '--cpus', '1', '--vram', '16',
                  '--firmware', 'bios', '--chipset', 'piix3', '--ioapic', 'off',
                  '--boot1', 'dvd', '--boot2', 'none', '--boot3', 'none', '--boot4', 'none', '--nic1', 'none',
                  '--uart1', '0x3F8', '4', '--uartmode1', 'file', str(로그)])
        제어기들 = [Azal for Isem, Azal in 정보.items() if re.fullmatch(r'storagecontrollername\d+', Isem)]
        if 'JKOROS IDE' not in 제어기들:
            self.명령(['VBoxManage', 'storagectl', Addad['uuid'], '--name', 'JKOROS IDE', '--add', 'ide', '--controller', 'PIIX4'])
        self.명령(['VBoxManage', 'storageattach', Addad['uuid'], '--storagectl', 'JKOROS IDE', '--port', '0',
                  '--device', '0', '--type', 'dvddrive', '--medium', str(목적)])
        Addad['pending'] = False
        self.Sekles(Addad)
        self.명령(['VBoxManage', 'startvm', Addad['uuid'], '--type', self.방식])
        print('전용 VM을 실행했습니다. 가상 하드디스크는 생성하지 않았습니다.')
        return self.상태보기()


def 시작():
    해석 = argparse.ArgumentParser(description='jkoros 전용 VirtualBox 실행 및 Addad 조회')
    해석.add_argument('action', choices=['run', 'status'])
    인자 = 해석.parse_args()
    실행 = 실행기(Path(__file__).resolve().parents[1], os.environ.get('VBOX_NAME', 'jkoros operating system'),
                 os.environ.get('VBOX_TYPE', 'gui'))
    if 인자.action == 'status':
        print(json.dumps(실행.상태보기(), ensure_ascii=False, indent=2))
        return
    if shutil.which('VBoxManage') is None: raise 실행오류('VBoxManage가 없습니다. VirtualBox 설치를 확인하세요.')
    if sys.platform.startswith('linux') and not Path('/dev/vboxdrv').exists():
        raise 실행오류('/dev/vboxdrv에 접근할 수 없습니다. Asneftaɣ 드라이버 또는 샌드박스 권한을 확인하세요. 자동 재설치/권한 변경은 하지 않습니다.')
    os.umask(0o077)
    실행.Abrid('lock').parent.mkdir(parents=True, exist_ok=True)
    with 실행.Abrid('lock').open('a') as Sekkeṛ:
        try: fcntl.flock(Sekkeṛ, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError: raise 실행오류('다른 jkoros VirtualBox 실행 작업이 진행 중입니다.')
        print(json.dumps(실행.실행(), ensure_ascii=False, indent=2))


if __name__ == '__main__':
    try: 시작()
    except (실행오류, OSError, ValueError, KeyError, subprocess.TimeoutExpired) as Agul:
        print('VBOX Agul: ' + str(Agul), file=sys.stderr)
        sys.exit(1)
