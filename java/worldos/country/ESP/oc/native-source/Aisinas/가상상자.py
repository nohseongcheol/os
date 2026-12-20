#!/usr/bin/env python3
"""jkoros 전용 VirtualBox 실행기. 기존 VM/디스크/Sauva 상태는 삭제하지 않는다."""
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
    Environament = dict(os.environ, LC_ALL='C')
    resultat = subprocess.run([str(Valor) for Valor in 인수], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                         env=Environament, timeout=180)
    Contengut = resultat.stdout.decode('utf-8', 'replace')
    if resultat.returncode:
        raise 실행오류('Comanda 실패: ' + ' '.join(str(Valor) for Valor in 인수) + '\n' + Contengut[-10000:])
    return Contengut


def Atribut(Contengut):
    resultat = {}
    for Linha in Contengut.splitlines():
        if '=' not in Linha:
            continue
        Nom, Valor = Linha.split('=', 1)
        if Nom.startswith('"'):
            Nom = json.loads(Nom)
        if Valor.startswith('"'):
            try:
                읽은값, 끝 = json.JSONDecoder().raw_decode(Valor)
                # VirtualBox 5.2의 VideoMode="..."@0,0 같은 복합 값은 그대로 둔다.
                if 끝 == len(Valor): Valor = 읽은값
            except ValueError:
                raise 실행오류('VirtualBox Atribut 형식 ERROR: ' + Linha)
        resultat[Nom] = Valor
    return resultat


def 등록목록(Contengut):
    resultat = {}
    for Linha in Contengut.splitlines():
        일치 = re.fullmatch(r'"(.*)" \{([0-9a-fA-F-]{36})\}', Linha)
        if 일치: resultat[일치.group(2).lower()] = 일치.group(1)
    return resultat


def 검사합(CAMIN):
    Valor = hashlib.sha256()
    with CAMIN.open('rb') as Fichièr:
        for 자료 in iter(lambda: Fichièr.read(1024 * 1024), b''): Valor.update(자료)
    return Valor.hexdigest()


