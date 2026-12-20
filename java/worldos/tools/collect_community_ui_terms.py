#!/usr/bin/env python3
"""Use exact English/Korean message pairs in Mozilla Common Voice's community translations."""
import argparse
from collections import defaultdict
import hashlib
import json
from pathlib import Path
import re
import tarfile

REVISION='d15442953b85ff96132351786332eaa4b6b75f49'
# The target role and both upstream labels must agree in this UI context.
# Reading aloud, giving a person's name and recording speech are different OS roles.
PAIRS={
 ('cancel','취소'):'취소',('close','닫기'):'닫기',('delete','삭제'):'지우기',
 ('settings','설정'):'설정',('download','다운로드'):'내려받기',('download','내려받기'):'내려받기',
 ('upload','업로드'):'올리기',('help','도움말'):'도움말',('next','다음'):'다음',
 ('back','뒤로'):'뒤로',('previous','이전'):'이전',('continue','계속'):'계속',('select','선택'):'고르기',
 ('language','언어'):'언어',('file name','파일 이름'):'파일명',('filename','파일 이름'):'파일명',
 ('file','파일'):'파일',('folder','폴더'):'폴더',('description','설명'):'설명',('size','크기'):'크기',
 ('width','너비'):'너비',('height','높이'):'높이',('length','길이'):'길이',('password','비밀번호'):'암호',
 ('password','암호'):'암호',('error','오류'):'오류',('search','검색'):'찾기',('open','열기'):'열기',
 ('save','저장'):'저장',('status','상태'):'상태',('version','버전'):'판번호',('edit','편집'):'편집',
 ('keyboard','키보드'):'글쇠판',('category','범주'):'범주',('reason','이유'):'이유',
 ('success','성공'):'성공',('title','제목'):'제목',('data','데이터'):'자료'}
MESSAGES=re.compile(r'^([a-z][a-z0-9-]*)\s*=\s*(\S[^\n]*)$',re.M)
def extract(path):
    corpus=defaultdict(dict);prefix='web/locales/common-voice/'
    with tarfile.open(str(path),mode='r|gz') as archive:
        for item in archive:
            if not item.isfile() or not item.name.endswith('.ftl') or '/'+prefix not in item.name:continue
            lang,part=item.name.split('/'+prefix,1)[1].split('/',1)
            data=archive.extractfile(item).read().decode('utf-8')
            corpus[lang][part]=dict(MESSAGES.findall(data))
    chosen={};records={};results=defaultdict(lambda:defaultdict(list))
    for part,en in corpus['en'].items():
        ko=corpus['ko'].get(part,{})
        for key,english in en.items():
            korean=ko.get(key,'').strip();role=PAIRS.get((english.strip().casefold(),korean))
            if not role:continue
            ref=part+'#'+key
            chosen[part,key]=(role,ref)
            records[ref]={'path':part,'key':key,'english':english,'korean':korean,'role':role}
    for code,files in corpus.items():
        for (part,key),(role,ref) in chosen.items():
            local=files.get(part,{}).get(key,'').strip()
            if local and len(local)<65 and not any(c in local for c in '{}<>[]='):
                results[code][role].append([local,ref])
    return {'revision':REVISION,'messages':records,'languages':results,'prefix':prefix,
            'sha256':hashlib.sha256(path.read_bytes()).hexdigest()}
if __name__=='__main__':
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('archive',type=Path);p.add_argument('output',type=Path);a=p.parse_args()
    d=extract(a.archive);a.output.write_text(json.dumps(d,ensure_ascii=False,sort_keys=True)+'\n')
    print(len(d['languages']),'locale catalogs,',len(d['messages']),'matched messages')
