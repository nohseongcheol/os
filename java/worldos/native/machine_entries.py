"""Keep edition-owned C definitions visible to the linker under their source names."""
from functools import lru_cache
import re

PLATFORM = 'platforms/rpi4-native/'
ALIAS = re.compile(r'^#define[ \t]+(\S+)[ \t]+([A-Za-z_]\w*)[ \t]*$', re.M)
# These imports are supplied by assembler, the linker script or the Java AOT
# backend. They have no definition in the C/C++ translation units.
IMPORTS = set("""
context_switch java_entry java_task jfs_entry_byte jfs_entry_count jfs_entry_length
jfs_entry_size jfs_path_start jfs_path_byte jfs_mkdir jfs_rmdir jfs_kind
jfs_service_begin jfs_service_end
jloopnet_address jloopnet_bind jloopnet_close jloopnet_peer jloopnet_port
jloopnet_recv jloopnet_send jloopnet_socket jloopstream_accept jloopstream_bind
jloopstream_close jloopstream_connect jloopstream_create jloopstream_listen
jloopstream_peer jloopstream_port jloopstream_read jloopstream_write jnet_get
jnet_put jshell_input jshell_interactive jshell_output terminal_font user_enter
user_fp_save user_resume user_return aot_heap_info __stack_top jdraw_prepare
jdraw_end jdraw_rectangle jdraw_pointer jdraw_width jdraw_height jdraw_count_low
jdraw_count_high jdraw_clip jdraw_clip_value jdraw_begin jdraw_pixel
""".split())
# Some editions have combining marks in identifiers (which Python's \w omits).
ID = r'(?:[A-Za-z0-9_$]|[^\x00-\x7f])+'
LITERAL = re.compile(r"""//[^\n]*|/\*.*?\*/|"(?:\\.|[^"\\])*"|'(?:\\.|[^'\\])*'""", re.S)
DEFINITION = re.compile(r'^[ \t]*((?:'+ID+r'[ \t*]+)+)('+ID+r')\s*\([^();{}]*\)\s*\{', re.M)
RAW_CALL = re.compile(r'\b(ftp_control|network_init|network_poll)(?=\s*\()')


def candidate(path):
    return path.startswith(PLATFORM) and path.endswith(('.c', '.cpp', '.h'))


@lru_cache(maxsize=256)
def definitions(data):
    # Keep offsets, line boundaries and the surrounding C grammar intact.
    code = LITERAL.sub(lambda m: re.sub(r'[^\n]', ' ', m[0]), data.decode())
    return {m[2] for m in DEFINITION.finditer(code) if 'static' not in m[1].split()}


def implement(tree):
    headers = [p for p, data in tree.items() if candidate(p) and p.endswith('.h')
               and b' board_init\n' in data and b' java_entry\n' in data]
    if not headers:
        return
    if len(headers) != 1:
        raise ValueError('Ambiguous machine ABI header')
    header = headers[0]
    source = tree[header].decode()
    pairs = ALIAS.findall(source)
    names = dict(pairs)
    if len(names) != len(pairs) or len(set(names.values())) != len(pairs):
        raise ValueError('Ambiguous machine ABI names in '+header)
    local = {abi: name for name, abi in pairs}
    implemented = set()
    for path, data in list(tree.items()):
        if not candidate(path) or not path.endswith(('.c', '.cpp')):
            continue
        defined = sorted(definitions(data) & names.keys())
        implemented.update(names[name] for name in defined)
        text = data.decode()
        if RAW_CALL.search(text):
            # Only the platform board/user modules use these historical bare
            # calls. Do not change C embedded in strings by the AOT compiler.
            pieces = []
            start = 0
            for literal in LITERAL.finditer(text):
                pieces.append(RAW_CALL.sub(lambda m: local[m[1]],text[start:literal.start()]))
                pieces.append(literal[0])
                start = literal.end()
            pieces.append(RAW_CALL.sub(lambda m: local[m[1]],text[start:]))
            text = ''.join(pieces)
        exports = ['extern __typeof__('+name+') '+names[name]+' __attribute__((alias("'+name+'")));'
                   for name in defined if names[name] != name]
        if exports:
            if path.endswith('.cpp'):
                exports = ['extern "C" {'] + exports + ['}']
            text = text.rstrip()+'\n\n'+'\n'.join(exports)+'\n'
        tree[path] = text.encode()
    missing = set(local) - implemented
    if missing != (set(local) & IMPORTS):
        raise ValueError('Unclassified machine entries: '+str(sorted(missing ^ (set(local) & IMPORTS))))
    # Only foreign providers need a link name. This directive leaves the
    # identifier in the C token stream intact, including in installed headers.
    def import_name(match):
        name, abi = match.groups()
        if abi in missing and name != abi:
            return '#pragma redefine_extname '+name+' '+abi
        return ''
    tree[header] = re.sub(r'\n{3,}', '\n\n', ALIAS.sub(import_name,source)).encode()
