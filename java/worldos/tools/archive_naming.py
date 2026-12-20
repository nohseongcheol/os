"""Generate the edition-owned newc writer and its normal launcher imports."""
import csv
from functools import lru_cache
import io
import keyword
from pathlib import Path
import tokenize
import unicodedata

ROOT = Path(__file__).resolve().parents[1]


@lru_cache(maxsize=1)
def profiles():
    with (ROOT/'naming/archive-roles.tsv').open(encoding='utf-8') as stream:
        rows = {}
        for row in csv.DictReader(stream, delimiter='\t'):
            language = row.pop('language')
            names = [unicodedata.normalize('NFKC',v) for v in row.values()]
            if len(set(names))!=len(names) or any(not v.isidentifier() or keyword.iskeyword(v) for v in names):
                raise ValueError('Invalid archive names for '+language)
            rows[language] = row
        return rows


def rename_python(text, names):
    tokens = tokenize.generate_tokens(io.StringIO(text).readline)
    return tokenize.untokenize(t._replace(string=names[t.string])
                               if t.type==tokenize.NAME and t.string in names else t for t in tokens)


def edition_tools(language, archive, launcher):
    names = profiles().get(language)
    if not names: return {'archive.py':archive, 'edition.py':launcher}
    module = names['module']
    public = {k:names[k] for k in ('cpio','directory_entries')}
    compatibility = ('import '+module+'\n\n'
                     'def cpio(entries, output):\n    return '+module+'.'+names['cpio']+'(entries, output)\n\n'
                     'def directory_entries(root):\n    yield from '+module+'.'+names['directory_entries']+'(root)\n')
    return {module+'.py':rename_python(archive,names), 'archive.py':compatibility,
            'edition.py':rename_python(launcher,dict(public,archive=module))}
