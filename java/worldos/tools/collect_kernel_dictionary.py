#!/usr/bin/env python3
"""Build an offline, sense-specific terminology snapshot from downloaded public dictionaries."""
import argparse
from bisect import bisect_right
from collections import defaultdict
import csv
from functools import lru_cache
import json
from pathlib import Path
import re
import sys
import tarfile
import unicodedata
import xml.etree.ElementTree as ET
import zipfile

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT/'native'))
from residual_names import dictionary_identifier
from terms import RESERVED

ENTITIES = {'자바':'Q251','파이썬':'Q28865','글쇠판':'Q250','화소':'Q355198','바이트':'Q8799','비트':'Q8805',
            '초':'Q11574','밀리초':'Q723733','언어':'Q34770','이름':'Q82799','폴더':'Q201456',
            '암호':'Q161157','길이':'P2043','높이':'P2048','너비':'P2049','정수':'Q12503','색':'Q1075'}
MESSAGES = {'언어':'pagelang-language','암호':'userlogin-yourpassword','판번호':'version-software-version',
            '도구':'toolbox','접두':'interwiki-prefix-label','값':'redirect-value','설명':'listfiles_description','파일명':'upload-form-label-usage-filename'}
UNITS = {'밀리초':'duration-millisecond','초':'duration-second','화소':'graphics-pixel',
         '바이트':'digital-byte','비트':'digital-bit'}
AVOID = RESERVED | set('String Object Class Integer Short Long Byte Character System Math Number Boolean Float Double Exception RuntimeException Thread Error Throwable Override Deprecated Python None super self cls main class method open print exec type str id map dir file input list int range bool bytes dict len abs min max any sum globals locals format chr ord staticmethod property bytearray test True False null errno stdin stdout stderr exit size_t NULL EOF FILE'.split())
UNSUITABLE = {'obsolete','archaic','dated','historical','rare','dialectal','slang','vulgar','nonstandard',
              'transliteration','romanization','abbreviation','initialism','alternative','literary','poetic'}

def read_senses():
    with (ROOT/'native/inputs/kernel-dictionary-senses.tsv').open() as stream:
        return list(csv.DictReader(stream,delimiter='\t'))

def script_lookup(source):
    aliases = {}
    for line in source('PropertyValueAliases.txt').read_text().splitlines():
        parts = [p.strip() for p in line.split('#')[0].split(';')]
        if parts[0] == 'sc':
            aliases[parts[2]] = parts[1]
    ranges = []
    for line in source('Scripts.txt').read_text().splitlines():
        pieces = line.split('#')[0].strip().split(';')
        if len(pieces) == 2:
            points = [int(s,16) for s in pieces[0].strip().split('..')]
            ranges.append((points[0],points[-1],aliases[pieces[1].strip()]))
    ranges.sort()
    starts = [r[0] for r in ranges]
    @lru_cache(maxsize=16000)
    def lookup(char):
        point = ord(char)
        i = bisect_right(starts,point)-1
        return ranges[i][2] if i>=0 and ranges[i][1]>=point else 'Zzzz'
    return lookup

