#!/usr/bin/env python3
"""Match complete kernel roles to upstream English and Korean UI strings in the same gettext context."""
import argparse
from collections import defaultdict
import csv
import email
import struct
import hashlib
import json
from pathlib import Path
import re
import subprocess
import sys
import tarfile
import unicodedata

ROOT=Path(__file__).resolve().parents[1]
sys.path.insert(0,str(ROOT/'native'))
from country_naming import names_for_country
RELEASES={'gtk':'https://download.gnome.org/sources/gtk+/3.24/gtk+-3.24.43.tar.xz',
          'glib':'https://download.gnome.org/sources/glib/2.82/glib-2.82.5.tar.xz',
          'nautilus':'https://download.gnome.org/sources/nautilus/47/nautilus-47.6.tar.xz',
          'gnome-builder':'https://download.gnome.org/sources/gnome-builder/47/gnome-builder-47.2.tar.xz',
          'libreoffice':'https://dev-builds.libreoffice.org/pre-releases/src/libreoffice-translations-25.2.3.2.tar.xz'}
OFFICE_MODULES={'svtools','svx','sfx2','vcl','cui','framework','basctl','desktop','filter','sc','dbaccess','xmlsecurity','starmath'}
TAGS={'sr@latin':'sr_Latn','sr-Latn':'sr_Latn','zh_TW':'zh_Hant','zh_CN':'zh_Hans','zh-CN':'zh_Hans',
      'zh-TW':'zh_Hant','uz@cyrillic':'uz_Cyrl','pa_PK':'pa_Arab','bn_IN':'bn','bn-IN':'bn'}
def label(s):
    s=re.sub(r'\s*\([_~]?[A-Za-z]\)\s*$', '',s.strip())
    return s.replace('_','').replace('~','').strip().rstrip(':：.…').strip()
def normalize(s):
    return ' '.join(unicodedata.normalize('NFKC',label(s)).casefold().split())
def catalog(raw):
    proc=subprocess.run(['msgfmt','-o','-','-'],input=raw,stdout=subprocess.PIPE,stderr=subprocess.PIPE)
    if proc.returncode: raise ValueError(proc.stderr.decode(errors='replace')[:500])
    # Only singular translations are compared. Some upstream catalogs omit
    # the plural formula, which is immaterial to those message records.
    data=proc.stdout
    endian='<' if data[:4]==bytes.fromhex('de120495') else '>'
    _,_,count,ids,translations=struct.unpack_from(endian+'5I',data)
    def entry(offset,i):
        size,start=struct.unpack_from(endian+'2I',data,offset+8*i)
        return data[start:start+size]
    rows={entry(ids,i):entry(translations,i) for i in range(count)}
    header=email.message_from_bytes(rows.get(b'',b''))
    encoding=header.get_content_charset() or 'utf-8'
    return {key.decode(encoding):value.decode(encoding) for key,value in rows.items()
            if key and b'\0' not in key and b'\0' not in value}
def identify(package,name):
    parts=Path(name).parts
    if package=='libreoffice':
        if len(parts)>=5 and parts[-1]=='messages.po' and parts[-2] in OFFICE_MODULES and 'source' in parts:
            return parts[-2],parts[-3]
    elif len(parts)==3 and parts[1] in ('po','po-properties','po-vfs') and name.endswith('.po'):
        return parts[1],Path(parts[-1]).stem
    return None
def roles():
    candidates=defaultdict(set);approved=defaultdict(set)
    for original,english in names_for_country('GBR','en').items():
        words=re.findall(r'[A-Z]?[a-z]+|[A-Z]+(?=[A-Z][a-z]|$)|[0-9]+',english)
        for parts in [words,words[:-1] if words and words[-1]=='Value' else []]:
            if parts:candidates[' '.join(parts).casefold()].add(original)
    with (ROOT/'native/inputs/kernel-semantic-concepts.tsv').open() as stream:
        for row in csv.DictReader(stream,delimiter='\t'):
            if row['evidence']=='technical':
                approved[row['lemma'].casefold()].add(row['original'])
    with (ROOT/'native/inputs/kernel-dictionary-senses.tsv').open() as stream:
        for row in csv.DictReader(stream,delimiter='\t'):
            candidates[row['lemma']].add(row['original'])
    return candidates,approved
def collect(paths):
    candidates,approved=roles();matches={};terms=defaultdict(dict);resources={}
    with (ROOT/'verification/korean-names-after.tsv').open() as f:
        targets={r['language'] for r in csv.DictReader(f,delimiter='\t') if r['layer']=='native' and
                 int(r['korean_identifiers']) and r['language'] not in ('ko','und') and r['edition'].split('/')[1]!='KOR'}
    for package,path in paths:
        resources[package]={'url':RELEASES[package],'sha256':hashlib.sha256(path.read_bytes()).hexdigest()}
        indexes={}
        for phase in ('ko','local'):
            with tarfile.open(str(path),mode='r|xz') as archive:
                for member in archive:
                    hit=identify(package,member.name)
                    if not hit or not member.isfile():continue
                    component,language=hit
                    language=TAGS.get(language,language)
                    if phase=='ko' and language!='ko' or phase=='local' and language not in targets:
                        continue
                    if phase=='local' and component not in indexes:continue
                    messages=catalog(archive.extractfile(member).read())
                    if phase=='ko':
                        chosen={}
                        for msg,translated in messages.items():
                            if not isinstance(msg,str) or not msg or not isinstance(translated,str):continue
                            ctx,sep,english=msg.rpartition('\x04')
                            key=normalize(english)
                            if not key or len(key)>65:continue
                            korean=normalize(translated).replace(' ','')
                            pairs={role for role in candidates.get(key,()) if normalize(role)==korean}
                            pairs.update(approved.get(key,()))
                            if pairs:
                                ident=hashlib.sha256((component+'\x00'+msg).encode()).hexdigest()[:16]
                                chosen[msg]=(ident,sorted(pairs))
                                matches[package+'/'+ident]={'component':component,'msgid':english,'context':ctx,
                                                            'korean':translated,'roles':sorted(pairs)}
                        indexes[component]=chosen
                    else:
                        for msg,(ident,pairs) in indexes[component].items():
                            text=messages.get(msg)
                            if not isinstance(text,str):continue
                            text=label(text)
                            if not text or len(text)>75:continue
                            for role in pairs:
                                terms[language].setdefault(role,[]).append([text,package+'/'+ident])
    return {'releases':resources,'messages':matches,'languages':terms}

def main():
    p=argparse.ArgumentParser(description=__doc__);p.add_argument('output',type=Path)
    for name in RELEASES:p.add_argument('--'+name,type=Path)
    a=p.parse_args();paths=[(k,getattr(a,k.replace('-','_'))) for k in RELEASES if getattr(a,k.replace('-','_'))]
    data=collect(paths)
    a.output.write_text(json.dumps(data,ensure_ascii=False,sort_keys=True)+'\n')
    print(len(data['messages']),'contexts;',len(data['languages']),'language tags')
if __name__=='__main__':main()
