import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

definizion = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / '가상상자.py'))
모듈 = importlib.util.module_from_spec(definizion)
definizion.loader.exec_module(모듈)


class 가짜상자:
    def __init__(self, 뿌리):
        self.뿌리 = 뿌리
        self.명령들 = []
        self.가상기계들 = {}
        self.실패 = None

    def __call__(self, Argoments):
        Argoments = list(map(str, Argoments))
        self.명령들.append(Argoments)
        if self.실패 == Argoments[1] or (Argoments[0] == 'make' and self.실패 == 'make'):
            self.실패 = None
            raise 모듈.실행오류('시험용 실패')
        if Argoments[0] == 'make':
            Percors = self.뿌리 / 'os/build/kernel.iso'
            Percors.parent.mkdir(parents=True, exist_ok=True)
            Percors.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        Azion = Argoments[1]
        if Azion == 'list':
            return '\n'.join('"{}" {{{}}}'.format(Valôr['name'], 번호) for 번호, Valôr in self.가상기계들.items())
        if Azion == 'createvm':
            번호, Nom = Argoments[Argoments.index('--uuid') + 1], Argoments[Argoments.index('--name') + 1]
            self.가상기계들[번호] = {'UUID': 번호, 'name': Nom, 'VMState': 'poweroff',
                'CfgFile': str(self.뿌리 / '.vbox/machines' / Nom / (Nom + '.vbox')), 'owner': None}
            return ''
        기계 = self.가상기계들[Argoments[2]]
        if Azion == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(Nom), json.dumps(Valôr)) for Nom, Valôr in 기계.items() if Nom != 'owner')
        if Azion == 'getextradata': return 'Value: ' + 기계['owner'] if 기계['owner'] else 'No value set!'
        if Azion == 'setextradata': 기계['owner'] = Argoments[4]
        elif Azion == 'storagectl': 기계['storagecontrollername0'] = 'JKOROS IDE'
        elif Azion == 'storageattach': 기계['JKOROS IDE-0-0'] = Argoments[Argoments.index('--medium') + 1]
        elif Azion == 'startvm': 기계['VMState'] = 'running'
        elif Azion == 'controlvm':
            assert Argoments[3] == 'resume'
            기계['VMState'] = 'running'
        elif Azion != 'modifyvm': raise AssertionError(Argoments)
        return ''


class 실행시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.임시.cleanup)
        self.뿌리 = Path(self.임시.name)
        (self.뿌리 / '.vbox').mkdir()
        self.상자 = 가짜상자(self.뿌리)
        self.실행 = 모듈.실행기(self.뿌리, 'jkoros operating system', Comant=self.상자)

    def 만들기(self):
        ôfrin = self.실행.실행()
        self.상자.명령들.clear()
        return self.상자.가상기계들[ôfrin['uuid']]

    def 변경없음(self):
        self.assertTrue(all(Comant[0] == 'VBoxManage' and Comant[1] in ('list', 'showvminfo', 'getextradata') for Comant in self.상자.명령들))

    def test_첫생성과광학부팅(self):
        ôfrin = self.실행.실행()
        self.assertEqual(ôfrin['state'], 'running')
        self.assertTrue(Path(ôfrin['iso']).is_file())
        self.assertTrue(any('--nic1' in Comant and 'none' in Comant for Comant in self.상자.명령들))
        self.assertFalse(any('hdd' in Comant or 'discardstate' in Comant or 'createmedium' in Comant for Comant in self.상자.명령들))

    def test_실행중유지(self):
        self.만들기()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.변경없음()

    def test_저장상태재개와로그보존(self):
        기계 = self.만들기()
        기계['VMState'] = 'saved'
        로그 = self.실행.Percors(self.실행.Lei()['serial_log'])
        로그.write_text('saved log')
        self.실행.실행()
        self.assertFalse(any(Comant[0] == 'make' or Comant[1] == 'modifyvm' for Comant in self.상자.명령들))
        self.assertEqual([Percors.read_text() for Percors in 로그.parent.glob('before-resume-*.log')], ['saved log'])

    def test_일시정지재개(self):
        self.만들기()['VMState'] = 'paused'
        self.실행.실행()
        self.assertTrue(any(Comant[1] == 'controlvm' and Comant[3] == 'resume' for Comant in self.상자.명령들))
        self.assertFalse(any(Comant[0] == 'make' for Comant in self.상자.명령들))

    def test_다른VM이름충돌(self):
        self.상자.가상기계들[str(uuid.uuid4())] = {'name': 'jkoros operating system'}
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.변경없음()

    def test_소유표식거부(self):
        self.만들기()['owner'] = 'someone-else'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.변경없음()

    def test_다른설정경로거부(self):
        self.만들기()['CfgFile'] = '/tmp/someone-else.vbox'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.변경없음()

    def test_사용자추가디스크보존(self):
        기계 = self.만들기()
        기계['VMState'] = 'poweroff'
        기계['JKOROS IDE-0-1'] = '/external/user.vdi'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.변경없음()

    def test_전환중거부(self):
        self.만들기()['VMState'] = 'saving'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.변경없음()

    def test_등록해제거부(self):
        self.만들기()
        self.상자.가상기계들.clear()
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.변경없음()

    def test_빌드실패시VM유지(self):
        기계 = self.만들기()
        기계['VMState'] = 'poweroff'
        이전 = dict(기계)
        self.상자.실패 = 'make'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.assertEqual(기계, 이전)

    def test_중단된소유표식설정복구(self):
        self.상자.실패 = 'setextradata'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.상자.명령들.clear()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.assertFalse(any(Comant[1] == 'createvm' for Comant in self.상자.명령들))

    def test_보존ISO변조거부(self):
        기계 = self.만들기()
        기계['VMState'] = 'poweroff'
        Path(기계['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(모듈.실행오류): self.실행.실행()

    def test_상태미생성(self):
        self.assertEqual(self.실행.상태보기()['state'], 'not-created')
        self.assertFalse(self.상자.명령들)

    def test_경로탈출거부(self):
        for Percors in ('../outside', '/tmp/outside'):
            with self.assertRaises(모듈.실행오류): self.실행.Percors(Percors)
        (self.뿌리 / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(모듈.실행오류): self.실행.Percors('media/kernel.iso')

    def test_VirtualBox52복합속성(self):
        ôfrin = 모듈.Atribût('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(ôfrin['VMState'], 'running')
        self.assertEqual(ôfrin['IDE-0-0'], '/a b.iso')


if __name__ == '__main__': unittest.main()