def collect(prefix, mediawiki, baseline, histories=None, panlex=None, numerals=None, ui=(), comparative=None, french=None, community_ui=None):
    source = lambda name: Path(str(prefix)+name)
    with baseline.open() as stream:
        tags = {r['language'] for r in csv.DictReader(stream,delimiter='\t') if
                r['layer']=='native' and int(r['korean_identifiers']) and r['language'] not in ('ko','und')}
    catalog = defaultdict(dict)
    revisions = {}
    lookup = script_lookup(source)
    cldr = zipfile.ZipFile(str(source('cldr48.zip')))
    likely = {n.get('from'):n.get('to').split('_')[1] for n in ET.fromstring(
        cldr.read('common/supplemental/likelySubtags.xml')).iter('likelySubtag')}
    scripts = {tag: (tag.split('_')[1] if '_' in tag else likely.get(tag)) for tag in tags}
    variants = defaultdict(list)
    for tag in sorted(tags):
        variants[tag.partition('_')[0]].append(tag)
    def offer(code, original, word, reference, default_spelling=False, community_script=None):
        if not isinstance(word,str) or not word.strip() or len(word)>55:
            return
        code = code.replace('-','_')
        base, _, declared = code.partition('_')
        if declared and (len(declared)!=4 or not declared.isalpha()):
            return
        word = unicodedata.normalize('NFC',word.strip().rstrip(':：').strip())
        if not word or not all(c.isalpha() or unicodedata.category(c).startswith('M') or
                               c in " _-’'‐ʼ" for c in word):
            return
        symbol = dictionary_identifier(base,word)
        if not symbol.isidentifier() or symbol in AVOID or len(symbol.encode())>120:
            return
        letters = {lookup(c) for c in word if c.isalpha()} - {'Zinh','Zyyy'}
        if not letters or 'Hang' in letters:
            return
        for tag in variants.get(base,()):
            expected = community_script if community_script and tag==base else scripts[tag]
            if not expected or declared and declared != expected:
                continue
            allowed = {'Jpan':{'Hani','Hira','Kana'},'Hans':{'Hani'},'Hant':{'Hani'}}.get(expected,{expected})
            if not letters <= allowed:
                continue
            if expected in ('Hans','Hant') and not (declared or default_spelling and likely.get(base)==expected):
                continue
            if original not in catalog[tag]:
                catalog[tag][original] = [word,reference]
    with tarfile.open(str(mediawiki)) as archive:
        for member in archive:
            match = re.search(r'/languages/i18n/([a-zA-Z_-]+)\.json$', member.name)
            if not match:
                continue
            code = match.group(1)
            if code.split('-')[0] not in variants:
                continue
            if '-' in code:
                language, script = code.split('-',1)
                code = language+'_'+script.title()
            labels = json.load(archive.extractfile(member))
            for original,key in MESSAGES.items():
                offer(code,original,labels.get(key),'mw/'+key,True)
    available = set(cldr.namelist())
    for code in sorted(tags | set(variants),key=lambda x:('_' not in x,x)):
        name = 'common/main/'+code+'.xml'
        if name in available:
            xml = ET.fromstring(cldr.read(name))
            for original,unit in UNITS.items():
                node = xml.find('.//unitLength[@type="long"]/unit[@type="'+unit+'"]')
                if node is None:
                    continue
                for count in ('one','other'):
                    pattern = node.findtext('unitPattern[@count="'+count+'"]') or ''
                    if pattern.count('{0}') == 1:
                        offer(code,original,pattern.replace('{0}','').strip(),'cldr/'+unit,True)
        annotation = 'common/annotations/'+code+'.xml'
        if annotation in available:
            elem = ET.fromstring(cldr.read(annotation)).find('.//annotation[@cp="⌨"][@type="tts"]')
            if elem is not None:
                offer(code,'글쇠판',elem.text,'cldr/keyboard',True)
    cldr.close()
    for original,entity in ENTITIES.items():
        entry = json.loads(source(entity+'.json').read_text())['entities'][entity]
        revisions[entity] = entry['lastrevid']
        for code,label in sorted(entry['labels'].items(), key=lambda item:('-' not in item[0],item[0])):
            if '-' in code:
                base,script = code.split('-',1)
                code = base+'_'+script.title()
            spelling=label['value']
            if entity in ('Q251','Q28865'):
                spelling=re.sub(r' *[（(][^()（）]+[）)]$', '', spelling)
            offer(code,original,spelling,'wd/'+entity,True)
    for row in read_senses():
        lemma = row['lemma']
        found = False
        for line in source('en-'+lemma+'.jsonl').read_text().splitlines():
            entry = json.loads(line)
            if entry['pos'] != row['pos'] or entry['word'] != lemma:
                continue
            for translation in entry.get('translations',[]):
                if not translation.get('sense','').startswith(row['sense prefix']):
                    continue
                found = True
                if UNSUITABLE.intersection(translation.get('tags',[])) or translation.get('raw_tags'):
                    continue
                offer(translation.get('lang_code',''),row['original'],translation.get('word'),'wikt/'+lemma)
        if not found:
            raise ValueError('English dictionary sense missing: '+lemma+' '+row['sense prefix'])
    external={}
    # PanLex publications identify a single concept by number and specify the script of each variety.
    iso = json.loads(Path('/usr/share/iso-codes/json/iso_639-3.json').read_text())['639-3']
    language_codes = {r['alpha_3']:r.get('alpha_2',r['alpha_3']) for r in iso}
    with zipfile.ZipFile(str(source('panlex.zip'))) as archive:
        for size, roles in ((207,{'하나':22,'둘':23,'오른쪽':199,'왼쪽':200,'이름':207}),
                            (110,{'하나':63,'둘':91,'이름':57})):
            for line in archive.read('panlex_swadesh/langs%d.txt'%size).decode().splitlines():
                variety,iso_code=line.split('\t')[:2]
                code=language_codes.get(iso_code,iso_code)
                if code not in variants:
                    continue
                words=archive.read('panlex_swadesh/swadesh%d/%s.txt'%(size,variety)).decode().splitlines()
                for role,index in roles.items():
                    options=words[index-1].split('\t') if len(words)>=index else []
                    if len(options)==1:
                        offer(code,role,options[0],'panlex/%d/%s/%d'%(size,variety,index))
    if numerals:
        tables=json.loads(numerals.read_text())
        external['number-tables']={'pages':tables['pages'],'attribution':'Omniglot, Simon Ager and the contributors credited in each language table.'}
        for code,entries in tables['languages'].items():
            for role,(word,slug) in entries.items():
                offer(code,role,word,'number-tables/'+slug)
    if ui:
        external['ui']={'releases':{},'contexts':{},'attribution':'The translation teams credited by the respective projects in the source gettext catalogs.'}
        for archive in ui:
            data=json.loads(archive.read_text())
            external['ui']['releases'].update(data['releases'])
            external['ui']['contexts'].update(data['messages'])
            for code,entries in data['languages'].items():
                for role,choices in entries.items():
                    for word,reference in choices:
                        offer(code,role,word,'ui/'+reference)
    for code,word in {'haw':'inoa','mi':'ingoa','sm':'igoa','to':'hingoa','niu':'higoa',
                      'tvl':'igoa','tkl':'igoa','rar':'ingoa','puk':'ingoa'}.items():
        offer(code,'이름',word,'pollex/higoa')
        for tag in variants.get(code,()):
            entry=catalog[tag].get('이름')
            if entry and entry[0].casefold()==word:
                entry.append({'relation':'reflex of reconstructed form','language':'Proto-Polynesian',
                              'form':'*higoa','reference':'https://pollex.eva.mpg.de/entry/higoa/'})
    if histories:
        native=json.loads(histories.read_text())
        for code,roles in native['direct'].items():
            for role, entries in roles.items():
                for word,language_name,origin in entries:
                    offer(code,role,word,'wikt-native/'+language_name)
                    for tag in variants.get(code,()):
                        saved=catalog[tag].get(role)
                        if origin and saved and saved[0]==word and len(saved)==2:
                            saved.append({'relation':origin[0],'language':origin[1],'form':origin[2],
                                          'entry_language':language_name})
    if panlex:
        supplement=json.loads(panlex.read_text())
        external['plm']={'revision':supplement['revision'],'license':'CC0-1.0',
                         'url':'https://huggingface.co/datasets/cointegrated/panlex-meanings/tree/'+supplement['revision'],
                         'semantics':'https://dev.panlex.org/database-design/'}
        for code,roles in supplement['languages'].items():
            for role,entries in roles.items():
                for word,meaning,variety,corroboration in entries:
                    if role in ('하나','둘') and set(corroboration) <= {37566315,37566316}:
                        # This series mixes modern orthographies and phonetic records.
                        # Its isolated forms cannot select between the two.
                        continue
                    offer(code,role,word,'plm/'+str(meaning)+'/'+variety)
    # These secondary tables add names without changing previously selected spellings.
    with zipfile.ZipFile(str(source('cldr48.zip'))) as archive:
        for code in sorted(tags | set(variants),key=lambda x:('_' not in x,x)):
            path='common/main/'+code+'.xml'
            if path in available:
                xml=ET.fromstring(archive.read(path))
                second=xml.findtext('.//fields/field[@type="second"]/displayName')
                offer(code,'초',second,'cldr/date-field-second',True)
            path='common/annotations/'+code+'.xml'
            if path in available:
                xml=ET.fromstring(archive.read(path))
                for role,glyph in {'폴더':'📁','더하기':'➕','빼기':'➖','나누기':'➗'}.items():
                    node=xml.find('.//annotation[@cp="'+glyph+'"][@type="tts"]')
                    if node is not None:
                        offer(code,role,node.text,'cldr/annotation-'+glyph,True)
            path='common/rbnf/'+code+'.xml'
            if path not in available:continue
            xml=ET.fromstring(archive.read(path))
            for attr,roles in [('spellout-cardinal',('하나','둘')),('spellout-numbering',('하나','둘')),
                               ('spellout-ordinal',('첫째','둘째','셋째','넷째','다섯째'))]:
                group=xml.find('.//ruleset[@type="'+attr+'"]')
                if group is None:continue
                for index,role in enumerate(roles,1):
                    name=group.findtext('rbnfrule[@value="'+str(index)+'"]') or ''
                    if name.endswith(';'):
                        offer(code,role,name[:-1],'cldr/rbnf-'+attr+'-'+str(index),True)
    if comparative:
        comparison=json.loads(comparative.read_text())
        external['comparative']={'releases':comparison['releases'],'attribution':'Blust, Trussel and Smith (ACD); Haspelmath and Tadmor (WOLD); Key and Comrie (IDS), with their named dictionary contributors.'}
        for code,roles in comparison['languages'].items():
            for role,entries in roles.items():
                for word,reference in entries:offer(code,role,word,'comparative/'+reference)
        for code,roles in comparison['histories'].items():
            for role,entries in roles.items():
                for tag in variants.get(code,()):
                    existing=catalog[tag].get(role)
                    if not existing:continue
                    facts=[fact for word,fact in entries if existing[0].casefold()==word.casefold()]
                    if facts and all(fact==facts[0] for fact in facts):
                        if len(existing)==2:existing.append(facts[0])
                        elif existing[2]!=facts[0]:existing[2]['comparative_evidence']=facts[0]
    with (ROOT/'native/inputs/kernel-community-terms.tsv').open() as f:
        records={}
        for row in csv.DictReader(f,delimiter='\t'):
            code,role=row['language'],row['original']
            community=row['community_script'] or None
            if community and not (code in ('hnj','mww') and community=='Latn'):
                raise ValueError('Community orthography requires a documented locale: '+code)
            key=code+'/'+role
            records[key]={'url':row['reference'],'language':code,'spelling':row['spelling']}
            if community:
                records[key].update(script=community,orthography='Romanized Popular Alphabet',
                    orthography_source='https://arhiiv.eki.ee/knab/lat/kblhmn2.pdf')
            offer(code,role,row['spelling'],'community/'+key,community_script=community)
        external['community']={'records':records}
    if french:
        data=json.loads(french.read_text())
        external['wikt-fr']={'references':data['references'],'attribution':'Wiktionnaire contributors',
                             'license':'https://fr.wiktionary.org/wiki/Wiktionnaire:Licence'}
        for code,roles in data['languages'].items():
            for role,entries in roles.items():
                for word,key in entries:
                    offer(code,role,word,'wikt-fr/'+key)
    if community_ui:
        ui_data=json.loads(community_ui.read_text())
        external['commonvoice']={'revision':ui_data['revision'],'sha256':ui_data['sha256'],
            'messages':ui_data['messages'],'prefix':ui_data['prefix'],
            'url':'https://github.com/common-voice/common-voice/tree/'+ui_data['revision'],
            'attribution':'Common Voice localization contributors on Mozilla Pontoon'}
        for code,roles in ui_data['languages'].items():
            for role,choices in roles.items():
                for word,key in choices:
                    # An untranslated upstream fallback is insufficient by itself.
                    if word.casefold()!=ui_data['messages'][key]['english'].casefold():
                        offer(code,role,word,'commonvoice/'+code+'/'+key)
    if histories:
        for tag,roles in catalog.items():
            code=tag.split('_')[0]
            for entry in roles.values():
                origin=native['histories'].get(code,{}).get(entry[0].casefold())
                if origin and len(entry)==2:
                    entry.append({'relation':origin[0],'language':origin[1],'form':origin[2],
                                  'entry_language_code':code})
    # These two directory/package roles designate the named programming languages.
    # Prefer a locally attested spelling; use the published product name otherwise.
    # Keep these separate from local word evidence in the source and reports.
    proper={'자바':('Java','https://docs.oracle.com/javase/specs/jls/se21/html/index.html'),
            '파이썬':('Python','https://www.python.org/psf/trademarks/')}
    external['technology']={'names':{label:{'url':url,'kind':'published programming language name'}
                                     for label,url in proper.values()}}
    external['technology']['names']['Python']['name_history']='https://docs.python.org/3/faq/general.html#why-is-it-called-python'
    for tag in tags:
        for role,(label,_) in proper.items():
            catalog[tag].setdefault(role,[label,'technology/'+label])
    for tag in list(catalog):
        if not catalog[tag]:del catalog[tag]
    sources={'cldr':{'release':'48','url':'https://www.unicode.org/Public/cldr/48/core.zip',
                               'license':'https://www.unicode.org/license.txt'},
                       'pollex':{'url':'https://pollex.eva.mpg.de/entry/higoa/'},
                       'panlex':{'release':'January 2017, edited by Jonathan Pool',
                                 'url':'https://dev.panlex.org/panlex-swadesh-corpus/',
                                 'archive':'https://raw.githubusercontent.com/nltk/nltk_data/gh-pages/packages/corpora/panlex_swadesh.zip'},
                       'wd':{'revisions':revisions,'url':'https://www.wikidata.org/wiki/Special:EntityData/',
                             'license':'CC0'},
                       'mw':{'release':'1.44.0','url':'https://releases.wikimedia.org/mediawiki/1.44/mediawiki-1.44.0.tar.gz'},
                       'wikt':{'edition':'English Wiktionary contributors, via Wiktextract / Kaikki',
                               'url':'https://kaikki.org/dictionary/English/',
                               'license':'https://en.wiktionary.org/wiki/Wiktionary:Copyrights'}}
    origin_file=source('wiktextract-origin.json')
    if origin_file.is_file():
        sources['wikt']['native_entry_dump']=json.loads(origin_file.read_text())
    sources.update(external)
    return {'sources':sources,'languages':dict(catalog)}