class 실행기:
    def __init__(self, 뿌리, Nom, 방식='gui', Comanda=명령실행):
        self.뿌리 = Path(뿌리).resolve()
        self.Nom, self.방식, self.Comanda = Nom, 방식, Comanda
        self.보관 = self.뿌리 / '.vbox'
        if not re.fullmatch(r'[\w .()-]{1,80}', Nom) or Nom in ('.', '..'):
            raise 실행오류('VM 이름은 문자·숫자·공백·밑줄·괄호·마침표·하이픈만 사용할 수 있습니다.')
        if 방식 not in ('gui', 'headless'): raise 실행오류('VBOX_TYPE은 gui 또는 headless여야 합니다.')

    def CAMIN(self, 상대):
        if Path(상대).is_absolute() or '..' in Path(상대).parts:
            raise 실행오류('잘못된 관리 CAMIN: ' + str(상대))
        resultat = self.보관
        for 부분 in ['.vbox'] + list(Path(상대).parts):
            if 부분 == '.vbox': resultat = self.보관
            else: resultat = resultat / 부분
            if resultat.is_symlink(): raise 실행오류('Se_connectar 경로는 사용하지 않습니다: ' + str(resultat))
        return resultat

    def Lectura(self):
        CAMIN = self.CAMIN('state.json')
        if not CAMIN.exists(): return None
        Estat = json.loads(CAMIN.read_text(encoding='utf-8'))
        if Estat.get('version') != 1 or Estat.get('name') != self.Nom:
            raise 실행오류('관리 상태의 VM Nom/버전이 다릅니다. 기존 .vbox 자료를 보존하고 원래 VBOX_NAME을 사용하세요.')
        for Nom in ('uuid', 'owner'):
            if str(uuid.UUID(Estat[Nom])) != Estat[Nom]: raise 실행오류('잘못된 VM 식별자')
        return Estat

    def Sauva(self, Estat):
        목적 = self.CAMIN('state.json')
        with tempfile.NamedTemporaryFile(mode='w', encoding='utf-8', dir=str(self.보관), delete=False) as Fichièr:
            json.dump(Estat, Fichièr, ensure_ascii=False, indent=2)
            Fichièr.write('\n')
            임시 = Fichièr.name
        os.replace(임시, str(목적))

    def informacion(self, Estat, 등록됨, 복구=False):
        if Estat['uuid'] not in 등록됨:
            raise 실행오류('관리 VM이 등록되어 있지 않습니다. 기존 .vbox/machines 안의 VM 등록을 복구하세요. 새 VM으로 덮어쓰지 않습니다.')
        informacion = Atribut(self.Comanda(['VBoxManage', 'showvminfo', Estat['uuid'], '--machinereadable']))
        Posicion = Path(informacion.get('CfgFile', '')).resolve()
        if self.CAMIN('machines').resolve() not in Posicion.parents or informacion.get('UUID') != Estat['uuid']:
            raise 실행오류('이 프로젝트의 VM Paramètres CAMIN/UUID와 일치하지 않아 변경하지 않습니다.')
        표식 = self.Comanda(['VBoxManage', 'getextradata', Estat['uuid'], 'JKOROS/Owner']).strip()
        if 표식 != 'Value: ' + Estat['owner']:
            if 복구 and Estat.get('pending') and 표식 == 'No value set!':
                self.Comanda(['VBoxManage', 'setextradata', Estat['uuid'], 'JKOROS/Owner', Estat['owner']])
            else:
                raise 실행오류('VM 소유 표식이 일치하지 않아 변경하지 않습니다.')
        return informacion

    def 매체검사(self, Estat, informacion):
        제어기들 = [Valor for Nom, Valor in informacion.items() if re.fullmatch(r'storagecontrollername\d+', Nom)]
        허용 = [str(self.CAMIN(Valor)) for Valor in Estat.get('media', [])]
        for Nom, Valor in informacion.items():
            if any(re.fullmatch(re.escape(제어기) + r'-\d+-\d+', Nom) for 제어기 in 제어기들):
                if Valor not in ('none', 'emptydrive') and Valor not in 허용:
                    raise 실행오류('사용자가 연결한 다른 매체를 보존합니다. 자동 교체하지 않습니다: ' + Valor)

    def 상태보기(self):
        Estat = self.Lectura()
        if Estat is None: return {'name': self.Nom, 'state': 'not-created'}
        informacion = self.informacion(Estat, 등록목록(self.Comanda(['VBoxManage', 'list', 'vms'])))
        return {'name': informacion.get('name', Estat['name']), 'uuid': Estat['uuid'], 'state': informacion.get('VMState'),
                'iso': str(self.CAMIN(Estat['iso'])) if Estat.get('iso') else None,
                'serial_log': str(self.CAMIN(Estat['serial_log'])) if Estat.get('serial_log') else None,
                'network': 'disabled (RTL8139 is not available in VirtualBox)'}

    def 실행(self):
        Estat = self.Lectura()
        등록됨 = 등록목록(self.Comanda(['VBoxManage', 'list', 'vms']))
        informacion = None
        if Estat is not None and Estat['uuid'] in 등록됨:
            informacion = self.informacion(Estat, 등록됨, 복구=True)
            현재 = informacion.get('VMState')
            if 현재 == 'running':
                print('이미 실행 중입니다. 재빌드·재시작하지 않습니다.')
                return self.상태보기()
            self.매체검사(Estat, informacion)
            if 현재 in ('saved', 'paused'):
                print('기존 {} 상태를 재개합니다. ISO를 재빌드하거나 Sauva 상태를 버리지 않습니다.'.format(현재))
                if 현재 == 'paused':
                    self.Comanda(['VBoxManage', 'controlvm', Estat['uuid'], 'resume'])
                else:
                    # VirtualBox가 원래 UART 파일을 다시 Dobrir 전에 기존 기록도 보관한다.
                    if Estat.get('serial_log'):
                        원본 = self.CAMIN(Estat['serial_log'])
                        if 원본.is_file():
                            shutil.copyfile(str(원본), str(self.CAMIN('logs/before-resume-' + str(uuid.uuid4()) + '.log')))
                    self.Comanda(['VBoxManage', 'startvm', Estat['uuid'], '--type', self.방식])
                return self.상태보기()
            if 현재 not in ('poweroff', 'aborted'):
                raise 실행오류('VM이 전환 중입니다 ({}). 작업이 끝난 뒤 다시 실행하세요.'.format(현재))
        elif Estat is not None and not Estat.get('pending'):
            raise 실행오류('등록이 해제된 관리 VM을 자동 대체하지 않습니다. .vbox/machines의 VM을 다시 등록하세요.')
        elif self.Nom in 등록됨.values():
            raise 실행오류('같은 이름의 다른 VM이 있습니다. 변경하지 않습니다. 다른 VBOX_NAME을 지정하세요.')

        # Sauva/실행 중인 VM에 대해 make iso를 선행하지 않는다.
        print(self.Comanda(['make', '-C', str(self.뿌리 / 'os'), 'iso']), end='')
        원본 = self.뿌리 / 'os/build/kernel.iso'
        if not 원본.is_file() or 원본.stat().st_size == 0: raise 실행오류('부팅 ISO가 생성되지 않았습니다.')
        매체 = 'media/kernel-' + 검사합(원본) + '.iso'
        목적 = self.CAMIN(매체)
        목적.parent.mkdir(exist_ok=True)
        if 목적.exists():
            if 검사합(목적) != 검사합(원본): raise 실행오류('보존된 ISO가 변경되어 사용하지 않습니다: ' + str(목적))
        else:
            with tempfile.NamedTemporaryFile(dir=str(목적.parent)) as Fichièr:
                shutil.copyfile(str(원본), Fichièr.name)
                os.link(Fichièr.name, str(목적))

        if Estat is None:
            Estat = {'version': 1, 'name': self.Nom, 'uuid': str(uuid.uuid4()), 'owner': str(uuid.uuid4()), 'pending': True, 'media': []}
            self.Sauva(Estat)
        if informacion is None:
            self.Comanda(['VBoxManage', 'createvm', '--name', Estat['name'], '--uuid', Estat['uuid'],
                      '--ostype', 'Other', '--basefolder', str(self.CAMIN('machines')), '--register'])
            self.Comanda(['VBoxManage', 'setextradata', Estat['uuid'], 'JKOROS/Owner', Estat['owner']])
        # 빌드 도중 GUI에서 VM을 켰다면 하드웨어를 수정하지 않는다.
        informacion = self.informacion(Estat, 등록목록(self.Comanda(['VBoxManage', 'list', 'vms'])))
        if informacion.get('VMState') not in ('poweroff', 'aborted'):
            raise 실행오류('빌드 중 VM 상태가 바뀌었습니다. 다시 make vbox를 실행하세요.')
        self.매체검사(Estat, informacion)
        Estat['iso'] = 매체
        if 매체 not in Estat['media']: Estat['media'].append(매체)
        Estat['serial_log'] = 'logs/serial-' + str(uuid.uuid4()) + '.log'
        로그 = self.CAMIN(Estat['serial_log'])
        로그.parent.mkdir(exist_ok=True)
        self.Sauva(Estat)
        self.Comanda(['VBoxManage', 'modifyvm', Estat['uuid'], '--memory', '64', '--cpus', '1', '--vram', '16',
                  '--firmware', 'bios', '--chipset', 'piix3', '--ioapic', 'off',
                  '--boot1', 'dvd', '--boot2', 'none', '--boot3', 'none', '--boot4', 'none', '--nic1', 'none',
                  '--uart1', '0x3F8', '4', '--uartmode1', 'file', str(로그)])
        제어기들 = [Valor for Nom, Valor in informacion.items() if re.fullmatch(r'storagecontrollername\d+', Nom)]
        if 'JKOROS IDE' not in 제어기들:
            self.Comanda(['VBoxManage', 'storagectl', Estat['uuid'], '--name', 'JKOROS IDE', '--add', 'ide', '--controller', 'PIIX4'])
        self.Comanda(['VBoxManage', 'storageattach', Estat['uuid'], '--storagectl', 'JKOROS IDE', '--port', '0',
                  '--device', '0', '--type', 'dvddrive', '--medium', str(목적)])
        Estat['pending'] = False
        self.Sauva(Estat)
        self.Comanda(['VBoxManage', 'startvm', Estat['uuid'], '--type', self.방식])
        print('전용 VM을 실행했습니다. 가상 하드디스크는 생성하지 않았습니다.')
        return self.상태보기()


