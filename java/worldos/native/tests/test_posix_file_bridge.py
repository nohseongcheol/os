"""Exercise both SDK spellings against the ARM64 bridge's byte-at-a-time JFS ABI."""
import json
from pathlib import Path
import re
import subprocess
import tempfile
import unittest

ROOT=Path(__file__).resolve().parents[2]
HARNESS=r'''
#include "HEADER"
#include <string.h>
static int error_number, cursor, reads, writes, expected_length;
static char transferred[64];
int *pk_errno_location(void) { return &error_number; }
int32_t jfs_path_start(int32_t n) { cursor=0; expected_length=n; return 0; }
int32_t jfs_path_byte(int32_t i,int32_t c) { if (i!=cursor++) return -22; transferred[i]=(char)c; return 0; }
int32_t jfs_open(int32_t flags) { return flags==2 && cursor==expected_length && !memcmp(transferred,"sample",6) ? 6 : -2; }
int32_t jfs_read(int32_t fd) { if(fd!=6) return -9; return reads++ ? 256 : 65; }
int32_t jfs_write(int32_t fd,int32_t c) { if(fd!=6) return -9; return writes++ ? -5 : (c==65 ? 1 : -22); }
int32_t jfs_close(int32_t fd) { return fd==6 ? 0 : -9; }
int32_t jfs_seek(int32_t fd,int32_t pos,int32_t origin) { return fd==6 && origin==1 ? pos : -9; }
int32_t jfs_unlink(void) { return 0; }
int32_t jfs_truncate(int32_t fd,int32_t size) { return fd==6 && size==3 ? 0 : -9; }
int32_t jfs_size(int32_t fd) { return fd==6 ? 3 : -9; }
#define CHECK(e) do { if (!(e)) return __LINE__; } while (0)
int main(void) {
    char buf[4]={0};
    CHECK(LOCAL_open(NULL,0)==-1 && error_number==14);
    CHECK(LOCAL_open("sample",2)==6 && pk_open("sample",2)==6);
    CHECK(LOCAL_read(6,buf,sizeof buf)==1 && buf[0]=='A' && pk_read(6,buf,1)==0);
    CHECK(LOCAL_write(6,"AB",2)==1 && pk_write(6,"A",1)==-1 && error_number==5);
    CHECK(LOCAL_read(6,NULL,0)==0 && pk_read(-1,NULL,0)==-1 && error_number==9);
    CHECK(LOCAL_seek(6,3,1)==3 && pk_lseek(6,20000,1)==-1 && error_number==22);
    CHECK(LOCAL_truncate(6,3)==0 && pk_ftruncate(6,-1)==-1 && error_number==22);
    CHECK(LOCAL_size(6)==3 && pk_size(-1)==-1 && error_number==9);
    CHECK(LOCAL_sync(6)==-1 && error_number==38);
    CHECK(LOCAL_remove("sample")==0 && LOCAL_close(6)==0 && pk_close(-1)==-1 && error_number==9);
    return 0;
}
'''


class FileBridgeTest(unittest.TestCase):
    def test_sdk_entries(self):
        roles={'open':'파일열기','read':'파일자료읽기','write':'파일자료쓰기','close':'파일닫기',
               'seek':'파일위치옮기기','truncate':'파일길이정하기','size':'파일크기','sync':'파일저장확정','remove':'파일이름지우기'}
        for name in ('KOR','FRA','JPN','USA','KEN/sw'):
            with self.subTest(edition=name), tempfile.TemporaryDirectory() as temp:
                folder=ROOT/'country'/name
                info=json.loads((folder/'native.json').read_bytes())
                root=folder/info['source']
                files=[root/p for p in info['owned_files'] if p.startswith('posix-kor/arm64-native/')]
                impl=next(p for p in files if p.suffix=='.c' and b'jfs_path_start' in p.read_bytes())
                first=re.search(r'^#include "([^"]+)"',impl.read_text(),re.M)[1]
                header=next(p for p in files if p.name==first)
                names={k:info['identifiers'].get(v,v) for k,v in roles.items()}
                code=re.sub(r'LOCAL_(\w+)',lambda m:names[m[1]],HARNESS).replace('HEADER',first)
                path=Path(temp)/'main.c';path.write_text(code)
                obj=Path(temp)/'bridge-test'
                subprocess.run(['clang','-std=c11','-Werror','-I',str(header.parent),str(impl),str(path),'-o',str(obj)],check=True)
                subprocess.run([str(obj)],check=True)


if __name__=='__main__': unittest.main()
