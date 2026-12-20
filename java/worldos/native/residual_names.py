"""Attested desktop vocabulary and whole-role names for the shipped native sources."""
import csv
from functools import lru_cache
import json
from pathlib import Path
import unicodedata
from urllib.parse import quote

ROOT = Path(__file__).resolve().parents[1]
# Nouns with the same sense in the source and the upstream UI vocabulary.
DESKTOP = {'단추':'button', '창':'window', '글표지':'label', '터미널':'terminal',
           '파일':'file', '이름':'name', '크기':'size', '오류':'error', '설정':'settings'}
REGIONAL = {
    ('BRA','pt'): {'가상상자':'GerenciadorVirtualBox', '등록목록':'lerListaDeMáquinasRegistradas',
                   '도구파일이름':'NomesDeArquivosDasFerramentas','동작받이':'ReceptorDeAções',
                   '수거저장기':'RegistradoresDoColetor','자바파일묶기':'agruparArquivosJava',
                   '자바파일시험':'TesteDeArquivosJava','파일보존':'preservarArquivo',
                   '파일보존시험':'TesteDePersistênciaDoArquivo','파일없음예외':'ExceçãoDeArquivoAusente',
                   '파일전송과번역':'TransferênciaDeArquivosECompilação','화면합성':'ComposiçãoDaTela'},
    ('ABW','pap'): {'시험':'Pruebanan', '문서':'Documentonan', '도구':'Hermentnan', '취소':'Cancela',
                    '가상상자':'ManehoDiVirtualBox', '가상상자실행':'EhecutaCuVirtualBox',
                    '명령실행':'ehecutaInstruccion', '등록목록':'lesaListaDiVMnanRegistra',
                    '읽은값':'balorLesa', '가상기계들':'VMnan', '가짜상자':'VirtualBoxDiPrueba'},
}

@lru_cache(maxsize=1)
def portuguese_kernel_roles():
    with (ROOT/'native/inputs/portuguese-kernel-roles.tsv').open(encoding='utf-8') as stream:
        return list(csv.DictReader(stream, delimiter='\t'))


REGIONAL['BRA','pt'].update({r['original']:r['pt_BR'] for r in portuguese_kernel_roles() if r['pt_BR']})

@lru_cache(maxsize=1)
def catalogs():
    read = lambda name: json.loads((ROOT/'naming'/name).read_text())['languages']
    with (ROOT/'native/inputs/native-tool-roles.tsv').open(encoding='utf-8') as stream:
        rows = {r['language']:{k:v for k,v in r.items() if k!='language' and v}
                for r in csv.DictReader(stream, delimiter='\t')}
    return read('desktop-terms.json'), read('editor-terms.json'), rows


@lru_cache(maxsize=1)
def native_catalog():
    return json.loads((ROOT/'naming/native-tool-terms.json').read_text())['languages']


@lru_cache(maxsize=1)
def dictionary_catalog():
    return json.loads((ROOT/'naming/native-dictionary-terms.json').read_text())


def dictionary_identifier(language, word):
    from country_naming import identifier
    if language.partition('_')[0] in ('kwk','gwi','usp'):
        # In these community orthographies the apostrophe is a pronounced
        # consonant or marks glottalization. Keep it with an identifier-safe letter.
        word=word.replace("'",'ʼ').replace('’','ʼ')
    if language == 'ar':
        word = {'وَاحِد': 'واحد', 'اِثْنَانِ': 'اثنان', 'أَوَّل': 'أول', 'ثَانٍ': 'ثان',
                'ثَالِث': 'ثالث', 'رَابِع': 'رابع', 'خَامِس': 'خامس'}.get(word, word)
    if language.partition('_')[0] in ('ru','uk','be','bg'):
        # Dictionary headwords mark stress. Keep orthographic letters such
        # as й, ё, ў and ѝ when producing ordinary code identifiers.
        word = word.replace('\u0301', '')
    return unicodedata.normalize('NFKC',identifier(word))


