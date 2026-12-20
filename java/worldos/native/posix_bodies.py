"""Give native POSIX entry points their edition's implementation and keep the C ABI."""
import csv
from functools import lru_cache
from pathlib import Path
import re

FILE = ('open','creat','read','write','close','lseek','dup','dup2','unlink','ftruncate','fsync','fstat','fcntl')
NET = ('socket','bind','sendto','recvfrom','getsockname','setsockopt','inet_pton','inet_ntop','htons','htonl','ntohs','ntohl')
# Treat UTF-8 identifiers (including combining marks) as indivisible C tokens.
TOKEN = re.compile(r"""//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'|(?:[A-Za-z_]|[^\x00-\x7f])(?:[A-Za-z0-9_]|[^\x00-\x7f])*""", re.S)


def rename(source, changes):
    return TOKEN.sub(lambda m: changes.get(m.group(), m.group()), source)



def functions(header, implementation, operations):
    """Transform the known definition grammar. Unrecognised prototypes are an error."""
    aliases = dict((standard, local) for local, standard in re.findall(
        r'^#define[ \t]+(\S+)[ \t]+(\w+)[ \t]*$',header,re.M) if standard in operations)
    if not aliases:
        return header, implementation
    if set(operations) != set(aliases) or len(set(aliases.values())) != len(operations):
        raise ValueError('Incomplete or ambiguous POSIX entry table')
    if any(name in operations and name!=standard for standard,name in aliases.items()):
        raise ValueError('Local API name shadows another native entry point')
    shims = []
    for standard in operations:
        name = aliases[standard]
        pattern = r'^([^#\s][^\n;{}()]*?(?:\s+|\*))'+standard+r'\(([^(){};]*)\)\s*\{'
        signature = re.search(pattern,implementation,re.M)
        if not signature:
            raise ValueError('Missing definition for '+standard)
        result, params = signature.groups()
        declaration = result+name+'('+params+')'
        header = re.sub(r'^#define[ \t]+'+re.escape(name)+r'[ \t]+'+standard+r'[ \t]*$',lambda _:declaration+';',header,flags=re.M)
        if name==standard:
            continue
        args = [p.strip().split()[-1].lstrip('*') for p in params.split(',') if p.strip()!='...']
        body = ''
        if '...' in params:
            # Keep the implementation's own optional-argument predicate and type.
            start = signature.end()
            end = implementation.index('    return ',start)
            body = implementation[start:end].strip('\n')+'\n'
            local = re.match(r'\s*(?:mode_t|int)\s+(\S+) = 0;',body)
            if not local:
                raise ValueError('Unknown variadic implementation '+standard)
            args.append(local.group(1))
        shims.append(result+standard+'('+params+') {\n'+body+'    return '+name+'('+', '.join(args)+');\n}')
    first = min(header.index(name+'(') for name in aliases.values())
    before = header.rfind('\n',0,first)+1
    last = max(header.index(';',header.index(name+'('))+1 for name in aliases.values())
    header = (header[:before]+'#ifdef __cplusplus\nextern "C" {\n#endif\n'+header[before:last]
              +'\n#ifdef __cplusplus\n}\n#endif'+header[last:])
    source = rename(implementation, aliases)
    return header, source.rstrip()+'\n\n'+'\n'.join(shims)+'\n'


KOREAN_GUEST_FIXTURES = ('os/원문/주기억파일체계.java','os/시험/자바시험.py','os/시험/자바파일시험.py')


def align_guest_messages(tree):
    if '보존한 바이트 수'.encode() not in tree.get(KOREAN_GUEST_FIXTURES[0],b''): return
    for path in KOREAN_GUEST_FIXTURES[1:]:
        if path in tree:
            tree[path] = (tree[path].decode().replace("'Saved:' if 저장 else 'Cancelled; original preserved'",
                         "'보존한 바이트 수:' if 저장 else '취소했습니다. 원래 파일은 그대로입니다'")
                         .replace('java.txt  3 bytes', 'java.txt  3바이트')
                         .replace(r'(\d+) bytes', r'(\d+)바이트').encode())


def implement(tree, mapping, language):
    """Apply to a dictionary of edition-relative paths and bytes, also during generation."""
    if language == 'ko': align_guest_messages(tree)
    arm64_interfaces(tree, mapping, language)
    for ops, marker in [(FILE,b' O_RDONLY'),(NET,b' inet_pton')]:
        headers = [p for p,b in tree.items() if p.startswith('posix-kor/') and p.endswith('.h') and marker in b
                   and (b' open\n' if ops is FILE else b' socket\n') in b]
        if not headers:
            continue
        if len(headers)!=1:
            raise ValueError('Ambiguous native POSIX header '+str(headers))
        header = headers[0]
        include = ('#include <'+header.rsplit('/',1)[-1]+'>').encode()
        bodies = [p for p,b in tree.items() if p.startswith('posix-kor/') and p.endswith('.c') and include in b
                  and (b'\nint open(' if ops is FILE else b'\nint socket(') in b]
        if len(bodies)!=1:
            raise ValueError('Missing native implementation for '+header)
        impl = bodies[0]
        h,c = functions(tree[header].decode(),tree[impl].decode(),ops)
        tree[header],tree[impl] = h.encode(),c.encode()


