#!/usr/bin/env python3
"""Extract written cardinal and ordinal forms from independently identified language tables."""
import argparse
import hashlib
from html.parser import HTMLParser
import json
from pathlib import Path
import re
import unicodedata
class Tables(HTMLParser):
    def __init__(self):
        super().__init__()
        self.tables=[];self.table=None;self.row=None;self.cell=None
    def handle_starttag(self,tag,attrs):
        if tag=='table':self.table=[]
        if self.table is not None and tag=='tr':self.row=[]
        if self.row is not None and tag in ('th','td'):self.cell=[]
        if self.cell is not None and tag=='br':self.cell.append(' / ')
    def handle_data(self,data):
        if self.cell is not None:self.cell.append(data)
    def handle_endtag(self,tag):
        if tag in ('th','td') and self.cell is not None:
            self.row.append(' '.join(''.join(self.cell).split()));self.cell=None
        if tag=='tr' and self.row is not None:
            self.table.append(self.row);self.row=None
        if tag=='table' and self.table is not None:
            self.tables.append(self.table);self.table=None

def spelling(cell):
    text=cell.strip()
    pair=re.fullmatch(r'([^()/]+?)(?: / )? *\(([^()]+)\)',text)
    if pair:
        # A paired syllabic/alphabetic spelling and its Latin reading.
        # When scripts differ, use the non-Latin written form. Same-script
        # parentheticals can indicate gender, classifiers or varieties.
        options=[part.strip() for part in pair.groups()]
        latin=[all('LATIN' in unicodedata.name(c,'') for c in w if c.isalpha()) for w in options]
        if len(set(latin))==2:text=options[latin.index(False)]
        else:return ''
    if any(c in text for c in ',:/;[]~…=+()') or not text:return ''
    return text

def collect(index,directory):
    results={};pages={}
    for code,(name,slug) in json.loads(index.read_text()).items():
        if not re.fullmatch(r'[a-z0-9_-]+\.htm',slug):raise ValueError(slug)
        path=directory/slug
        if not path.exists():continue
        raw=path.read_bytes();parser=Tables();parser.feed(raw.decode('utf-8',errors='replace'))
        for table in parser.tables:
            if not table:continue
            headers=[h.lower() for h in table[0]]
            if not headers or headers[0].split(' / ')[0] not in ('','numeral','numerals','number','numbers'):continue
            cardinal=next((i for i,h in enumerate(headers) if h.split(' / ')[0] in ('cardinal','cardinals','cardinal number','cardinal numbers','native numbers')),None)
            ordinal=next((i for i,h in enumerate(headers) if h.split(' / ')[0] in ('ordinal','ordinals','ordinal number','ordinal numbers')),None)
            if cardinal is None:continue
            for row in table[1:]:
                if not row:continue
                number=re.fullmatch(r'([1-5])(?: *\((\d+)\))?',row[0])
                if not number or number[2] and int(number[2])!=int(number[1]):continue
                n=int(number[1]);roles=[]
                if n<=2:roles.append((('하나','둘')[n-1],cardinal))
                if ordinal is not None:roles.append((('첫째','둘째','셋째','넷째','다섯째')[n-1],ordinal))
                for role,col in roles:
                    if col>=len(row):continue
                    text=spelling(row[col])
                    if not text:continue
                    results.setdefault(code,{})[role]=[text,slug]
                    pages[slug]={'language':name,'url':'https://www.omniglot.com/language/numbers/'+slug,
                                 'sha256':hashlib.sha256(raw).hexdigest()}
            break
    return {'languages':results,'pages':pages}
def main():
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('index',type=Path)
    p.add_argument('directory',type=Path);p.add_argument('output',type=Path);a=p.parse_args()
    d=collect(a.index,a.directory);a.output.write_text(json.dumps(d,ensure_ascii=False,sort_keys=True)+'\n')
    print(len(d['languages']),'language tables with written forms')
if __name__=='__main__':main()
