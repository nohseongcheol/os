import importlib.util
import json
from pathlib import Path
import tempfile
import unittest
import uuid

تعريف_قيمة = importlib.util.spec_from_file_location('jkoros_vbox', str(Path(__file__).resolve().parents[1] / 'مدير_VirtualBox.py'))
وحدة_نمطية_قيمة = importlib.util.module_from_spec(تعريف_قيمة)
تعريف_قيمة.loader.exec_module(وحدة_نمطية_قيمة)


class بديل_VirtualBox_للاختبار:
    def __init__(self, جذر_قيمة):
        self.جذر_قيمة = جذر_قيمة
        self.قائمة_الأوامر = []
        self.الآلات_الافتراضية = {}
        self.فشل_قيمة = None

    def __call__(self, وسائط):
        وسائط = list(map(str, وسائط))
        self.قائمة_الأوامر.append(وسائط)
        if self.فشل_قيمة == وسائط[1] or (وسائط[0] == 'make' and self.فشل_قيمة == 'make'):
            self.فشل_قيمة = None
            raise وحدة_نمطية_قيمة.خطأ_التنفيذ('시험용 فشل_قيمة')
        if وسائط[0] == 'make':
            مسار = self.جذر_قيمة / 'os/build/kernel.iso'
            مسار.parent.mkdir(parents=True, exist_ok=True)
            مسار.write_bytes(b'fake-iso-for-launcher-test')
            return 'build complete\n'
        إجراء = وسائط[1]
        if إجراء == 'list':
            return '\n'.join('"{}" {{{}}}'.format(قيمة['name'], فهرس) for فهرس, قيمة in self.الآلات_الافتراضية.items())
        if إجراء == 'createvm':
            فهرس, اسم = وسائط[وسائط.index('--uuid') + 1], وسائط[وسائط.index('--name') + 1]
            self.الآلات_الافتراضية[فهرس] = {'UUID': فهرس, 'name': اسم, 'VMState': 'poweroff',
                'CfgFile': str(self.جذر_قيمة / '.vbox/machines' / اسم / (اسم + '.vbox')), 'owner': None}
            return ''
        جهاز = self.الآلات_الافتراضية[وسائط[2]]
        if إجراء == 'showvminfo':
            return '\n'.join('{}={}'.format(json.dumps(اسم), json.dumps(قيمة)) for اسم, قيمة in جهاز.items() if اسم != 'owner')
        if إجراء == 'getextradata': return 'Value: ' + جهاز['owner'] if جهاز['owner'] else 'No value set!'
        if إجراء == 'setextradata': جهاز['owner'] = وسائط[4]
        elif إجراء == 'storagectl': جهاز['storagecontrollername0'] = 'JKOROS IDE'
        elif إجراء == 'storageattach': جهاز['JKOROS IDE-0-0'] = وسائط[وسائط.index('--medium') + 1]
        elif إجراء == 'startvm': جهاز['VMState'] = 'running'
        elif إجراء == 'controlvm':
            assert وسائط[3] == 'resume'
            جهاز['VMState'] = 'running'
        elif إجراء != 'modifyvm': raise AssertionError(وسائط)
        return ''


