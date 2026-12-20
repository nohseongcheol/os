import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

Definicion = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / '가상상자.py'))
모듈 = importlib.util.module_from_spec(Definicion)
Definicion.loader.exec_module(모듈)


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
            CAMIN = self.뿌리 / 'os/build/kernel.iso'
            CAMIN.parent.mkdir(parents=True, exist_ok=True)
            CAMIN.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        Accion = 인수[1]
        if Accion == 'list':
            return '\n'.join('"{}" {{{}}}'.format(Valor['name'], 번호) for 번호, Valor in self.가상기계들.items())
        if Accion == 'createvm':
            번호, Nom = 인수[인수.index('--uuid') + 1], 인수[인수.index('--name') + 1]
            self.가상기계들[번호] = {'UUID': 번호, 'name': Nom, 'VMState': 'poweroff',
                'CfgFile': str(self.뿌리 / '.vbox/machines' / Nom / (Nom + '.vbox')), 'owner': None}
            return ''
        maquina = self.가상기계들[인수[2]]
        if Accion == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(Nom), json.dumps(Valor)) for Nom, Valor in maquina.items() if Nom != 'owner')
        if Accion == 'getextradata': return 'Value: ' + maquina['owner'] if maquina['owner'] else 'No value set!'
        if Accion == 'setextradata': maquina['owner'] = 인수[4]
        elif Accion == 'storagectl': maquina['storagecontrollername0'] = 'JKOROS IDE'
        elif Accion == 'storageattach': maquina['JKOROS IDE-0-0'] = 인수[인수.index('--medium') + 1]
        elif Accion == 'startvm': maquina['VMState'] = 'running'
        elif Accion == 'controlvm':
            assert 인수[3] == 'resume'
            maquina['VMState'] = 'running'
        elif Accion != 'modifyvm': raise AssertionError(인수)
        return ''


class 실행시험(unittest.TestCase):
    def setUp(self):
        self.임시 = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.임시.cleanup)
        self.뿌리 = Path(self.임시.name)
        (self.뿌리 / '.vbox').mkdir()
        self.상자 = 가짜상자(self.뿌리)
        self.실행 = 모듈.실행기(self.뿌리, 'jkoros operating system', Comanda=self.상자)

    def 만들기(self):
        resultat = self.실행.실행()
        self.상자.명령들.clear()
        return self.상자.가상기계들[resultat['uuid']]

    def 변경없음(self):
        self.assertTrue(all(Comanda[0] == 'VBoxManage' and Comanda[1] in ('list', 'showvminfo', 'getextradata') for Comanda in self.상자.명령들))

    def test_첫생성과광학부팅(self):
        resultat = self.실행.실행()
        self.assertEqual(resultat['state'], 'running')
        self.assertTrue(Path(resultat['iso']).is_file())
        self.assertTrue(any('--nic1' in Comanda and 'none' in Comanda for Comanda in self.상자.명령들))
        self.assertFalse(any('hdd' in Comanda or 'discardstate' in Comanda or 'createmedium' in Comanda for Comanda in self.상자.명령들))

    def test_실행중유지(self):
        self.만들기()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.변경없음()

    def test_저장상태재개와로그보존(self):
        maquina = self.만들기()
        maquina['VMState'] = 'saved'
        로그 = self.실행.CAMIN(self.실행.Lectura()['serial_log'])
        로그.write_text('saved log')
        self.실행.실행()
        self.assertFalse(any(Comanda[0] == 'make' or Comanda[1] == 'modifyvm' for Comanda in self.상자.명령들))
        self.assertEqual([CAMIN.read_text() for CAMIN in 로그.parent.glob('before-resume-*.log')], ['saved log'])

    def test_일시정지재개(self):
        self.만들기()['VMState'] = 'paused'
        self.실행.실행()
        self.assertTrue(any(Comanda[1] == 'controlvm' and Comanda[3] == 'resume' for Comanda in self.상자.명령들))
        self.assertFalse(any(Comanda[0] == 'make' for Comanda in self.상자.명령들))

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
        maquina = self.만들기()
        maquina['VMState'] = 'poweroff'
        maquina['JKOROS IDE-0-1'] = '/external/user.vdi'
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
        maquina = self.만들기()
        maquina['VMState'] = 'poweroff'
        이전 = dict(maquina)
        self.상자.실패 = 'make'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.assertEqual(maquina, 이전)

    def test_중단된소유표식설정복구(self):
        self.상자.실패 = 'setextradata'
        with self.assertRaises(모듈.실행오류): self.실행.실행()
        self.상자.명령들.clear()
        self.assertEqual(self.실행.실행()['state'], 'running')
        self.assertFalse(any(Comanda[1] == 'createvm' for Comanda in self.상자.명령들))

    def test_보존ISO변조거부(self):
        maquina = self.만들기()
        maquina['VMState'] = 'poweroff'
        Path(maquina['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(모듈.실행오류): self.실행.실행()

    def test_상태미생성(self):
        self.assertEqual(self.실행.상태보기()['state'], 'not-created')
        self.assertFalse(self.상자.명령들)

    def test_경로탈출거부(self):
        for CAMIN in ('../outside', '/tmp/outside'):
            with self.assertRaises(모듈.실행오류): self.실행.CAMIN(CAMIN)
        (self.뿌리 / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(모듈.실행오류): self.실행.CAMIN('media/kernel.iso')

    def test_VirtualBox52복합속성(self):
        resultat = 모듈.Atribut('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(resultat['VMState'], 'running')
        self.assertEqual(resultat['IDE-0-0'], '/a b.iso')


if __name__ == '__main__': unittest.main()