def dictionary_evidence(language, mapping):
    catalog = dictionary_catalog()
    result = {}
    for original, entry in catalog['languages'].get(language, {}).items():
        word, source = entry[:2]
        if mapping.get(original) == dictionary_identifier(language,word):
            result[original] = entry
    return result


def edition_dictionary_sources(language, attestations):
    """Carry resolvable source references with a country edition exported on its own."""
    sources=dictionary_catalog()['sources']
    refs={}
    for word, reference, *facts in attestations.values():
        family, _, key=reference.partition('/')
        if family=='wd':
            refs[reference]={'url':'https://www.wikidata.org/wiki/Special:EntityData/'+key+'.json',
                             'revision':sources['wd']['revisions'][key]}
        elif family=='wikt-fr':
            refs[reference]=sources[family]['references'][key]
        elif family=='wikt':
            refs[reference]={'url':'https://en.wiktionary.org/wiki/'+quote(key)+'#English'}
        elif family=='wikt-native':
            refs[reference+'/'+word]={'url':'https://en.wiktionary.org/wiki/'+quote(word.replace(' ','_'))+'#'+quote(key.replace(' ','_')),'language':language}
        elif family=='number-tables':
            refs[reference]=sources[family]['pages'][key]
        elif family=='ui':
            package=key.split('/')[0]
            refs['ui/'+package]=sources['ui']['releases'][package]
            refs[reference]=sources['ui']['contexts'][key]
        elif family=='technology':
            refs[reference]=sources[family]['names'][key]
        elif family=='commonvoice':
            code,context=key.split('/',1)
            info=sources[family]
            msg=info['messages'][context]
            refs[reference]={'key':msg['key'],'english':msg['english'],'korean':msg['korean'],
                'url':'https://github.com/common-voice/common-voice/blob/'+info['revision']+'/'+info['prefix']+code+'/'+msg['path']}
        elif family=='community':
            refs[reference]=sources[family]['records'][key]
        elif family=='comparative':
            package=key.split('/')[0]
            refs['comparative/'+package]={'url':sources[family]['releases'][package]}
        elif family in sources:
            refs[family]={k:v for k,v in sources[family].items() if k in ('url','release','revision','archive')}
        if facts:
            refs.setdefault('word_histories',{'url':'https://en.wiktionary.org/wiki/',
                'entry':'Look up the recorded local lemma under its language. Explicit comparative sources are linked alongside their forms.'})
    return refs


# These fixtures exercise an entire word and select the example language.
# Their Python test prefix is independent of the language of the subject.
TEST_SUBJECTS = {'test_낱말': '단어', 'test_언어': '언어'}


def test_name_evidence(language, mapping=None):
    entries = dictionary_catalog()['languages'].get(language, {})
    records = {}
    for method, subject in TEST_SUBJECTS.items():
        if subject not in entries:
            continue
        entry = entries[subject]
        name = 'test_' + dictionary_identifier(language, entry[0])
        if mapping is not None and mapping.get(method) != name:
            continue
        records[method] = {'identifier': name, 'subject_role': subject, 'attestation': entry}
        if mapping is not None:
            records[method]['sources'] = edition_dictionary_sources(language, {subject: entry})
    return records


KERNEL_CATALOGS = {'pt':'portuguese','it':'italian','ar':'arabic','ru':'russian','nl':'dutch','tr':'turkish'}


@lru_cache(maxsize=None)
def functional_corrections(language):
    with (ROOT/'native/inputs/kernel-role-corrections.tsv').open() as stream:
        return {r['original']:(r['prior'],r['proposal']) for r in csv.DictReader(stream,delimiter='\t')
                if r['language']==language}


