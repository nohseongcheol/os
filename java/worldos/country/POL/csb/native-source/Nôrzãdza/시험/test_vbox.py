import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

정의 = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / '가상상자.py'))
모듈 = importlib.util.module_from_spec(정의)
정의.loader.exec_module(모듈)


class 가짜상자:
    def __init__(self, 뿌리):
        self.뿌리 = 뿌리
        self.명령들 = []
        self.가상기계들 = {}
        self.실패 = None

    def __call__(self, 인수):
        인수 = list(map(str, 인수))
        self.명령들.append(인수)
        if self.실패 == 인수[1] or (인수[0] == 'make' and self.실패 == 'make'):
            self.실패 = None
            raise 모듈.실행오류('시험용 실패')
        if 인수[0] == 'make':
            경로 = self.뿌리 / 'os/build/kernel.iso'
            경로.parent.mkdir(parents=True, exist_ok=True)
            경로.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        Dzejanié = 인수[1]
        if Dzejanié == 'list':
            return '\n'.join('"{}" {{{}}}'.format(Wôrtnota['name'], 번호) for 번호, Wôrtnota in self.가상기계들.items())
        if Dzejanié == 'createvm':
            번호, miono = 인수[인수.index('--uuid') + 1], 인수[인수.index('--name') + 1]
            self.가상기계들[번호] = {'UUID': 번호, 'name': miono, 'VMState': 'poweroff',
                'CfgFile': str(self.뿌리 / '.vbox/machines' / miono / (miono + '.vbox')), 'owner': None}
            return ''
        maszina = self.가상기계들[인수[2]]
        if Dzejanié == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(miono), json.dumps(Wôrtnota)) for miono, Wôrtnota in maszina.items() if miono != 'owner')
        if Dzejanié == 'getextradata': return 'Value: ' + maszina['owner'] if maszina['owner'] else 'No value set!'
        if Dzejanié == 'setextradata': maszina['owner'] = 인수[4]
        elif Dzejanié == 'storagectl': maszina['storagecontrollername0'] = 'JKOROS IDE'
        elif Dzejanié == 'storageattach': maszina['JKOROS IDE-0-0'] = 인수[인수.index('--medium') + 1]
        elif Dzejanié == 'startvm': maszina['VMState'] = 'running'
        elif Dzejanié == 'controlvm':
            assert 인수[3] == 'resume'
            maszina['VMState'] = 'running'
        elif Dzejanié != 'modifyvm': raise AssertionError(인수)
        return ''


class 실행시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.임시.cleanup)
        self.뿌리 = Path(self.임시.name)
        (self.뿌리 / '.vbox').mkdir()
        self.상자 = 가짜상자(self.뿌리)
        self.실행 = 모듈.실행기(self.뿌리, 'jkoros operating system', Pòlét=self.상자)

    def 만들기(self):
        결과 = self.실행.실행()
        self.상자.명령들.clear()
        return self.상자.가상기계들[결과['uuid']]

    def 변경없음(self):
        self.assertTrue(all(Pòlét[0] == 'VBoxManage' and Pòlét[1] in ('list', 'showvminfo', 'getextradata') for Pòlét in self.상자.명령들))

    def test_첫생성과광학부팅(self):
        결과 = self.실행.실행()
        self.assertEqual(결과['state'], 'running')
        self.assertTrue(Path(결과['iso']).is_file())
        self.assertTrue(any('--nic1' in Pòlét and 'none' in Pòlét for Pòlét in self.상자.명령들))
        self.assertFalse(any('hdd' in Pòlét or 'discardstate' in Pòlét or 'createmedium' in Pòlét for Pòlét in self.상자.명령들))

    def test_실행중유지(self):
        self.만들기()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.변경없음()

    def test_저장상태재개와로그보존(self):
        maszina = self.만들기()
        maszina['VMState'] = 'saved'
        로그 = self.실행.경로(self.실행.Przeczëtóné()['serial_log'])
        로그.write_text('saved log')
        self.실행.실행()
        self.assertFalse(any(Pòlét[0] == 'make' or Pòlét[1] == 'modifyvm' for Pòlét in self.상자.명령들))
        self.assertEqual([경로.read_text() for 경로 in 로그.parent.glob('before-resume-*.log')], ['saved log'])

    def test_일시정지재개(self):
        self.만들기()['VMState'] = 'paused'
        self.실행.실행()
        self.assertTrue(any(Pòlét[1] == 'controlvm' and Pòlét[3] == 'resume' for Pòlét in self.상자.명령들))
        self.assertFalse(any(Pòlét[0] == 'make' for Pòlét in self.상자.명령들))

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
        maszina = self.만들기()
        maszina['VMState'] = 'poweroff'
        maszina['JKOROS IDE-0-1'] = '/external/user.vdi'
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
        maszina = self.만들기()
        maszina['VMState'] = 'poweroff'
        이전 = dict(maszina)
        self.상자.실패 = 'make'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.assertEqual(maszina, 이전)

    def test_중단된소유표식설정복구(self):
        self.상자.실패 = 'setextradata'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.상자.명령들.clear()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.assertFalse(any(Pòlét[1] == 'createvm' for Pòlét in self.상자.명령들))

    def test_보존ISO변조거부(self):
        maszina = self.만들기()
        maszina['VMState'] = 'poweroff'
        Path(maszina['JKOROS IDE-0-0']).write_bytes(b'changed')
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
        결과 = 모듈.속성('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(결과['VMState'], 'running')
        self.assertEqual(결과['IDE-0-0'], '/a b.iso')


if __name__ == '__main__': unittest.main()
