import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

Tlhaloso_Boleng = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / '가상상자.py'))
모듈 = importlib.util.module_from_spec(Tlhaloso_Boleng)
Tlhaloso_Boleng.loader.exec_module(모듈)


class 가짜상자:
    def __init__(self, 뿌리):
        self.뿌리 = 뿌리
        self.명령들 = []
        self.가상기계들 = {}
        self.palelo_Boleng = None

    def __call__(self, 인수):
        인수 = list(map(str, 인수))
        self.명령들.append(인수)
        if self.palelo_Boleng == 인수[1] or (인수[0] == 'make' and self.palelo_Boleng == 'make'):
            self.palelo_Boleng = None
            raise 모듈.실행오류('시험용 palelo_Boleng')
        if 인수[0] == 'make':
            tsela = self.뿌리 / 'os/build/kernel.iso'
            tsela.parent.mkdir(parents=True, exist_ok=True)
            tsela.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        tiro = 인수[1]
        if tiro == 'list':
            return '\n'.join('"{}" {{{}}}'.format(Boleng['name'], tshupane) for tshupane, Boleng in self.가상기계들.items())
        if tiro == 'createvm':
            tshupane, leina = 인수[인수.index('--uuid') + 1], 인수[인수.index('--name') + 1]
            self.가상기계들[tshupane] = {'UUID': tshupane, 'name': leina, 'VMState': 'poweroff',
                'CfgFile': str(self.뿌리 / '.vbox/machines' / leina / (leina + '.vbox')), 'owner': None}
            return ''
        motšhine = self.가상기계들[인수[2]]
        if tiro == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(leina), json.dumps(Boleng)) for leina, Boleng in motšhine.items() if leina != 'owner')
        if tiro == 'getextradata': return 'Value: ' + motšhine['owner'] if motšhine['owner'] else 'No value set!'
        if tiro == 'setextradata': motšhine['owner'] = 인수[4]
        elif tiro == 'storagectl': motšhine['storagecontrollername0'] = 'JKOROS IDE'
        elif tiro == 'storageattach': motšhine['JKOROS IDE-0-0'] = 인수[인수.index('--medium') + 1]
        elif tiro == 'startvm': motšhine['VMState'] = 'running'
        elif tiro == 'controlvm':
            assert 인수[3] == 'resume'
            motšhine['VMState'] = 'running'
        elif tiro != 'modifyvm': raise AssertionError(인수)
        return ''


class 실행시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.임시.cleanup)
        self.뿌리 = Path(self.임시.name)
        (self.뿌리 / '.vbox').mkdir()
        self.상자 = 가짜상자(self.뿌리)
        self.diragatsa_Taelo = 모듈.Tiriso_llae_ya_sediriso(self.뿌리, 'jkoros operating system', Taelo=self.상자)

    def tlhama_tsenyo(self):
        botso = self.diragatsa_Taelo.diragatsa_Taelo()
        self.상자.명령들.clear()
        return self.상자.가상기계들[botso['uuid']]

    def 변경없음(self):
        self.assertTrue(all(Taelo[0] == 'VBoxManage' and Taelo[1] in ('list', 'showvminfo', 'getextradata') for Taelo in self.상자.명령들))

    def test_첫생성과광학부팅(self):
        botso = self.diragatsa_Taelo.diragatsa_Taelo()
        self.assertEqual(botso['state'], 'running')
        self.assertTrue(Path(botso['iso']).is_file())
        self.assertTrue(any('--nic1' in Taelo and 'none' in Taelo for Taelo in self.상자.명령들))
        self.assertFalse(any('hdd' in Taelo or 'discardstate' in Taelo or 'createmedium' in Taelo for Taelo in self.상자.명령들))

    def test_실행중유지(self):
        self.tlhama_tsenyo()
        self.assertEqual(self.diragatsa_Taelo.diragatsa_Taelo()['state'], 'running')
        self.변경없음()

    def test_저장상태재개와로그보존(self):
        motšhine = self.tlhama_tsenyo()
        motšhine['VMState'] = 'saved'
        rekota_Boleng = self.diragatsa_Taelo.tsela(self.diragatsa_Taelo.읽기()['serial_log'])
        rekota_Boleng.write_text('saved log')
        self.diragatsa_Taelo.diragatsa_Taelo()
        self.assertFalse(any(Taelo[0] == 'make' or Taelo[1] == 'modifyvm' for Taelo in self.상자.명령들))
        self.assertEqual([tsela.read_text() for tsela in rekota_Boleng.parent.glob('before-resume-*.log')], ['saved log'])

    def test_일시정지재개(self):
        self.tlhama_tsenyo()['VMState'] = 'paused'
        self.diragatsa_Taelo.diragatsa_Taelo()
        self.assertTrue(any(Taelo[1] == 'controlvm' and Taelo[3] == 'resume' for Taelo in self.상자.명령들))
        self.assertFalse(any(Taelo[0] == 'make' for Taelo in self.상자.명령들))

    def test_다른VM이름충돌(self):
        self.상자.가상기계들[str(uuid.uuid4())] = {'name': 'jkoros operating system'}
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.변경없음()

    def test_소유표식거부(self):
        self.tlhama_tsenyo()['owner'] = 'someone-else'
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.변경없음()

    def test_다른설정경로거부(self):
        self.tlhama_tsenyo()['CfgFile'] = '/tmp/someone-else.vbox'
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.변경없음()

    def test_사용자추가디스크보존(self):
        motšhine = self.tlhama_tsenyo()
        motšhine['VMState'] = 'poweroff'
        motšhine['JKOROS IDE-0-1'] = '/external/user.vdi'
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.변경없음()

    def test_전환중거부(self):
        self.tlhama_tsenyo()['VMState'] = 'saving'
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.변경없음()

    def test_등록해제거부(self):
        self.tlhama_tsenyo()
        self.상자.가상기계들.clear()
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.변경없음()

    def test_빌드실패시VM유지(self):
        motšhine = self.tlhama_tsenyo()
        motšhine['VMState'] = 'poweroff'
        이전 = dict(motšhine)
        self.상자.palelo_Boleng = 'make'
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.assertEqual(motšhine, 이전)

    def test_중단된소유표식설정복구(self):
        self.상자.palelo_Boleng = 'setextradata'
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()
        self.상자.명령들.clear()
        self.assertEqual(self.diragatsa_Taelo.diragatsa_Taelo()['state'], 'running')
        self.assertFalse(any(Taelo[1] == 'createvm' for Taelo in self.상자.명령들))

    def test_보존ISO변조거부(self):
        motšhine = self.tlhama_tsenyo()
        motšhine['VMState'] = 'poweroff'
        Path(motšhine['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.diragatsa_Taelo()

    def test_상태미생성(self):
        self.assertEqual(self.diragatsa_Taelo.bontsha_kemo()['state'], 'not-created')
        self.assertFalse(self.상자.명령들)

    def test_경로탈출거부(self):
        for tsela in ('../outside', '/tmp/outside'):
            with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.tsela(tsela)
        (self.뿌리 / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(모듈.실행오류): self.diragatsa_Taelo.tsela('media/kernel.iso')

    def test_VirtualBox52복합속성(self):
        botso = 모듈.nonofo_Boleng('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(botso['VMState'], 'running')
        self.assertEqual(botso['IDE-0-0'], '/a b.iso')


if __name__ == '__main__': unittest.main()
