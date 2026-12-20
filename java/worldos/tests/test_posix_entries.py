"""Compile and exercise each distinct hosted edition interface on real files and sockets."""
from concurrent.futures import ThreadPoolExecutor
import json
from pathlib import Path
import re
import subprocess
import tempfile
ROOT = Path(__file__).resolve().parents[1]
PROGRAM = r'''
#define _GNU_SOURCE
#include <errno.h>
#include <string.h>
#include <stdio.h>
#include <sys/un.h>
#include "HEADER"
#define CHECK(e) do { if (!(e)) { perror(#e); return __LINE__; } } while (0)
int main(void) {
    umask(0);
    int (*create_file)(const char *,int,...) = &LOCAL_open;
    int fd=create_file("record", O_RDWR|O_CREAT|O_EXCL, 0640);
    struct stat meta;
    CHECK(fd>=0 && fstat(fd,&meta)==0 && (meta.st_mode&0777)==0640);
    CHECK(LOCAL_write(fd,"hello",5)==5 && LOCAL_sync(fd)==0);
    CHECK(LOCAL_seek(fd,-2,SEEK_END)==3);
    char data[8]={0};
    CHECK(LOCAL_read(fd,data,8)==2 && !strcmp(data,"lo") && LOCAL_read(fd,data,8)==0);
    CHECK(LOCAL_close(fd)==0 && LOCAL_close(fd)==-1 && errno==EBADF);
    fd=LOCAL_open("record",O_RDONLY);
    CHECK(fd>=0 && LOCAL_close(fd)==0 && LOCAL_remove("record")==0);
    CHECK(LOCAL_open("record",O_RDONLY)==-1 && errno==ENOENT);
#ifdef O_TMPFILE
    fd=LOCAL_open(".",O_TMPFILE|O_RDWR,0600);
    if (fd>=0) { CHECK(fstat(fd,&meta)==0 && (meta.st_mode&0777)==0600 && LOCAL_close(fd)==0); }
    else { CHECK(errno==EOPNOTSUPP || errno==EINVAL || errno==EISDIR); }
#endif
    int server=socket(AF_UNIX,SOCK_STREAM,0), client=socket(AF_UNIX,SOCK_STREAM,0);
    struct sockaddr_un address = {0};
    address.sun_family=AF_UNIX;
    strcpy(address.sun_path,"server");
    CHECK(server>=0 && client>=0);
    CHECK(bind(server,(struct sockaddr *)&address,sizeof(address))==0 && listen(server,1)==0);
    CHECK(LOCAL_connect(client,(struct sockaddr *)&address,sizeof(address))==0);
    int peer=accept(server,NULL,NULL);
    CHECK(peer>=0 && LOCAL_write(client,"!",1)==1 && LOCAL_read(peer,data,1)==1 && data[0]=='!');
    CHECK(LOCAL_close(peer)==0 && LOCAL_close(client)==0 && LOCAL_close(server)==0);
    return 0;
}
'''


def exercise(edition):
    root=ROOT/edition['path']
    names=edition['posix_identifiers']
    with tempfile.TemporaryDirectory(prefix='worldos-c-') as tmp:
        source=Path(tmp)/'exercise.c'
        data=re.sub(r'LOCAL_(\w+)',lambda m:names[m[1]],PROGRAM)
        source.write_text(data.replace('HEADER',str(root/edition['posix'])))
        subprocess.run(['clang','-std=c11','-Wall','-Werror',str(source),'-o','exercise'],cwd=tmp,check=True)
        subprocess.run(['./exercise'],cwd=tmp,check=True)
        source.write_text('#include <stdio.h>\n#include "'+str(root/edition['posix'])+'"\n')
        subprocess.run(['clang++','-x','c++','-std=c++11','-Werror','-fsyntax-only',str(source)],cwd=tmp,check=True)


if __name__ == '__main__':
    editions=json.loads((ROOT/'editions.json').read_bytes())
    distinct={}
    for edition in editions:
        distinct.setdefault((ROOT/edition['path']/edition['posix']).read_bytes(),edition)
    with ThreadPoolExecutor(max_workers=4) as pool:
        list(pool.map(exercise, distinct.values()))
    print(f'{len(distinct)} distinct C interfaces executed, C++ headers compiled, {len(editions)} editions')
