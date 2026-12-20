import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

definišuvdna = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / '가상상자.py'))
모듈 = importlib.util.module_from_spec(definišuvdna)
definišuvdna.loader.exec_module(모듈)


class 가짜상자:
    def __init__(self, 뿌리):
        self.뿌리 = 뿌리
        self.명령들 = []
        self.가상기계들 = {}
        self.실패 = None

    def __call__(self, Argumeanttat):
        Argumeanttat = list(map(str, Argumeanttat))
        self.명령들.append(Argumeanttat)
        if self.실패 == Argumeanttat[1] or (Argumeanttat[0] == 'make' and self.실패 == 'make'):
            self.실패 = None
            raise 모듈.실행오류('시험용 실패')
        if Argumeanttat[0] == 'make':
            경로 = self.뿌리 / 'os/build/kernel.iso'
            경로.parent.mkdir(parents=True, exist_ok=True)
            경로.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        Doaibma = Argumeanttat[1]
        if Doaibma == 'list':
            return '\n'.join('"{}" {{{}}}'.format(Árvu['name'], 번호) for 번호, Árvu in self.가상기계들.items())
        if Doaibma == 'createvm':
            번호, Namma = Argumeanttat[Argumeanttat.index('--uuid') + 1], Argumeanttat[Argumeanttat.index('--name') + 1]
            self.가상기계들[번호] = {'UUID': 번호, 'name': Namma, 'VMState': 'poweroff',
                'CfgFile': str(self.뿌리 / '.vbox/machines' / Namma / (Namma + '.vbox')), 'owner': None}
            return ''
        mašiidna = self.가상기계들[Argumeanttat[2]]
        if Doaibma == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(Namma), json.dumps(Árvu)) for Namma, Árvu in mašiidna.items() if Namma != 'owner')
        if Doaibma == 'getextradata': return 'Value: ' + mašiidna['owner'] if mašiidna['owner'] else 'No value set!'
        if Doaibma == 'setextradata': mašiidna['owner'] = Argumeanttat[4]
        elif Doaibma == 'storagectl': mašiidna['storagecontrollername0'] = 'JKOROS IDE'
        elif Doaibma == 'storageattach': mašiidna['JKOROS IDE-0-0'] = Argumeanttat[Argumeanttat.index('--medium') + 1]
        elif Doaibma == 'startvm': mašiidna['VMState'] = 'running'
        elif Doaibma == 'controlvm':
            assert Argumeanttat[3] == 'resume'
            mašiidna['VMState'] = 'running'
        elif Doaibma != 'modifyvm': raise AssertionError(Argumeanttat)
        return ''


class 실행시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.임시.cleanup)
        self.뿌리 = Path(self.임시.name)
        (self.뿌리 / '.vbox').mkdir()
        self.상자 = 가짜상자(self.뿌리)
        self.실행 = 모듈.실행기(self.뿌리, 'jkoros operating system', Gohččun=self.상자)

    def 만들기(self):
        boađus = self.실행.실행()
        self.상자.명령들.clear()
        return self.상자.가상기계들[boađus['uuid']]

    def 변경없음(self):
        self.assertTrue(all(Gohččun[0] == 'VBoxManage' and Gohččun[1] in ('list', 'showvminfo', 'getextradata') for Gohččun in self.상자.명령들))

    def test_첫생성과광학부팅(self):
        boađus = self.실행.실행()
        self.assertEqual(boađus['state'], 'running')
        self.assertTrue(Path(boađus['iso']).is_file())
        self.assertTrue(any('--nic1' in Gohččun and 'none' in Gohččun for Gohččun in self.상자.명령들))
        self.assertFalse(any('hdd' in Gohččun or 'discardstate' in Gohččun or 'createmedium' in Gohččun for Gohččun in self.상자.명령들))

    def test_실행중유지(self):
        self.만들기()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.변경없음()

    def test_저장상태재개와로그보존(self):
        mašiidna = self.만들기()
        mašiidna['VMState'] = 'saved'
        로그 = self.실행.경로(self.실행.Loga()['serial_log'])
        로그.write_text('saved log')
        self.실행.실행()
        self.assertFalse(any(Gohččun[0] == 'make' or Gohččun[1] == 'modifyvm' for Gohččun in self.상자.명령들))
        self.assertEqual([경로.read_text() for 경로 in 로그.parent.glob('before-resume-*.log')], ['saved log'])

    def test_일시정지재개(self):
        self.만들기()['VMState'] = 'paused'
        self.실행.실행()
        self.assertTrue(any(Gohččun[1] == 'controlvm' and Gohččun[3] == 'resume' for Gohččun in self.상자.명령들))
        self.assertFalse(any(Gohččun[0] == 'make' for Gohččun in self.상자.명령들))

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
        mašiidna = self.만들기()
        mašiidna['VMState'] = 'poweroff'
        mašiidna['JKOROS IDE-0-1'] = '/external/user.vdi'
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
        mašiidna = self.만들기()
        mašiidna['VMState'] = 'poweroff'
        이전 = dict(mašiidna)
        self.상자.실패 = 'make'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.assertEqual(mašiidna, 이전)

    def test_중단된소유표식설정복구(self):
        self.상자.실패 = 'setextradata'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.상자.명령들.clear()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.assertFalse(any(Gohččun[1] == 'createvm' for Gohččun in self.상자.명령들))

    def test_보존ISO변조거부(self):
        mašiidna = self.만들기()
        mašiidna['VMState'] = 'poweroff'
        Path(mašiidna['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(모듈.실행오류): self.실행.실행()

    def test_상태미생성(self):
        self.assertEqual(self.실행.상태보기()['state'], 'not-created')
        self.assertFalse(self.상자.명령들)

    def test_경로탈출거부(self):
        for 경로 in ('../outside', '/tmp/outside'):
            with self.assertRaises(모듈.실행오류): self.실행.경로(경로)
        (self.뿌리 / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(모듈.실행오류): self.실행.경로('media/kernel.iso')

    def test_VirtualBox52복합속성(self):
        boađus = 모듈.속성('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(boađus['VMState'], 'running')
        self.assertEqual(boađus['IDE-0-0'], '/a b.iso')


if __name__ == '__main__': unittest.main()
