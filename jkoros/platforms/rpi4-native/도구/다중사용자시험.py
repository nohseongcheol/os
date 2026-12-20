#!/usr/bin/env python3
"""개인 암호를 바꾸지 않고 VFS 권한과 실제 4개 OpenSSH 접속을 시험한다."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import secrets
import socket
import subprocess
import tempfile
import threading
import time
from 원격설정 import 준비, 계정목록
from 실행 import 기준, 명령
from 통신다리 import 통신다리
from COSL배포 import 목적이름, 라이브러리


def 단위시험(임시):
    기본 = {'user': 'user', 'ssh_password': 'test', 'users': [{'user': 'alice', 'ssh_password': '한글'}]}
    assert len(계정목록(기본)) == 2
    for 추가 in [[{'user': 'user', 'ssh_password': 'x'}], [{'user': '../escape', 'ssh_password': 'x'}],
                 [{'user': 'root', 'ssh_password': 'x'}], [{'user': 'alice', 'ssh_password': 1}],
                 [{'user': 'alice', 'ssh_password': '한' * 86}], [{}] * 8, 'bad']:
        try: 계정목록(dict(기본, users=추가))
        except SystemExit: pass
        else: raise AssertionError('잘못된 추가 계정을 허용함')
    # 실제 Java VFS를 호스트 JVM에서 실행한다. 기계 I/O만 대체한다.
    자바 = 임시 / 'vfs'; 자바.mkdir()
    (자바 / '기억파일.java').write_text((기준 / '원문/기억파일.java').read_text())
    (자바 / '검사.java').write_text('''
class 다중사용자 { static int 사용자, 세션, 홈길이; static int[] 홈=new int[64]; }
class 단말 { static void 문자(int x){} static void 쓰기(String s){} static void 수(int x){} }
class 보드 { static void 직렬쓰기(int x){} }
public class 검사 {
 static void 확인(boolean x){if(!x)throw new AssertionError();}
 static void 경로(String s){확인(기억파일.경로시작(s.length())==0);for(int i=0;i<s.length();i++)기억파일.경로바이트(i,s.charAt(i));}
 static void 사용자(int u,int session,String home){다중사용자.사용자=u;다중사용자.세션=session;다중사용자.홈길이=home.length();for(int i=0;i<home.length();i++)다중사용자.홈[i]=home.charAt(i);기억파일.현재길이=0;}
 static int 생성(String s){경로(s);return 기억파일.열기(578);}
 public static void main(String[] args){
  int fd=생성("/shared");확인(fd>=3);기억파일.쓰기(fd,83);기억파일.닫기(fd);기억파일.공개준비();
  경로("/home");확인(기억파일.폴더만들기()==0);
  경로("/home/alice");확인(기억파일.폴더만들기()==0);
  경로("/home/bob");확인(기억파일.폴더만들기()==0);
  fd=생성("/admin-private");확인(fd>=3);기억파일.닫기(fd);
  경로("/admin-private");확인(기억파일.공개설정(true)==0);확인(기억파일.공개설정(false)==0);
  사용자(2,4,"home/alice");fd=생성("/home/alice/note");확인(fd>=3);확인(기억파일.쓰기(fd,65)==1);
  사용자(3,5,"home/bob");확인(기억파일.읽기(fd)==-9);확인(기억파일.닫기(fd)==-9);
  경로("/shared");확인(기억파일.공개설정(true)==-13);
  경로("/home/alice/note");확인(기억파일.열기(0)==-13);
  경로("/home/bob/../alice/note");확인(기억파일.열기(0)==-13);
  경로("/home/alice-other/note");확인(기억파일.열기(0)==-13);
  경로("/shared");int shared=기억파일.열기(0);확인(shared>=3);확인(기억파일.읽기(shared)==83);기억파일.닫기(shared);
  확인(생성("/shared")==-13);경로("/admin-private");확인(기억파일.열기(0)<0);
  사용자(2,4,"home/alice");확인(기억파일.옮기기(fd,0,0)==0);확인(기억파일.읽기(fd)==65);
  경로("/home/bob/stolen");확인(기억파일.이름바꾸기(기억파일.대상[fd-3])==-13);
  경로("/home/alice");확인(기억파일.폴더지우기()==-13);
  경로("/home/alice/note");기억파일.봉사시작();경로("/home/alice/note");확인(기억파일.열기(0)==-13);
  경로("/admin-private");확인(기억파일.열기(0)<0);확인(생성("/shared")==-13);
  경로("/shared");확인(기억파일.지우기()==-13);확인(생성("/admin-private")==-13);
  int upload=생성("/ftp-upload");확인(upload>=3);기억파일.닫기(upload);기억파일.봉사끝();
  확인(다중사용자.사용자==2);확인(기억파일.정규화()==0);확인(기억파일.찾기()>=0);
  경로("/ftp-upload");확인(기억파일.열기(0)<0);
  기억파일.세션닫기(4);확인(기억파일.읽기(fd)==-9);
  System.out.println("VFS multiuser PASS");
 }
}
''', encoding='utf-8')
    subprocess.run(['javac', '-encoding', 'UTF-8', '-d', str(자바), str(자바/'기억파일.java'), str(자바/'검사.java')], check=True)
    subprocess.run(['java', '-cp', str(자바), '검사'], check=True)


def 시험커널(임시, 설정):
    설정터 = 임시 / 'build/remote'; 설정터.mkdir(parents=True)
    파일 = 설정터 / 'access.json'; 파일.write_text(json.dumps(설정)); 파일.chmod(0o600)
    준비(임시)
    비트 = json.loads((기준/'build/remote/libassh-build.json').read_text())['flags']
    목적들 = []
    with (임시/'build.log').open('wb') as 기록:
        def 실행(인수): subprocess.run(list(map(str, 인수)), cwd=str(기준), stdout=기록, stderr=subprocess.STDOUT, check=True)
        for 원본 in sorted((기준/'원격').glob('*.c')):
            목적 = 임시 / (원본.stem + '.o')
            실행([os.environ.get('ARM64_CC','clang')] + 비트 + ['-std=c11','-DNDEBUG','-ffunction-sections','-fdata-sections',
                 '-I',설정터,'-I',기준/'원격','-I',기준/'vendor/libassh/src','-I',기준/'vendor/bearssl/inc',
                 '-I',기준/'vendor/bearssl/src','-isystem','/usr/include/newlib','-c',원본,'-o',목적])
            목적들.append(목적)
        묶음 = 임시/'libremote.a'
        실행([os.environ.get('ARM64_AR','aarch64-linux-gnu-ar'),'rcs',묶음] + 목적들)
        실행([os.environ.get('ARM64_LD','aarch64-linux-gnu-ld'),'--gc-sections','-T',기준/'부팅/배치.ld','-o',임시/'kernel.elf'] +
             [기준/'build'/(이름+'.o') for 이름 in 목적이름] + ['--start-group'] +
             [묶음 if 경로=='remote/libremote.a' else 기준/'build'/경로 for 경로 in 라이브러리] + ['--end-group'])
        실행([os.environ.get('ARM64_OBJCOPY','aarch64-linux-gnu-objcopy'),'-O','binary',임시/'kernel.elf',임시/'kernel8.img'])
    return 임시/'kernel8.img'


def 접속시험(임시, 커널, 설정, 보고):
    def 빈포트():
        with socket.socket() as 연결: 연결.bind(('127.0.0.5',0)); return 연결.getsockname()[1]
    포트 = 빈포트()
    도우미 = 임시/'askpass'; 도우미.write_text('#!/usr/bin/python3\nimport os\nprint(os.environ["JKOROS_TEST_PASSWORD"])\n'); 도우미.chmod(0o700)
    with 통신다리(빈포트(), ['tcp:{}:22'.format(포트)], 호스트주소='127.0.0.5') as 다리:
        인수 = 명령(); 인수[인수.index('-kernel')+1] = str(커널)
        과정 = subprocess.Popen(인수+['-display','none','-monitor','none','-serial','stdio']+다리.전달인수(),
                            stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
        기록 = bytearray(); 접속들 = []
        def 수집(출처, 대상):
            while True:
                자료 = 출처.read(4096)
                if not 자료: return
                대상.extend(자료)
        threading.Thread(target=수집,args=(과정.stdout,기록),daemon=True).start()
        def 기다림(자료, 말, 처음=0, 제한=40):
            끝 = time.monotonic()+제한
            while 말 not in 자료[처음:]:
                if time.monotonic()>끝 or 과정.poll() is not None: raise AssertionError('Missing '+repr(말)+' '+repr(bytes(자료[처음:])[-2000:]))
                time.sleep(.01)
        def 셸인수(이름):
            return ['ssh','-T','-p',str(포트),'-o','StrictHostKeyChecking=no','-o','UserKnownHostsFile='+str(임시/'known_hosts'),
                    '-o','PreferredAuthentications=password','-o','PubkeyAuthentication=no','-o','NumberOfPasswordPrompts=1',
                    '-o','ConnectTimeout=5',이름+'@127.0.0.5']
        암호들 = {계정['user']:계정['ssh_password'] for 계정 in 계정목록(설정)}
        def 환경(암호): return dict(os.environ,DISPLAY=':999',SSH_ASKPASS=str(도우미),SSH_ASKPASS_REQUIRE='force',JKOROS_TEST_PASSWORD=암호)
        def 접속(이름):
            오류 = (임시/('ssh-'+str(len(접속들))+'.log')).open('wb')
            실행 = subprocess.Popen(셸인수(이름),stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=오류,env=환경(암호들[이름]),start_new_session=True,bufsize=0)
            자료=bytearray();threading.Thread(target=수집,args=(실행.stdout,자료),daemon=True).start()
            항목=(실행,자료,오류);접속들.append(항목);기다림(자료,b'private native session');기다림(자료,b'jkoros-native> ')
            return 항목
        순서 = [0]
        def 명령하기(항목, 말):
            실행, 자료, _ = 항목; 처음=len(자료); 순서[0]+=1; 표시='DONE_MULTIUSER_'+str(순서[0])
            실행.stdin.write((말+'\recho '+표시+'\r').encode('utf-8'));실행.stdin.flush()
            기다림(자료, ('\r\n'+표시+'\r\n').encode(), 처음)
            return bytes(자료[처음:])
        def 로컬(말):
            처음=len(기록);과정.stdin.write((말+'\n').encode());과정.stdin.flush();기다림(기록,b'jkoros-native> ',처음);return bytes(기록[처음:])
        try:
            기다림(기록,b'jkoros-native> ')
            거절=subprocess.run(셸인수('alice')+['echo FORBIDDEN'],env=환경('wrong-password'),stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.PIPE,start_new_session=True,timeout=20)
            assert 거절.returncode!=0 and b'Permission denied' in 거절.stderr
            보고['checks'].append('SSH wrong password rejected')
            앨리스=접속('alice'); 밥=접속('bob'); 기본=접속('user'); 앨리스둘=접속('alice')
            assert b'uid=2(alice)' in 명령하기(앨리스,'id; pwd; echo $HOME')
            assert b'\r\n/home/bob\r\n' in 명령하기(밥,'pwd')
            for 항목, 표식 in [(앨리스,'ALICE_PRIVATE'),(밥,'BOB_PRIVATE')]:
                명령하기(항목,'echo '+표식+' > note.txt')
                assert ('\r\n'+표식+'\r\n').encode() in 명령하기(항목,'cat note.txt')
            보고['checks'].append('Four simultaneous SSH shells, account IDs and private homes')
            print('PASS: four SSH connections / accounts / homes', flush=True)
            for 말 in ['cat /home/alice/note.txt','cat /home/bob/../alice/note.txt','cat /home/alice-other/note.txt',
                        'echo STOLEN > /home/alice/note.txt','rm /home/alice/note.txt','mv note.txt /home/alice/stolen',
                        'echo CHANGED > /example/java/출력예제.java','poweroff','sshd stop','gui','dns 1.1.1.1','publish /example/java/출력예제.java']:
                응답=명령하기(밥,말)
                assert '오류 -13'.encode() in 응답 or ('dns' in 말 and '실패'.encode() in 응답), (말,응답)
                assert b'\r\nALICE_PRIVATE\r\n' not in 응답
            assert b'\r\nALICE_PRIVATE\r\n' in 명령하기(앨리스,'cat note.txt')
            보고['checks'].append('Cross-user read/write/delete/rename, traversal, shared-file overwrite and admin operations rejected')
            print('PASS: cross-user and administrator permissions', flush=True)
            응답=명령하기(밥,"python -c 'import jkoros; print(jkoros.read(\"/home/alice/note.txt\"))'")
            assert b'\r\nALICE_PRIVATE\r\n' not in 응답 and b'OSError' in 응답, 응답
            응답=명령하기(앨리스,'cp /example/java/출력예제.java 출력예제.java; javac 출력예제.java; java 출력예제')
            assert 'JAVA 출력: 안녕하세요'.encode() in 응답, 응답
            보고['checks'].append('EL0 Python cannot read another home; Java source copied/compiled/executed in own home')
            명령하기(앨리스,'export PRIVATE_VAR=ALICE_VALUE; mkdir work; cd work')
            assert b'ALICE_VALUE' not in 명령하기(앨리스둘,'echo $PRIVATE_VAR; pwd; history')
            assert b'ALICE_VALUE' not in 명령하기(밥,'echo $PRIVATE_VAR; pwd; history')
            처음=len(앨리스[1]);앨리스[0].stdin.write(b'echo PARTIAL_');앨리스[0].stdin.flush();time.sleep(.15)
            assert b'BOB_ALIVE' in 명령하기(밥,'echo BOB_ALIVE')
            앨리스[0].stdin.write(b'ALICE\r');앨리스[0].stdin.flush();기다림(앨리스[1],b'\r\nPARTIAL_ALICE\r\n',처음)
            assert b'ALICE_PRIVATE' not in 밥[1] and b'BOB_PRIVATE' not in 앨리스[1]
            assert b'ALICE_PRIVATE' not in 기록 and b'BOB_PRIVATE' not in 기록
            보고['checks'].append('CWD/environment/history/partial command and output separated, including local UART')
            print('PASS: independent shell state and output', flush=True)
            로컬('echo ADMIN_PRIVATE > /admin-private.txt')
            assert b'\r\nADMIN_PRIVATE\r\n' not in 명령하기(앨리스,'cat /admin-private.txt')
            assert b'admin-private.txt' not in 명령하기(밥,'ls /')
            로컬('publish /admin-private.txt')
            assert b'\r\nADMIN_PRIVATE\r\n' in 명령하기(밥,'cat /admin-private.txt')
            로컬('unpublish /admin-private.txt')
            assert b'\r\nADMIN_PRIVATE\r\n' not in 명령하기(밥,'cat /admin-private.txt')
            assert b'LOCAL_ALIVE' in 로컬('echo LOCAL_ALIVE')
            보고['checks'].append('Local administrator files private, local shell remains usable')
            # Free one slot, then use a fresh exec session; files survive, shell variables do not.
            앨리스둘[0].stdin.write(b'\x04');앨리스둘[0].stdin.flush();앨리스둘[0].wait(timeout=15);time.sleep(.3)
            결과=subprocess.run(셸인수('alice')+['cat note.txt; echo $PRIVATE_VAR; missing_multiuser_command'],env=환경(암호들['alice']),stdin=subprocess.DEVNULL,stdout=subprocess.PIPE,stderr=subprocess.PIPE,start_new_session=True,timeout=30)
            assert 결과.returncode==127 and b'ALICE_PRIVATE' in 결과.stdout and b'ALICE_VALUE' not in 결과.stdout,(결과.returncode,결과.stdout,결과.stderr)
            보고['checks'].append('Disconnect/reconnect resets shell state, preserves user files and sends exit status')
            과정.stdin.write(b'poweroff\n');과정.stdin.flush();과정.wait(timeout=15);assert 과정.returncode==0
        finally:
            for 실행,자료,오류 in 접속들:
                if 실행.poll() is None: 실행.terminate()
                try: 실행.wait(timeout=5)
                except subprocess.TimeoutExpired: 실행.kill();실행.wait()
                오류.close()
            if 과정.poll() is None: 과정.terminate();과정.wait(timeout=10)
            (기준/'build/verification/multiuser/serial.log').write_bytes(기록)


def 시작():
    해석기=argparse.ArgumentParser(description=__doc__);해석기.add_argument('--unit',action='store_true');인수=해석기.parse_args()
    출력=기준/'build/verification/multiuser';출력.mkdir(parents=True,exist_ok=True)
    개인=기준/'build/remote/access.json';원본=개인.read_bytes() if 개인.exists() else None
    보고={'passed':False,'physical_board_tested':False,'linux_loaded':False,'checks':[]}
    try:
        with tempfile.TemporaryDirectory(prefix='jkoros-multiuser-') as 경로:
            임시=Path(경로);단위시험(임시);보고['checks'].append('Configuration validation and Java VFS permissions/descriptor/FTP context tests')
            if not 인수.unit:
                설정={'user':'user','ssh_password':secrets.token_urlsafe(24),'vnc_password':'testvnc1',
                    'users':[{'user':이름,'ssh_password':secrets.token_urlsafe(24)} for 이름 in ['alice','bob']]}
                커널=시험커널(임시,설정);보고['kernel_sha256']=hashlib.sha256(커널.read_bytes()).hexdigest()
                접속시험(임시,커널,설정,보고)
            보고['passed']=True
    finally:
        보고['personal_settings_unchanged']=(개인.read_bytes() if 개인.exists() else None)==원본
        assert 보고['personal_settings_unchanged']
        (출력/('unit-report.json' if 인수.unit else 'report.json')).write_text(json.dumps(보고,ensure_ascii=False,indent=2)+'\n')
    print(json.dumps(보고,ensure_ascii=False,indent=2))


if __name__=='__main__': 시작()
