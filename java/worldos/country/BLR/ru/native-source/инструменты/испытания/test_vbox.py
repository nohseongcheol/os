import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

Определение_ЗНАЧЕН = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / 'ДиспетчерVirtualBox.py'))
модуль_ЗНАЧЕН = importlib.util.module_from_spec(Определение_ЗНАЧЕН)
Определение_ЗНАЧЕН.loader.exec_module(модуль_ЗНАЧЕН)


class ИмитаторVirtualBox:
    def __init__(self, корень_ЗНАЧЕН):
        self.корень_ЗНАЧЕН = корень_ЗНАЧЕН
        self.списокКоманд = []
        self.Виртуальные_машины = {}
        self.сбой_ЗНАЧЕН = None

    def __call__(self, аргументы):
        аргументы = list(map(str, аргументы))
        self.списокКоманд.append(аргументы)
        if self.сбой_ЗНАЧЕН == аргументы[1] or (аргументы[0] == 'make' and self.сбой_ЗНАЧЕН == 'make'):
            self.сбой_ЗНАЧЕН = None
            raise модуль_ЗНАЧЕН.выполнение_ошибка('시험용 сбой_ЗНАЧЕН')
        if аргументы[0] == 'make':
            путь = self.корень_ЗНАЧЕН / 'os/build/kernel.iso'
            путь.parent.mkdir(parents=True, exist_ok=True)
            путь.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        Действие = аргументы[1]
        if Действие == 'list':
            return '\n'.join('"{}" {{{}}}'.format(ЗНАЧЕН['name'], ИНДЕКС) for ИНДЕКС, ЗНАЧЕН in self.Виртуальные_машины.items())
        if Действие == 'createvm':
            ИНДЕКС, Название = аргументы[аргументы.index('--uuid') + 1], аргументы[аргументы.index('--name') + 1]
            self.Виртуальные_машины[ИНДЕКС] = {'UUID': ИНДЕКС, 'name': Название, 'VMState': 'poweroff',
                'CfgFile': str(self.корень_ЗНАЧЕН / '.vbox/machines' / Название / (Название + '.vbox')), 'owner': None}
            return ''
        компьютер_5eb260fa = self.Виртуальные_машины[аргументы[2]]
        if Действие == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(Название), json.dumps(ЗНАЧЕН)) for Название, ЗНАЧЕН in компьютер_5eb260fa.items() if Название != 'owner')
        if Действие == 'getextradata': return 'Value: ' + компьютер_5eb260fa['owner'] if компьютер_5eb260fa['owner'] else 'No value set!'
        if Действие == 'setextradata': компьютер_5eb260fa['owner'] = аргументы[4]
        elif Действие == 'storagectl': компьютер_5eb260fa['storagecontrollername0'] = 'JKOROS IDE'
        elif Действие == 'storageattach': компьютер_5eb260fa['JKOROS IDE-0-0'] = аргументы[аргументы.index('--medium') + 1]
        elif Действие == 'startvm': компьютер_5eb260fa['VMState'] = 'running'
        elif Действие == 'controlvm':
            assert аргументы[3] == 'resume'
            компьютер_5eb260fa['VMState'] = 'running'
        elif Действие != 'modifyvm': raise AssertionError(аргументы)
        return ''