def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('--prefix',type=Path,required=True,help='prefix of local UCD, CLDR, Wikidata and Kaikki input file names')
    parser.add_argument('--mediawiki',type=Path,required=True)
    parser.add_argument('--previous',type=Path,help='retain already deployed and attested choices when new sources add synonyms')
    parser.add_argument('--baseline',type=Path,default=ROOT/'verification/korean-names-after.tsv')
    parser.add_argument('--output',type=Path,default=ROOT/'naming/native-dictionary-terms.json')
    parser.add_argument('--native-entries',type=Path,help='output of collect_kernel_word_histories.py')
    parser.add_argument('--panlex',type=Path)
    parser.add_argument('--comparative',type=Path)
    parser.add_argument('--french',type=Path)
    parser.add_argument('--community-ui',type=Path)
    parser.add_argument('--number-tables',type=Path)
    parser.add_argument('--ui',type=Path,nargs='*',default=[])
    args=parser.parse_args()
    data=collect(args.prefix,args.mediawiki,args.baseline,args.native_entries,args.panlex,args.number_tables,args.ui,args.comparative,args.french,args.community_ui)
    if args.previous:
        previous=json.loads(args.previous.read_text())
        for lang,roles in previous['languages'].items():
            for key,entry in roles.items():
                proposed=data['languages'].get(lang,{}).get(key)
                if not proposed:raise ValueError('Lost source evidence: '+lang+' '+key)
                if proposed[:2]!=entry[:2]:
                    if proposed[0]==entry[0] and len(proposed)>2:
                        data['languages'][lang][key]=entry[:2]+proposed[2:]
                    else:
                        data['languages'][lang][key]=entry
    args.output.write_text(json.dumps(data,ensure_ascii=False,indent=1,sort_keys=True)+'\n')
    print(len(data['languages']), 'language/script tags;', sum(map(len,data['languages'].values())), 'attestations')

if __name__=='__main__':
    main()
