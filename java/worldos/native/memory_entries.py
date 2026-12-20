"""Emit the board's two freestanding byte operations in the edition language."""
import csv
from functools import lru_cache
from pathlib import Path
import re
from posix_bodies import rename

# Match both complete original bodies, including which arguments the loops
# use and which pointer is returned. Reject independently evolved routines.
FILL = re.compile(r'^void \*memset\(void \*(\S+), int (\S+), size_t (\S+)\) \{ unsigned char \*(\S+) = \1; while \(\3--\) \*\4\+\+ = \2; return \1; \}$',re.M)
COPY = re.compile(r'^void \*memcpy\(void \*(\S+), const void \*(\S+), size_t (\S+)\) \{ unsigned char \*(\S+) = \1; const unsigned char \*(\S+) = \2; while \(\3--\) \*\4\+\+ = \*\5\+\+; return \1; \}$',re.M)


@lru_cache(maxsize=1)
def profiles():
    path = Path(__file__).resolve().parents[1]/'naming/memory-operations.tsv'
    result = {}
    with path.open(encoding='utf-8') as stream:
        for row in csv.DictReader(stream,delimiter='\t'):
            lang = row.pop('language')
            if len(set(row.values())) != len(row) or not all(x.isidentifier() for x in row.values()):
                raise ValueError('Invalid memory-operation names: '+lang)
            result[lang] = row
    return result


def implement(tree, language):
    row = profiles().get(language)
    if row is None:
        return
    boards = [p for p,data in tree.items() if p.startswith('platforms/rpi4-native/') and
              p.endswith('.c') and b'cntpct_el0' in data and b'0xfe201000u' in data]
    if len(boards)!=1:
        raise ValueError('Expected exactly one board memory implementation: '+language)
    path = boards[0]
    text = tree[path].decode()
    if 'void *'+row['fill']+'(' in text and 'void *'+row['copy']+'(' in text:
        return
    if len(FILL.findall(text))!=1 or len(COPY.findall(text))!=1:
        raise ValueError('Unexpected board memory implementation: '+path)
    fill = '''void *{fill}(void *{destination}, int {byte}, size_t {count}) {{
    for (size_t {index} = 0; {index} < {count}; ++{index}) {{
        ((unsigned char *){destination})[{index}] = (unsigned char){byte};
    }}
    return {destination};
}}'''.format(**row)
    copy = '''void *{copy}(void *{destination}, const void *{source}, size_t {count}) {{
    for (size_t {index} = 0; {index} < {count}; ++{index}) {{
        ((unsigned char *){destination})[{index}] = ((const unsigned char *){source})[{index}];
    }}
    return {destination};
}}'''.format(**row)
    text = COPY.sub(lambda _:copy,FILL.sub(lambda _:fill,text))
    text = rename(text,{'memset':row['fill'],'memcpy':row['copy']})
    exports = ['extern __typeof__({0}) {1} __attribute__((alias("{0}")));'.format(row[key],abi)
               for key,abi in [('fill','memset'),('copy','memcpy')]]
    tree[path] = (text.rstrip()+'\n'+'\n'.join(exports)+'\n').encode()
