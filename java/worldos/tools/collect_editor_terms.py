"""Freeze UI terminology from the official MediaWiki 1.44.0 source distribution."""
import argparse
import hashlib
import json
from pathlib import Path
import tarfile

ROOT = Path(__file__).resolve().parents[1]
RELEASE = 'mediawiki-1.44.0'
SHA256 = '792177808c3e0831accbe205d57b4133399ad141f0d0a825450a21b24027588f'
URL = 'https://releases.wikimedia.org/mediawiki/1.44/mediawiki-1.44.0.tar.gz'
CATALOGS = {
    'languages/i18n': {'file':'nstab-image', 'error':'error', 'size':'listfiles_size',
                       'messages':'allmessages', 'remove':'filedelete-legend', 'save':'savechanges', 'name':'rcfilters-savedqueries-new-name-label'},
    'skins/MinervaNeue/i18n': {'settings':'mobile-frontend-main-menu-settings'},
    'extensions/WikiEditor/i18n': {'toolbar':'wikieditor-toolbar'},
    'extensions/VisualEditor/lib/ve/i18n': {'text':'visualeditor-linkcontext-label-label'},
    'resources/lib/ooui/i18n': {'choose':'ooui-selectfile-button-select'},
}


NATIVE_CATALOGS = {'languages/i18n': {'도구':'toolbox', '파일명':'filename', '취소':'cancel'}}


def freeze(archive, native=False):
    catalogs = NATIVE_CATALOGS if native else CATALOGS
    if hashlib.sha256(archive.read_bytes()).hexdigest() != SHA256:
        raise ValueError('Unexpected release digest')
    terms = json.loads((ROOT/'naming/terms.json').read_text())
    languages = {code.replace('_','-').lower():code for code in terms if code not in ('en','und')}
    rows = {}
    with tarfile.open(str(archive)) as bundle:
        for member in bundle:
            parts = Path(member.name).parts
            folder = '/'.join(parts[1:-1])
            if not parts or parts[0]!=RELEASE or folder not in catalogs or not member.isfile(): continue
            language = languages.get(Path(parts[-1]).stem)
            if not language or not parts[-1].endswith('.json'): continue
            entries = json.load(bundle.extractfile(member))
            for role,key in catalogs[folder].items():
                if key not in entries: continue
                word = entries[key].strip()
                if not word or len(word)>80 or any(c in word for c in '\n\t<>[]{}|$#'): continue
                if word.casefold() in {'file','error','size','delete file','save changes','editing toolbar','text','select a file','name','system messages','settings'}: continue
                if native and word.rstrip(':').casefold() in {'tools','filename','file name','cancel'}: continue
                rows.setdefault(language,{})[role] = word
    result = dict(source=URL, sha256=SHA256, release=RELEASE, catalogs=catalogs,
                  attribution='Community translators listed in @metadata.authors in each catalog at the cited release.',languages=rows)
    target = ROOT/'naming'/('native-tool-terms.json' if native else 'editor-terms.json')
    target.write_text(json.dumps(result,ensure_ascii=False,sort_keys=True,indent=2)+'\n')


if __name__=='__main__':
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('release_tarball',type=Path)
    parser.add_argument('--native',action='store_true')
    options=parser.parse_args()
    freeze(options.release_tarball, options.native)
