"""Compare each localized newc implementation byte for byte with the stock writer."""
import importlib.util
import json
from pathlib import Path
import subprocess
import sys
import tempfile
import unittest

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0,str(ROOT/'tools'))
from archive_naming import profiles
import archive


class ArchiveNamesTest(unittest.TestCase):
    def test_local_archive_in_each_launcher(self):
        editions=json.loads((ROOT/'editions.json').read_bytes())
        tested=set()
        with tempfile.TemporaryDirectory() as tmp:
            folder=Path(tmp)/'tree'
            folder.mkdir()
            (folder/'folder').mkdir()
            (folder/'한글').write_bytes(b'\x00data\xff')
            (folder/'link').symlink_to('한글')
            expected=list(archive.directory_entries(folder))+[('device',0o20600,b'',1,3)]
            output=Path(tmp)/'reference.cpio'
            archive.cpio(expected,output)
            for edition in editions:
                lang=edition['language']
                if lang not in profiles(): continue
                names=profiles()[lang]
                root=ROOT/edition['path']
                self.assertIn('from '+names['module']+' import '+names['cpio'],(root/'edition.py').read_text())
                if lang in tested: continue
                with self.subTest(language=lang):
                    spec=importlib.util.spec_from_file_location('local_archive',str(root/(names['module']+'.py')))
                    module=importlib.util.module_from_spec(spec)
                    spec.loader.exec_module(module)
                    rows=list(getattr(module,names['directory_entries'])(folder))
                    self.assertEqual(rows,expected[:-1])
                    actual=Path(tmp)/'localized.cpio'
                    getattr(module,names['cpio'])(rows+[expected[-1]],actual)
                    self.assertEqual(actual.read_bytes(),output.read_bytes())
                    subprocess.run([sys.executable,'-B',str(root/'edition.py'),'--help'],stdout=subprocess.DEVNULL,check=True)
                tested.add(lang)
        self.assertEqual(tested,profiles().keys() & {e['language'] for e in editions})


if __name__=='__main__': unittest.main()
