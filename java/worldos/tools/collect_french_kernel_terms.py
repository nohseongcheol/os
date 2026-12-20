#!/usr/bin/env python3
"""Read translations from the reviewed sense in a pinned French Wiktionary revision."""
import argparse
from collections import defaultdict
import csv
import hashlib
import json
from pathlib import Path
import re

ROOT=Path(__file__).resolve().parents[1]
def sections(wikitext):
    languages=re.split(r'(?m)^==\s*\{\{langue\|([^{}|]+)\}\}\s*==\s*$',wikitext)
    if 'fr' not in languages:return []
    french=languages[languages.index('fr')+1]
    return [(m[1],m[2]) for m in re.finditer(r'\{\{trad-début([^\n]*)\n([\s\S]*?)\{\{trad-fin\}\}',french)]

def collect(paths):
    with (ROOT/'native/inputs/kernel-french-senses.tsv').open() as stream:
        chosen=list(csv.DictReader(stream,delimiter='\t'))
    pages={}
    for path in paths:
        for p in json.loads(path.read_text())['query']['pages'].values():
            if 'revisions' in p:pages[p['title']]=p['revisions'][0]
    result=defaultdict(lambda:defaultdict(list));sources={}
    for row in chosen:
        lemma=row['lemma'];rev=pages[lemma];index=int(row['section'])
        if rev['revid']!=int(row['revision']):raise ValueError('Unexpected revision for '+lemma)
        header,body=sections(rev['slots']['main']['*'])[index]
        if hashlib.sha256(header.encode()).hexdigest()!=row['header_sha256']:
            raise ValueError('Translation sense changed for '+lemma)
        key=str(rev['revid'])+'/'+str(index)
        sources[key]={'url':'https://fr.wiktionary.org/w/index.php?oldid='+str(rev['revid']),
                      'entry':lemma,'translation_section':index,'role':row['original']}
        for line in body.splitlines():
            # Unqualified, unambiguous written forms only. Discard readings,
            # inline alternates, sense notes and gender-specific alternatives.
            m=re.fullmatch(r'\*\s*\{\{T\|([a-z-]+)\}\}\s*:\s*\{\{trad[+-]?\|([a-z-]+)\|([^{}|]+)(?:\|[^{}]*)?\}\}\s*',line)
            if not m or m[1]!=m[2] or re.search(r'[ˈˌːˑʲʷʰˠˤ͜͡\[\]~/\\=+]',m[3]):continue
            result[m[1]][row['original']].append([m[3].strip(),key])
    return {'languages':result,'references':sources}
if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('output',type=Path);p.add_argument('inputs',type=Path,nargs='+');a=p.parse_args()
    data=collect(a.inputs);a.output.write_text(json.dumps(data,sort_keys=True,ensure_ascii=False)+'\n')
    print(len(data['languages']),'language labels in',len(data['references']),'pinned sections')