class тестовый_запуск(unittest.TestCase):
    def setUp(self):
        self.временноеЗначение = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.временноеЗначение.cleanup)
        self.корень_ЗНАЧЕН = Path(self.временноеЗначение.name)
        (self.корень_ЗНАЧЕН / '.vbox').mkdir()
        self.значениеЯчейки = ИмитаторVirtualBox(self.корень_ЗНАЧЕН)
        self.ВыполнитьСистемнуюКоманду = модуль_ЗНАЧЕН.программа_Launcher(self.корень_ЗНАЧЕН, 'jkoros operating system', команда=self.значениеЯчейки)

    def Create_ввод(self):
        результат = self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.значениеЯчейки.списокКоманд.clear()
        return self.значениеЯчейки.Виртуальные_машины[результат['uuid']]

    def неИзменено(self):
        self.assertTrue(all(команда[0] == 'VBoxManage' and команда[1] in ('list', 'showvminfo', 'getextradata') for команда in self.значениеЯчейки.списокКоманд))

    def test_первичное_создание_и_загрузка_с_диска(self):
        результат = self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.assertEqual(результат['state'], 'running')
        self.assertTrue(Path(результат['iso']).is_file())
        self.assertTrue(any('--nic1' in команда and 'none' in команда for команда in self.значениеЯчейки.списокКоманд))
        self.assertFalse(any('hdd' in команда or 'discardstate' in команда or 'createmedium' in команда for команда in self.значениеЯчейки.списокКоманд))

    def test_сохранение_работающей_ВМ(self):
        self.Create_ввод()
        self.assertEqual(self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()['state'], 'running')
        self.неИзменено()

    def test_возобновление_состояния_и_сохранение_журнала(self):
        компьютер_5eb260fa = self.Create_ввод()
        компьютер_5eb260fa['VMState'] = 'saved'
        LOG_ЗНАЧЕН = self.ВыполнитьСистемнуюКоманду.путь(self.ВыполнитьСистемнуюКоманду.Чтение()['serial_log'])
        LOG_ЗНАЧЕН.write_text('saved log')
        self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.assertFalse(any(команда[0] == 'make' or команда[1] == 'modifyvm' for команда in self.значениеЯчейки.списокКоманд))
        self.assertEqual([путь.read_text() for путь in LOG_ЗНАЧЕН.parent.glob('before-resume-*.log')], ['saved log'])

    def тест_пауза_И_резюме(self):
        self.Create_ввод()['VMState'] = 'paused'
        self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.assertTrue(any(команда[1] == 'controlvm' and команда[3] == 'resume' for команда in self.значениеЯчейки.списокКоманд))
        self.assertFalse(any(команда[0] == 'make' for команда in self.значениеЯчейки.списокКоманд))

    def тест_другое_VM_имя_конфликт(self):
        self.значениеЯчейки.Виртуальные_машины[str(uuid.uuid4())] = {'name': 'jkoros operating system'}
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.неИзменено()

    def test_отклонение_чужой_метки_владельца(self):
        self.Create_ввод()['owner'] = 'someone-else'
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.неИзменено()

    def test_отклонение_чужого_пути_настроек(self):
        self.Create_ввод()['CfgFile'] = '/tmp/someone-else.vbox'
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.неИзменено()

    def test_сохранение_дополнительного_диска(self):
        компьютер_5eb260fa = self.Create_ввод()
        компьютер_5eb260fa['VMState'] = 'poweroff'
        компьютер_5eb260fa['JKOROS IDE-0-1'] = '/external/user.vdi'
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.неИзменено()

    def test_отказ_во_время_перехода(self):
        self.Create_ввод()['VMState'] = 'saving'
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.неИзменено()

    def test_отказ_в_снятии_с_учёта(self):
        self.Create_ввод()
        self.значениеЯчейки.Виртуальные_машины.clear()
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.неИзменено()

    def test_сохранение_ВМ_при_ошибке_сборки(self):
        компьютер_5eb260fa = self.Create_ввод()
        компьютер_5eb260fa['VMState'] = 'poweroff'
        Назад_товар = dict(компьютер_5eb260fa)
        self.значениеЯчейки.сбой_ЗНАЧЕН = 'make'
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.assertEqual(компьютер_5eb260fa, Назад_товар)

    def test_восстановление_прерванной_записи_владельца(self):
        self.значениеЯчейки.сбой_ЗНАЧЕН = 'setextradata'
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()
        self.значениеЯчейки.списокКоманд.clear()
        self.assertEqual(self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()['state'], 'running')
        self.assertFalse(any(команда[1] == 'createvm' for команда in self.значениеЯчейки.списокКоманд))

    def test_обнаружение_подмены_сохранённого_ISO(self):
        компьютер_5eb260fa = self.Create_ввод()
        компьютер_5eb260fa['VMState'] = 'poweroff'
        Path(компьютер_5eb260fa['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.ВыполнитьСистемнуюКоманду()

    def test_состояние_ещё_не_создано(self):
        self.assertEqual(self.ВыполнитьСистемнуюКоманду.выпуск_Состояние()['state'], 'not-created')
        self.assertFalse(self.значениеЯчейки.списокКоманд)

    def test_отклонение_выхода_за_пределы_каталога(self):
        for путь in ('../outside', '/tmp/outside'):
            with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.путь(путь)
        (self.корень_ЗНАЧЕН / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(модуль_ЗНАЧЕН.выполнение_ошибка): self.ВыполнитьСистемнуюКоманду.путь('media/kernel.iso')

    def test_составные_свойства_VirtualBox52(self):
        результат = модуль_ЗНАЧЕН.значение_атрибута('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(результат['VMState'], 'running')
        self.assertEqual(результат['IDE-0-0'], '/a b.iso')



тестовый_запуск.test_тест_другое_VM_имя_конфликт = тестовый_запуск.тест_другое_VM_имя_конфликт
тестовый_запуск.test_тест_пауза_И_резюме = тестовый_запуск.тест_пауза_И_резюме

if __name__ == '__main__': unittest.main()
