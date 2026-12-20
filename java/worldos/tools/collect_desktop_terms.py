"""Freeze native-language desktop names from GTK catalogs and exact Wikidata items."""
import argparse
import gettext
import hashlib
import io
import json
from pathlib import Path
import re
import subprocess
import tarfile
import unicodedata

ROOT = Path(__file__).resolve().parents[1]
GTK = 'https://download.gnome.org/sources/gtk+/3.24/gtk+-3.24.43.tar.xz'
SHA256 = '7e04f0648515034b806b74ae5d774d87cffb1a2a96c468cb5be476d51bf2f3c7'
CATALOGS = {
    'po': {'open':'_Open', 'save':'_Save', 'choose':'Select a File',
           'chooser':'File Chooser Widget', 'path':'Path', 'size':'Size',
           'file':'File', 'action':'Action', 'name':'Name'},
    'po-properties': {'window':'Window', 'text':'Text', 'label':'Label'}
}
ITEMS = dict(file='Q82753', source='Q128751', directory='Q201456', path='Q817765',
             window='Q835016', button='Q1335171', toolbar='Q371434', panel='Q7130810',
             thread='Q213092', process='Q205663', port='Q858321', workspace='Q13741',
             terminal='Q1071233', chooser='Q2923097', command='Q1079196',
             address='Q4418000', result='Q2553232', event='Q3291944')
GTK_LOCALES = {'sr@latin':'sr_Latn', 'zh_TW':'zh_Hant', 'zh_CN':'zh_Hans',
               'uz@cyrillic':'uz_Cyrl', 'be@latin':'be_Latn', 'pa_PK':'pa_Arab'}


def freeze(archive, entities):
    if hashlib.sha256(archive.read_bytes()).hexdigest() != SHA256:
        raise ValueError('GTK archive checksum mismatch')
    languages = set(json.loads((ROOT/'naming/terms.json').read_text())) - {'en', 'und'}
    rows = {}
    def add(lang, role, label, origin, english):
        label = unicodedata.normalize('NFC', label.strip())
        if (not label or len(label.encode()) > 150 or label.casefold() == english.casefold() or
                any(c in label for c in ':;<>/\\%$\n{}[]()') or
                any(unicodedata.category(c) == 'Cc' for c in label)):
            return
        rows.setdefault(lang, {}).setdefault(role, [label, origin])

    with tarfile.open(str(archive), 'r|xz') as bundle:
        for member in bundle:
            parts = Path(member.name).parts
            if len(parts) != 3 or parts[1] not in CATALOGS or not parts[2].endswith('.po'):
                continue
            code = Path(parts[2]).stem
            lang = GTK_LOCALES.get(code, code)
            if lang not in languages:
                continue
            mo = subprocess.run(['msgfmt', '-o', '-', '-'], input=bundle.extractfile(member).read(),
                                stdout=subprocess.PIPE, check=True).stdout
            cat = gettext.GNUTranslations(io.BytesIO(mo))
            for role, key in CATALOGS[parts[1]].items():
                value = cat.gettext(key)
                if value == key:
                    continue
                value = re.sub(r'\s*\(_[a-zA-Z]\)', '', value).replace('_','').strip()
                add(lang, role, value, '/'.join(parts[1:])+'#'+key, key.replace('_',''))

    data = json.loads(entities.read_text())['entities']
    revisions = {}
    for role, qid in ITEMS.items():
        item = data[qid]
        revisions[qid] = item['lastrevid']
        labels = item['labels']
        for lang in sorted(languages):
            label = labels.get(lang.lower().replace('_','-'))
            if label:
                add(lang, role, label['value'], qid, labels['en']['value'])
    snapshot = {'gtk':GTK, 'sha256':SHA256, 'wikidata_revisions':revisions, 'languages':rows}
    (ROOT/'naming/desktop-terms.json').write_text(json.dumps(snapshot,ensure_ascii=False,indent=2,sort_keys=True)+'\n')


if __name__ == '__main__':
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument('gtk_tarball',type=Path)
    parser.add_argument('wbgetentities_json',type=Path)
    args = parser.parse_args()
    freeze(args.gtk_tarball, args.wbgetentities_json)