def role_sources(language):
    sources = ['native/inputs/native-tool-roles.tsv','native/inputs/launcher-local-roles.tsv',
               'native/inputs/native-path-roles.tsv','native/inputs/burmese-native-paths.tsv',
               'naming/desktop-terms.json','naming/editor-terms.json','naming/native-tool-terms.json',
               'naming/native-dictionary-terms.json','native/inputs/kernel-dictionary-senses.tsv',
               'native/inputs/kernel-semantic-concepts.tsv','native/inputs/kernel-community-terms.tsv',
               'native/inputs/kernel-french-senses.tsv']
    if language in KERNEL_CATALOGS:
        sources.append('native/inputs/'+KERNEL_CATALOGS[language]+'-kernel-roles.tsv')
    if functional_corrections(language):
        sources.append('native/inputs/kernel-role-corrections.tsv')
    return sources


@lru_cache(maxsize=None)
def proposals(language):
    from country_naming import identifier
    from terms import RESERVED
    desktop, editor, tools = catalogs()
    values = dict(tools.get(language, {}))
    if language == 'pt':
        values.update({row['original']:row['pt'] for row in portuguese_kernel_roles()})
    if language in KERNEL_CATALOGS and language != 'pt':
        with (ROOT/'native/inputs'/(KERNEL_CATALOGS[language]+'-kernel-roles.tsv')).open() as stream:
            values.update({row['original']:row[language] for row in csv.DictReader(stream,delimiter='\t')})
    if language in ('pt','it','ru'):
        with (ROOT/'native/inputs/native-path-roles.tsv').open(encoding='utf-8') as stream:
            values.update({row['original']:row[language] for row in csv.DictReader(stream,delimiter='\t')})
    if language == 'my':
        with (ROOT/'native/inputs/burmese-native-paths.tsv').open(encoding='utf-8') as stream:
            values.update({row['original']:row['proposal'] for row in csv.DictReader(stream, delimiter='\t')})
    for original, concept in DESKTOP.items():
        label = desktop.get(language, {}).get(concept, [None])[0] or editor.get(language, {}).get(concept)
        if not label:
            continue
        symbol = unicodedata.normalize('NFKC', identifier(label))
        if (symbol.isidentifier() and symbol not in RESERVED and
                symbol.casefold() != concept and not any('가' <= c <= '힣' for c in symbol)):
            values[original] = symbol
    for original, label in native_catalog().get(language, {}).items():
        symbol = unicodedata.normalize('NFKC', identifier(label))
        if symbol.isidentifier() and symbol not in RESERVED and not any('가'<=c<='힣' for c in symbol):
            values.setdefault(original, symbol)
    for original, entry in dictionary_catalog()['languages'].get(language, {}).items():
        values.setdefault(original, dictionary_identifier(language,entry[0]))
    for role, evidence in test_name_evidence(language).items():
        values.setdefault(role, evidence['identifier'])
    return values


@lru_cache(maxsize=1)
def launcher_roles():
    with (ROOT/'native/inputs/launcher-local-roles.tsv').open(encoding='utf-8') as stream:
        return {row['language']:{key:unicodedata.normalize('NFKC', value)
                                 for key,value in row.items() if key != 'language' and value}
                for row in csv.DictReader(stream, delimiter='\t')}


def launcher_names(country, language):
    row = dict(launcher_roles().get(language, {}))
    if country == 'BRA' and language == 'pt':
        row['소유파일들'] = 'arquivosDaEdição'
    return row


def translate_launcher(source, country, language, edition_names=None):
    """Only launcher-local identifiers. Keep diagnostic strings, JSON keys and comments verbatim."""
    import re
    from source_names import make_renamer
    mapping = launcher_names(country, language)
    if edition_names is not None:
        added = proposals(language)
        mapping = {k:v for k,v in mapping.items() if k not in edition_names or
                   (k in added and edition_names[k] == added[k])}
    if not mapping:
        return source
    rename = make_renamer(mapping)
    literals = re.compile(r'''//[^\n]*|/\*[\s\S]*?\*/|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*' ''', re.X)
    pieces, start = [], 0
    for token in literals.finditer(source):
        pieces.extend((rename(source[start:token.start()]), token.group()))
        start = token.end()
    return ''.join(pieces) + rename(source[start:])