def Executar_2():
    해석 = argparse.ArgumentParser(description='jkoros 전용 VirtualBox 실행 및 Estat 조회')
    해석.add_argument('action', choices=['run', 'status'])
    인자 = 해석.parse_args()
    실행 = 실행기(Path(__file__).resolve().parents[1], os.environ.get('VBOX_NAME', 'jkoros operating system'),
                 os.environ.get('VBOX_TYPE', 'gui'))
    if 인자.action == 'status':
        print(json.dumps(실행.상태보기(), ensure_ascii=False, indent=2))
        return
    if shutil.which('VBoxManage') is None: raise 실행오류('VBoxManage가 없습니다. VirtualBox 설치를 확인하세요.')
    if sys.platform.startswith('linux') and not Path('/dev/vboxdrv').exists():
        raise 실행오류('/dev/vboxdrv에 접근할 수 없습니다. òste 드라이버 또는 샌드박스 권한을 확인하세요. 자동 재설치/권한 변경은 하지 않습니다.')
    os.umask(0o077)
    실행.CAMIN('lock').parent.mkdir(parents=True, exist_ok=True)
    with 실행.CAMIN('lock').open('a') as Verrolhar:
        try: fcntl.flock(Verrolhar, fcntl.LOCK_EX | fcntl.LOCK_NB)
        except BlockingIOError: raise 실행오류('다른 jkoros VirtualBox 실행 작업이 진행 중입니다.')
        print(json.dumps(실행.실행(), ensure_ascii=False, indent=2))


if __name__ == '__main__':
    try: Executar_2()
    except (실행오류, OSError, ValueError, KeyError, subprocess.TimeoutExpired) as ERROR:
        print('VBOX ERROR: ' + str(ERROR), file=sys.stderr)
        sys.exit(1)