@lru_cache(maxsize=1)
def transfer_names():
    path = Path(__file__).resolve().parents[1]/'naming/arm64-path-transfer.tsv'
    with path.open(encoding='utf-8') as f:
        return {r['language']:r['identifier'] for r in csv.DictReader(f, delimiter='\t')}


def arm64_interfaces(tree, mapping, language):
    # File glue for the bare-metal JFS service. Its public SDK already has a
    # complete per-edition signature for each of the nine file operations.
    roles = {'path':'경로', 'flags':'열기설정', 'fd':'파일서술자', 'buffer':'자료',
             'count':'바이트수', 'offset':'변위', 'origin':'기준점', 'size':'크기',
             'length':'길이', 'i':'첨자', 'done':'완료수', 'p':'자료위치',
             'value':'값', 'result':'호출결과',
             'address':'주소', 'backlog':'대기수', 'domain':'주소갈래',
             'type':'통신방식', 'protocol':'전송규약'}
    names = {token:mapping[role] for token,role in roles.items() if role in mapping}
    transfer = transfer_names().get(language, mapping.get('경로전달'))
    # An older glossary can give an unrelated binding the same spelling.
    def localized(source, params=None):
        candidates = names if params is None else params
        used = {m.group() for m in TOKEN.finditer(source)}
        return rename(source, {k:v for k,v in candidates.items() if v not in used and
                               list(candidates.values()).count(v) == 1})
    def abi_parameters(match):
        scope = match.group()
        params = dict(names)
        if re.search(r'\bpk_(?:read|write|sendto|recvfrom)\(',scope) and '바이트수' in mapping:
            params['n'] = mapping['바이트수']
        if re.search(r'\bpk_(?:sendto|recvfrom)\(',scope) and '설정' in mapping:
            # Socket message flags and open(2) mode flags have different roles.
            previous = params.pop('flags',None)
            flag = mapping['설정']
            if previous and previous != flag and previous in scope:
                scope = rename(scope,{previous:flag})
            params['flags'] = flag
        return localized(scope,params)
    for path in list(tree):
        if not path.startswith('posix-kor/arm64-native/') or not path.endswith(('.c','.h')):
            continue
        source = tree[path].decode()
        if 'static int path_set(' in source and 'return pk_open(' in source:
            start = source.index('int pk_size(')
            end = source.index('}', start)+1
            front, wrappers = source[:end], source[end:]
            pairs = re.findall(r'^\S+\s+(\S+?)\([^{};]*\)\s*\{\s*return (pk_\w+)\(',wrappers,re.M)
            if len(pairs)!=9 or len(dict(pairs))!=9:
                raise ValueError('Missing ARM64 file API definitions: '+path)
            source = rename(localized(front), {abi:local for local,abi in pairs}) + rename(
                wrappers, dict(pairs, **{abi:local for local,abi in pairs}))
        elif path.endswith('.h') and ('int pk_open(' in source or 'int pk_socket(' in source):
            # Parameter names are private to each prototype. Leave SDK types,
            # public struct fields and the edition's own API untouched.
            source = re.sub(r'^[^#\n;{}]*?\bpk_\w+\([^;{}]*\);', abi_parameters, source, flags=re.M)
        elif path.endswith('.c') and 'int pk_socket(' in source:
            # Limit substitution to ABI function scopes to protect asm operands
            # and struct member names elsewhere in the same file.
            source = re.sub(r'^[^#\n;{}]*?\bpk_\w+\([^;{}]*\)\s*\{[^{}]*\}',abi_parameters,source,flags=re.M)
        if transfer and path.endswith('.c') and 'static int path_set(' in source:
            source = rename(source, {'path_set': transfer})
        tree[path] = source.encode()
    # The newer Korean SDK already implements its functions under Korean names
    # and supplies linker ABI labels. Declare both spellings using those symbols.
    for legacy, data in list(tree.items()):
        if not legacy.startswith('posix-kor/arm64-native/') or b'#define pk_open ' not in data: continue
        aliases = dict(re.findall(r'^#define (pk_\w+) (\S+)$',data.decode(),re.M))
        include = '#include "'+legacy.rsplit('/',1)[-1]+'"'
        entries = []
        for key, content in list(tree.items()):
            if not key.startswith(legacy.rsplit('/',1)[0]+'/') or not key.endswith('.h'): continue
            source = content.decode()
            if include not in source: continue
            source = re.sub(r'^([^\n;#]*?)([^\s*()]+)(\([^;]*?\)) __asm__\("(pk_\w+)"\);$',
                            lambda m:m[0]+'\n'+m[1]+m[4]+m[3]+';',source,flags=re.M)
            for abi in ('pk_htons','pk_htonl'):
                if abi not in aliases: continue
                pattern = r'^static inline (uint(?:16|32)_t) '+re.escape(aliases[abi])+r'\(\1 (\S+?)\) \{[^\n]+'
                match = re.search(pattern,source,re.M)
                if match:
                    kind,arg = match.groups()
                    fn = 'static inline '+kind+' '+abi+'('+kind+' '+arg+') { return '+aliases[abi]+'('+arg+'); }'
                    source = source[:match.end()]+'\n'+fn+source[match.end():]
            tree[key] = source.replace(include+'\n','').encode()
            entries.append(key.rsplit('/',1)[-1])
        if len(entries)!=2: raise ValueError('Incomplete ARM64 ABI headers at '+legacy)
        tree[legacy] = ('#pragma once\n'+''.join('#include "'+name+'"\n' for name in sorted(entries))).encode()
