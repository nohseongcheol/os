"""Hosted edition C API. Preserve old names where they do not collide with libc."""

OPERATIONS = (('open','open'),('read','read'),('write','write'),('close','close'),
              ('seek','lseek'),('sync','fsync'),('remove','unlink'),('connect','connect'))
# Names visible when the installed header is combined with normal C/C++ headers.
RESERVED = set('open read write close creat lseek fsync unlink connect sync remove socket bind send recv listen accept select access link lockf flush dup fork exit return delete new switch break do if operator writev readv free stat chmod shutdown truncate raise readlink rewind ioctl fseek fread fwrite fclose fopen fflush sleep pause abs div time puts printf stdin stdout stderr FILE NULL'.split())


def entry_names(symbols):
    result = {}
    for role,standard in OPERATIONS:
        spelling = symbols[role]
        result[role] = symbols['api']+'_'+spelling if spelling in RESERVED else spelling
    return result


def header(symbols):
    names = entry_names(symbols)
    file, data, length = (symbols[k] for k in ('file','data','size'))
    path, mode = symbols['path'], symbols['mode']
    position, origin, address = (symbols[k] for k in ('position','mode','address'))
    sigs = {
        'open': ('int', 'const char *'+path+', int '+mode+', ...'),
        'read': ('ssize_t','int '+file+', void *'+data+', size_t '+length),
        'write': ('ssize_t','int '+file+', const void *'+data+', size_t '+length),
        'close': ('int','int '+file),
        'seek': ('off_t','int '+file+', off_t '+position+', int '+origin),
        'sync': ('int','int '+file),
        'remove': ('int','const char *'+path),
        'connect': ('int','int '+file+', const struct sockaddr *'+address+', socklen_t '+length),
    }
    lines = ['#pragma once','#include <unistd.h>','#include <fcntl.h>','#include <sys/stat.h>',
             '#include <sys/socket.h>','#include <pthread.h>','#include <stdarg.h>','']
    for role,standard in OPERATIONS:
        ret,params = sigs[role]
        # Include the ordinary C library before introducing block-scope names.
        # Parentheses bypass function-like macros, e.g. fortified libc overloads.
        lines.append('static inline '+ret+' '+names[role]+'('+params+') {')
        if role=='open':
            args,perm = symbols['arguments'],symbols['settings']
            lines.extend(['    if (('+mode+' & O_CREAT)',
                         '#ifdef O_TMPFILE','        || ('+mode+' & O_TMPFILE) == O_TMPFILE','#endif','    ) {',
                         '        va_list '+args+';', '        va_start('+args+', '+mode+');',
                         '        mode_t '+perm+' = va_arg('+args+', mode_t);','        va_end('+args+');',
                         '        return (open)('+path+', '+mode+', '+perm+');','    }',
                         '    return (open)('+path+', '+mode+');'])
        else:
            args = [p.split()[-1].lstrip('*') for p in params.split(',')]
            lines.append('    return ('+standard+')('+', '.join(args)+');')
        lines.extend(['}',''])
    return '\n'.join(lines)