class مجموعة_الاختبارات(unittest.TestCase):
    def setUp(self):
        self.قيمة_مؤقتة = tempfile.TemporaryDirectory(prefix='jkoros-vbox-test-')
        self.addCleanup(self.قيمة_مؤقتة.cleanup)
        self.جذر_قيمة = Path(self.قيمة_مؤقتة.name)
        (self.جذر_قيمة / '.vbox').mkdir()
        self.قيمة_الصندوق = بديل_VirtualBox_للاختبار(self.جذر_قيمة)
        self.ينفذ_أمر = وحدة_نمطية_قيمة.تطبيق_مشغّل(self.جذر_قيمة, 'jkoros operating system', أمر=self.قيمة_الصندوق)

    def فتح_إدخال(self):
        نتيجة = self.ينفذ_أمر.ينفذ_أمر()
        self.قيمة_الصندوق.قائمة_الأوامر.clear()
        return self.قيمة_الصندوق.الآلات_الافتراضية[نتيجة['uuid']]

    def باق_على_حاله(self):
        self.assertTrue(all(أمر[0] == 'VBoxManage' and أمر[1] in ('list', 'showvminfo', 'getextradata') for أمر in self.قيمة_الصندوق.قائمة_الأوامر))

    def test_الإنشاء_الأول_والإقلاع_من_القرص_الضوئي(self):
        نتيجة = self.ينفذ_أمر.ينفذ_أمر()
        self.assertEqual(نتيجة['state'], 'running')
        self.assertTrue(Path(نتيجة['iso']).is_file())
        self.assertTrue(any('--nic1' in أمر and 'none' in أمر for أمر in self.قيمة_الصندوق.قائمة_الأوامر))
        self.assertFalse(any('hdd' in أمر or 'discardstate' in أمر or 'createmedium' in أمر for أمر in self.قيمة_الصندوق.قائمة_الأوامر))

    def test_إبقاء_الآلة_العاملة(self):
        self.فتح_إدخال()
        self.assertEqual(self.ينفذ_أمر.ينفذ_أمر()['state'], 'running')
        self.باق_على_حاله()

    def test_استئناف_الحالة_المحفوظة_وإبقاء_السجل(self):
        جهاز = self.فتح_إدخال()
        جهاز['VMState'] = 'saved'
        سجل_قيمة = self.ينفذ_أمر.مسار(self.ينفذ_أمر.قراءة()['serial_log'])
        سجل_قيمة.write_text('saved log')
        self.ينفذ_أمر.ينفذ_أمر()
        self.assertFalse(any(أمر[0] == 'make' or أمر[1] == 'modifyvm' for أمر in self.قيمة_الصندوق.قائمة_الأوامر))
        self.assertEqual([مسار.read_text() for مسار in سجل_قيمة.parent.glob('before-resume-*.log')], ['saved log'])

    def يختبر_إيقاف_مؤقت_و_استئناف(self):
        self.فتح_إدخال()['VMState'] = 'paused'
        self.ينفذ_أمر.ينفذ_أمر()
        self.assertTrue(any(أمر[1] == 'controlvm' and أمر[3] == 'resume' for أمر in self.قيمة_الصندوق.قائمة_الأوامر))
        self.assertFalse(any(أمر[0] == 'make' for أمر in self.قيمة_الصندوق.قائمة_الأوامر))

    def test_تعارض_أسماء_الآلات_الافتراضية(self):
        self.قيمة_الصندوق.الآلات_الافتراضية[str(uuid.uuid4())] = {'name': 'jkoros operating system'}
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.باق_على_حاله()

    def test_رفض_علامة_الملكية_الخاطئة(self):
        self.فتح_إدخال()['owner'] = 'someone-else'
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.باق_على_حاله()

    def test_رفض_مسار_إعدادات_آخر(self):
        self.فتح_إدخال()['CfgFile'] = '/tmp/someone-else.vbox'
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.باق_على_حاله()

    def test_إبقاء_قرص_المستخدم_الإضافي(self):
        جهاز = self.فتح_إدخال()
        جهاز['VMState'] = 'poweroff'
        جهاز['JKOROS IDE-0-1'] = '/external/user.vdi'
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.باق_على_حاله()

    def test_رفض_التغيير_أثناء_الانتقال(self):
        self.فتح_إدخال()['VMState'] = 'saving'
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.باق_على_حاله()

    def test_رفض_إلغاء_التسجيل(self):
        self.فتح_إدخال()
        self.قيمة_الصندوق.الآلات_الافتراضية.clear()
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.باق_على_حاله()

    def test_إبقاء_الآلة_عند_فشل_البناء(self):
        جهاز = self.فتح_إدخال()
        جهاز['VMState'] = 'poweroff'
        العنصر_السابق = dict(جهاز)
        self.قيمة_الصندوق.فشل_قيمة = 'make'
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.assertEqual(جهاز, العنصر_السابق)

    def test_استعادة_علامة_الملكية_بعد_الانقطاع(self):
        self.قيمة_الصندوق.فشل_قيمة = 'setextradata'
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()
        self.قيمة_الصندوق.قائمة_الأوامر.clear()
        self.assertEqual(self.ينفذ_أمر.ينفذ_أمر()['state'], 'running')
        self.assertFalse(any(أمر[1] == 'createvm' for أمر in self.قيمة_الصندوق.قائمة_الأوامر))

    def test_رفض_تغيير_صورة_ISO_المحفوظة(self):
        جهاز = self.فتح_إدخال()
        جهاز['VMState'] = 'poweroff'
        Path(جهاز['JKOROS IDE-0-0']).write_bytes(b'changed')
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.ينفذ_أمر()

    def test_حالة_لم_تنشأ_بعد(self):
        self.assertEqual(self.ينفذ_أمر.عرض_حالة()['state'], 'not-created')
        self.assertFalse(self.قيمة_الصندوق.قائمة_الأوامر)

    def test_رفض_المسار_الخارج_عن_المجلد(self):
        for مسار in ('../outside', '/tmp/outside'):
            with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.مسار(مسار)
        (self.جذر_قيمة / '.vbox/media').symlink_to('/tmp')
        with self.assertRaises(وحدة_نمطية_قيمة.خطأ_التنفيذ): self.ينفذ_أمر.مسار('media/kernel.iso')

    def test_خصائص_VirtualBox52_المركبة(self):
        نتيجة = وحدة_نمطية_قيمة.قيمة_السمة('VMState="running"\nVideoMode="720,400,0"@0,0 1\n"IDE-0-0"="/a b.iso"')
        self.assertEqual(نتيجة['VMState'], 'running')
        self.assertEqual(نتيجة['IDE-0-0'], '/a b.iso')



مجموعة_الاختبارات.test_يختبر_إيقاف_مؤقت_و_استئناف = مجموعة_الاختبارات.يختبر_إيقاف_مؤقت_و_استئناف

if __name__ == '__main__': unittest.main()
