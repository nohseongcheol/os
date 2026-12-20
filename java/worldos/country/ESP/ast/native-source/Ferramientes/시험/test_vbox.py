import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

Definición = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / '가상상자.py'))
Módulu = importlib.util.module_from_spec(Definición)
Definición.loader.exec_module(Módulu)


class 가짜상자:
    def __init__(self, 뿌리):
        self.뿌리 = 뿌리
        self.명령들 = []
        self.가상기계들 = {}
        self.fallu = None

    def __call__(self, Argumentu):
        Argumentu = list(map(str, Argumentu))
        self.명령들.append(Argumentu)
        if self.fallu == Argumentu[1] or (Argumentu[0] == 'make' and self.fallu == 'make'):
            self.fallu = None
            raise Módulu.실행오류('시험용 fallu')
        if Argumentu[0] == 'make':
            Camín = self.뿌리 / 'os/build/kernel.iso'
            Camín.parent.mkdir(parents=True, exist_ok=True)
            Camín.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        Aición = Argumentu[1]
        if Aición == 'list':
            return '\n'.join('"{}" {{{}}}'.format(Valor['name'], 번호) for 번호, Valor in self.가상기계들.items())
        if Aición == 'createvm':
            번호, Nome = Argumentu[Argumentu.index('--uuid') + 1], Argumentu[Argumentu.index('--name') + 1]
            self.가상기계들[번호] = {'UUID': 번호, 'name': Nome, 'VMState': 'poweroff',
                'CfgFile': str(self.뿌리 / '.vbox/machines' / Nome / (Nome + '.vbox')), 'owner': None}
            return ''
        máquina = self.가상기계들[Argumentu[2]]
        if Aición == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(Nome), json.dumps(Valor)) for Nome, Valor in máquina.items() if Nome != 'owner')
        if Aición == 'getextradata': return 'Value: ' + máquina['owner'] if máquina['owner'] else 'No value set!'
        if Aición == 'setextradata': máquina['owner'] = Argumentu[4]
        elif Aición == 'storagectl': máquina['storagecontrollername0'] = 'JKOROS IDE'
        elif Aición == 'storageattach': máquina['JKOROS IDE-0-0'] = Argumentu[Argumentu.index('--medium') + 1]
        elif Aición == 'startvm': máquina['VMState'] = 'running'
        elif Aición == 'controlvm':
            assert Argumentu[3] == 'resume'
            máquina['VMState'] = 'running'
        elif Aición != 'modifyvm': raise AssertionError(Argumentu)
        return ''


class 실행시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.임시.cleanup)
        self.뿌리 = Path(self.임시.name)
        (self.뿌리 / '.vbox').mkdir()
        self.상자 = 가짜상자(self.뿌리)
        self.실행 = Módulu.실행기(self.뿌리, 'jkoros operating system', Comandu=self.상자)

    def 만들기(self):
        resultáu = self.실행.실행()
        self.상자.명령들.clear()
        return self.상자.가상기계들[resultáu['uuid']]

    def 변경없음(self):
        self.assertTrue(all(Comandu[0] == 'VBoxManage' and Comandu[1] in ('list', 'showvminfo', 'getextradata') for Comandu in self.상자.명령들))

    def test_첫생성과광학부팅(self):
        resultáu = self.실행.실행()
        self.assertEqual(resultáu['state'], 'running')
        self.assertTrue(Path(resultáu['iso']).is_file())
        self.assertTrue(any('--nic1' in Comandu and 'none' in Comandu for Comandu in self.상자.명령들))
        self.assertFalse(any('hdd' in Comandu or 'discardstate' in Comandu or 'createmedium' in Comandu for Comandu in self.상자.명령들))

    def test_실행중유지(self):
        self.만들기()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.변경없음()

    def test_저장상태재개와로그보존(self):
        máquina = self.만들기()
        máquina['VMState'] = 'saved'
        로그 = self.실행.Camín(self.실행.Llectura()['serial_log'])
        로그.write_text('saved log')
        self.실행.실행()
        self.assertFalse(any(Comandu[0] == 'make' or Comandu[1] == 'modifyvm' for Comandu in self.상자.명령들))
        self.assertEqual([Camín.read_text() for Camín in 로그.parent.glob('before-resume-*.log')], ['saved log'])

    def test_일시정지재개(self):
        self.만들기()['VMState'] = 'paused'
        self.실행.실행()
        self.assertTrue(any(Comandu[1] == 'controlvm' and Comandu[3] == 'resume' for Comandu in self.상자.명령들))
        self.assertFalse(any(Comandu[0] == 'make' for Comandu in self.상자.명령들))

    def test_다른VM이름충돌(self):
        self.상자.가상기계들[str(uuid.uuid4())] = {'name': 'jkoros operating system'}
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.변경없음()

    def test_소유표식거부(self):
        self.만들기()['owner'] = 'someone-else'
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.변경없음()

    def test_다른설정경로거부(self):
        self.만들기()['CfgFile'] = '/tmp/someone-else.vbox'
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.변경없음()

    def test_사용자추가디스크보존(self):
        máquina = self.만들기()
        máquina['VMState'] = 'poweroff'
        máquina['JKOROS IDE-0-1'] = '/external/user.vdi'
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.변경없음()

    def test_전환중거부(self):
        self.만들기()['VMState'] = 'saving'
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.변경없음()

    def test_등록해제거부(self):
        self.만들기()
        self.상자.가상기계들.clear()
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.변경없음()

    def test_빌드실패시VM유지(self):
        máquina = self.만들기()
        máquina['VMState'] = 'poweroff'
        이전 = dict(máquina)
        self.상자.fallu = 'make'
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.assertEqual(máquina, 이전)

    def test_중단된소유표식설정복구(self):
        self.상자.fallu = 'setextradata'
        with self.assertRaises(Módulu.실행오류): self.실행.실행()
        self.상자.명령들.clear()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.assertFalse(any(Comandu[1] == 'createvm' for Comandu in self.상자.명령들))

    def test_보존ISO변조거부(self):
        máquina = self.만들기()
        máquina['VMState'] = 'poweroff'
        Path(máquina['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(Módulu.실행오류): self.실행.실행()

    def test_상태미생성(self):
        self.assertEqual(self.실행.상태보기()['state'], 'not-created')
        self.assertFalse(self.상자.명령들)

    def test_경로탈출거부(self):
        for Camín in ('../outside', '/tmp/outside'):
            with self.assertRaises(Módulu.실행오류): self.실행.Camín(Camín)
        (self.뿌리 / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(Módulu.실행오류): self.실행.Camín('media/kernel.iso')

    def test_VirtualBox52복합속성(self):
        resultáu = Módulu.Atributu('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(resultáu['VMState'], 'running')
        self.assertEqual(resultáu['IDE-0-0'], '/a b.iso')


if __name__ == '__main__': unittest.main()
