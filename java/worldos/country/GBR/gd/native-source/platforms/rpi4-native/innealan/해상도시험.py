#!/usr/bin/env python3
"""dearbh_dàta QEMU/VNC에서 sgàilean atharraich_am_meud·경계·uinneag gluais_VALUE·Swing·언어별 그리기를 검사한다."""
import ftplib
import hashlib
import io
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from PIL import Image
from deasg_seall import EXACT_VALUE
from gnìomhaich_àithne import tilg_freumh


def 해상도시험(leud, àirde, tomhas_slighe):
    with socket.socket() as 임시:
        임시.bind(('127.0.0.1', 0)); Àireamh_a_phuirt = 임시.getsockname()[1]
    atharraich_am_meud_SMS = '{}x{}'.format(leud, àirde)
    Pròiseas_VALUE = subprocess.Popen(['python3', str(tilg_freumh/'innealan/gnìomhaich_àithne.py'), '--desktop', '--network', '--port', '0',
        '--ftp-port', str(Àireamh_a_phuirt), '--resolution', atharraich_am_meud_SMS], stdout=subprocess.PIPE, stderr=subprocess.STDOUT, bufsize=0)
    roghnaichear_a916db4e = selectors.DefaultSelector(); roghnaichear_a916db4e.register(Pròiseas_VALUE.stdout, selectors.EVENT_READ)
    LOG_ràgh = bytearray(); cian_VALUE = None; tar_chur_VALUE = None

    def 기다리기(show_VALUE, ruith=0):
        ceann_ama = time.monotonic() + 60
        while show_VALUE not in LOG_ràgh[ruith:]:
            if time.monotonic() > ceann_ama or Pròiseas_VALUE.poll() is not None or b'HALTED' in LOG_ràgh or b'PANIC:' in LOG_ràgh:
                raise AssertionError(LOG_ràgh[ruith:].decode('utf-8', 'replace'))
            for tachartas, _ in roghnaichear_a916db4e.select(.1):
                dàta = tachartas.fileobj.read(65536)
                if dàta: LOG_ràgh.extend(dàta)
        return LOG_ràgh[ruith:].decode('utf-8', 'replace')

    def briog_putan(samhla, 눌림=True): cian_VALUE.sendall(struct.pack('>BBHI', 4, int(눌림), 0, samhla))

    def cuir_SMS(SMS):
        ruith = len(LOG_ràgh)
        for caractar_VALUE in SMS:
            samhla = 0xff0d if caractar_VALUE == '\n' else ord(caractar_VALUE) if ord(caractar_VALUE) < 256 else 0x1000000 | ord(caractar_VALUE)
            briog_putan(samhla); briog_putan(samhla, False)
        return ruith

    def slige(SMS): return 기다리기(b'\r\n__RESOLUTION_DONE__\r\n', cuir_SMS(SMS+'; echo __RESOLUTION_DONE__\n'))

    def 가리키기(가로, inghearach_suidhich, 눌림): cian_VALUE.sendall(struct.pack('>BBHH', 5, 눌림, 가로, inghearach_suidhich))

    def briog_VALUE(가로, inghearach_suidhich): 가리키기(가로, inghearach_suidhich, 1); 가리키기(가로, inghearach_suidhich, 0)

    def bitmap_IMAGE():
        # 비증분 요청의 모든 사각형을 합친다. 각 화소의 stride도 dearbh_dàta 너비를 쓴다.
        cian_VALUE.sendall(struct.pack('>BBHHHH', 3, 0, 0, 0, leud, àirde))
        tarraing_VALUE = Image.new('RGB', (leud, àirde)); raon_VALUE_9285603e = 0
        while True:
            clò = EXACT_VALUE(cian_VALUE, 1)[0]
            if clò == 2: continue
            if clò == 3:
                faid_VALUE = struct.unpack('>I', EXACT_VALUE(cian_VALUE, 7)[3:])[0]; EXACT_VALUE(cian_VALUE, faid_VALUE); continue
            assert clò == 0, clò
            nì_COUNT = struct.unpack('>H', EXACT_VALUE(cian_VALUE, 3)[1:])[0]
            for _ in range(nì_COUNT):
                가로, inghearach_suidhich, 폭, faid_VALUE, còdachadh_VALUE = struct.unpack('>HHHHi', EXACT_VALUE(cian_VALUE, 12))
                assert còdachadh_VALUE == 0 and 가로+폭 <= leud and inghearach_suidhich+faid_VALUE <= àirde
                tarraing_VALUE.paste(Image.frombytes('RGB', (폭, faid_VALUE), EXACT_VALUE(cian_VALUE, 폭*faid_VALUE*4), 'raw', 'BGRX'), (가로, inghearach_suidhich))
                raon_VALUE_9285603e += 폭*faid_VALUE
            if raon_VALUE_9285603e:
                assert raon_VALUE_9285603e == leud*àirde, raon_VALUE_9285603e
                return tarraing_VALUE

    def seic_pel(co_chomharra, dath):
        ceann_ama = time.monotonic()+10
        while True:
            tarraing_VALUE = bitmap_IMAGE()
            if tarraing_VALUE.getpixel(co_chomharra) == dath: return tarraing_VALUE
            if time.monotonic() > ceann_ama: raise AssertionError((co_chomharra, tarraing_VALUE.getpixel(co_chomharra), dath))

    def luchdaich_suas_faidhlichean(Ainm, dàta): tar_chur_VALUE.storbinary('STOR '+Ainm, io.BytesIO(dàta))

    try:
        기다리기(b'TERMINAL READY')
        assert ('FRAMEBUFFER PASS '+atharraich_am_meud_SMS+' RGB32').encode() in LOG_ràgh
        print('BOOT:', atharraich_am_meud_SMS, flush=True)
        원격번호 = int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)', LOG_ràgh).group(1))
        cian_VALUE = socket.create_connection(('127.0.0.1', 원격번호), timeout=20)
        assert EXACT_VALUE(cian_VALUE, 12) == b'RFB 003.008\n'; cian_VALUE.sendall(b'RFB 003.008\n')
        assert 1 in EXACT_VALUE(cian_VALUE, EXACT_VALUE(cian_VALUE, 1)[0]); cian_VALUE.sendall(b'\x01')
        assert EXACT_VALUE(cian_VALUE, 4) == b'\0'*4; cian_VALUE.sendall(b'\x01')
        초기 = EXACT_VALUE(cian_VALUE, 24); assert struct.unpack('>HH', 초기[:4]) == (leud, àirde)
        EXACT_VALUE(cian_VALUE, struct.unpack('>I', 초기[20:])[0])
        cian_VALUE.sendall(b'\0\0\0\0'+struct.pack('>BBBBHHHBBB3x', 32, 24, 0, 1, 255, 255, 255, 16, 8, 0))
        cian_VALUE.sendall(struct.pack('>BBHi', 2, 0, 1, 0))
        seic_pel((leud-1, àirde-1), (24, 32, 48))
        # sgàilean RIGHT 아래까지 이동한다. 이전 640×480 경계 밖에서 X를 누른다.
        가리키기(40, 60, 1); 가리키기(leud-568+28, àirde-360+12, 1); 가리키기(leud-568+28, àirde-360+12, 0)
        seic_pel((leud-568, àirde-360), (32, 80, 144))
        ruith = len(LOG_ràgh); briog_VALUE(leud-20, àirde-345); 기다리기(b'TERMINAL FOCUS 1', ruith)
        seic_pel((leud-568, àirde-360), (24, 32, 48))
        ruith = len(LOG_ràgh); briog_VALUE(80, 16); 기다리기(b'TERMINAL FOCUS 1', ruith)
        slige('ftpd start')
        tar_chur_VALUE = ftplib.FTP(); tar_chur_VALUE.encoding = 'utf-8'; tar_chur_VALUE.connect('127.0.0.1', Àireamh_a_phuirt, timeout=20); tar_chur_VALUE.login()
        # C 경계 검사는 32비트 unsigned Àicheil CONVERT_VALUE·cliop 밖·빈 사각형을 포함한다.
        tùs = '''#include <화면규약.h>
#include <파일규약.h>
int main(void) {
    unsigned leud=화면너비(), àirde=화면높이();
    if(leud!=WIDTH || àirde!=HEIGHT) return 1;
    if(네모그리기(leud,àirde,0,0,0)) return 2;
    if(네모그리기(leud,àirde-1,1,1,0)!=-22) return 3;
    if(네모그리기(leud-1,àirde,1,1,0)!=-22) return 4;
    if(네모그리기(-1,0,1,1,0)!=-22) return 5;
    if(네모그리기(0,0,-1,1,0)!=-22) return 6;
    if(네모그리기(leud-1,àirde-1,1,1,0x332211)) return 7;
    sgrìobh_faidhle_dàta(1,"C RESOLUTION PASS\\n",18);
    그림기다리기(); return 0;
}
'''.replace('WIDTH', str(leud)).replace('HEIGHT', str(àirde))
        luchdaich_suas_faidhlichean('화면시험.c', tùs.encode())
        assert 'exit 0' in slige('cc /화면시험.c -o /화면시험')
        기다리기(b'C RESOLUTION PASS', cuir_SMS('run /화면시험\n'))
        seic_pel((leud-1, àirde-1), (17, 34, 51))
        기다리기(b'jkoros-native> ', cuir_SMS('q'))
        tùs = '''from 한국어 import 화면크기, 네모그리기, 그림기다리기, às_chur, siostam_mearachd
leud, àirde = 화면크기()
assert (leud, àirde) == (WIDTH, HEIGHT)
try:
    네모그리기(leud, àirde-1, 1, 1, 0)
    raise AssertionError("boundary")
except siostam_mearachd as Mearachd:
    assert Mearachd.INDEX == 22
네모그리기(leud-1, àirde-1, 1, 1, 0x665544)
às_chur("PYTHON RESOLUTION PASS")
그림기다리기()
'''.replace('WIDTH', str(leud)).replace('HEIGHT', str(àirde))
        luchdaich_suas_faidhlichean('화면시험.py', tùs.encode())
        기다리기(b'PYTHON RESOLUTION PASS', cuir_SMS('python /화면시험.py\n'))
        seic_pel((leud-1, àirde-1), (68, 85, 102))
        기다리기(b'jkoros-native> ', cuir_SMS('q'))
        tùs = '''import 한국어.자체.*;
public class 해상도시험 {
    public static void main(String[] Argamaidean) {
        int leud=sgàilean.leud(), àirde=sgàilean.àirde();
        if (leud!=WIDTH || àirde!=HEIGHT) throw new 상태예외("atharraich_am_meud");
        try { sgàilean.dronn_uileannag(leud,àirde-1,1,1,0); throw new 상태예외("cliop"); }
        catch (잘못된인수예외 Mearachd) { }
        sgàilean.지우기(0x302018);
        sgàilean.dronn_uileannag(leud-1,àirde-1,1,1,0x998877);
        System.out.println("JAVA RESOLUTION PASS");
        sgàilean.기다리기();
    }
}
'''.replace('WIDTH', str(leud)).replace('HEIGHT', str(àirde))
        # 예외 처리는 òstair javac 결과를 자체 JVM에 올려 검사한다.
        경계원문 = tomhas_slighe/'해상도경계시험.java'
        경계원문.write_text(tùs.replace('class 해상도시험', 'class 해상도경계시험'))
        subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-cp', str(tilg_freumh/'dist/jkoros-native-korean.jar'), '-d', str(tomhas_slighe), str(경계원문)])
        luchdaich_suas_faidhlichean('해상도경계시험.class', (tomhas_slighe/'해상도경계시험.class').read_bytes())
        기다리기(b'JAVA RESOLUTION PASS', cuir_SMS('java 해상도경계시험\n'))
        seic_pel((leud-1, àirde-1), (119, 136, 153))
        기다리기(b'jkoros-native> ', cuir_SMS('q'))
        # 게스트 javac의 taic_VALUE 문법으로 atharraich_am_meud ceist_VALUE·지우기·다섯 Argamaidean 그리기를 컴파일한다.
        tùs = '''public class 해상도시험 {
    public static void main(String[] Argamaidean) {
        int leud=한국어.자체.sgàilean.leud();
        int àirde=한국어.자체.sgàilean.àirde();
        if (leud!=WIDTH || àirde!=HEIGHT) return;
        한국어.자체.sgàilean.지우기(3153944);
        한국어.자체.sgàilean.dronn_uileannag(leud-1,àirde-1,1,1,10061943);
        한국어.자체.às_chur.sgrìobh_loidhne("JAVA RESOLUTION PASS");
        한국어.자체.sgàilean.기다리기();
    }
}
'''.replace('WIDTH', str(leud)).replace('HEIGHT', str(àirde))
        luchdaich_suas_faidhlichean('해상도시험.java', tùs.encode())
        tomhas = slige('javac 해상도시험.java'); assert 'exit 0' in tomhas, tomhas
        기다리기(b'JAVA RESOLUTION PASS', cuir_SMS('java 해상도시험\n'))
        seic_pel((leud-1, àirde-1), (119, 136, 153))
        기다리기(b'jkoros-native> ', cuir_SMS('q'))
        luchdaich_suas_faidhlichean('스윙시험.class', (tomhas_slighe/'스윙시험.class').read_bytes())
        기다리기(b'SWING READY', cuir_SMS('java 스윙시험\n'))
        가로, inghearach_suidhich = (leud-400)//2, (àirde-280)//2
        tarraing_VALUE = seic_pel((가로, inghearach_suidhich), (32, 80, 144))
        tarraing_VALUE.save(str(tomhas_slighe/(atharraich_am_meud_SMS+'.png')))
        ruith = len(LOG_ràgh); briog_VALUE(가로+80, inghearach_suidhich+155)
        기다리기('SWING CLICK Ainm'.encode(), ruith)
        ruith = len(LOG_ràgh); briog_VALUE(가로+385, inghearach_suidhich+15); 기다리기(b'jkoros-native> ', ruith)
        assert 'AFTER_RESOLUTION' in slige('echo AFTER_RESOLUTION')
        print('PASS:', atharraich_am_meud_SMS, 'RGB32, VNC, terminal drag/close, C/Python/Java bounds, centered Swing callbacks', flush=True)
    finally:
        if tar_chur_VALUE: tar_chur_VALUE.close()
        if cian_VALUE: cian_VALUE.close()
        if Pròiseas_VALUE.poll() is None:
            Pròiseas_VALUE.terminate()
            try: Pròiseas_VALUE.wait(timeout=8)
            except subprocess.TimeoutExpired: Pròiseas_VALUE.kill(); Pròiseas_VALUE.wait()
        roghnaichear_a916db4e.close(); Pròiseas_VALUE.stdout.close()
        (tomhas_slighe/(atharraich_am_meud_SMS+'.log')).write_bytes(LOG_ràgh)


def ruith():
    tomhas_slighe = tilg_freumh/'build/verification/resolution'; tomhas_slighe.mkdir(parents=True, exist_ok=True)
    LOG_ràgh = {'passed': False, 'kernel_sha256': hashlib.sha256((tilg_freumh/'build/kernel8.img').read_bytes()).hexdigest(), 'resolutions': []}
    try:
        for mì_dhligheach_VALUE in ('0x0', '639x480', '1920x1081', '1921x1080', '1920*1080'):
            tomhas = subprocess.run(['python3', str(tilg_freumh/'innealan/gnìomhaich_àithne.py'), '--resolution', mì_dhligheach_VALUE], stdout=subprocess.PIPE, stderr=subprocess.PIPE)
            assert tomhas.returncode == 2 and b'--resolution' in tomhas.stderr
        subprocess.check_call(['javac', '--release', '8', '-encoding', 'UTF-8', '-d', str(tomhas_slighe), str(tilg_freumh/'시험/Java/스윙시험.java')])
        for leud, àirde in ((1920,1080), (1280,720), (640,480)):
            해상도시험(leud, àirde, tomhas_slighe); LOG_ràgh['resolutions'].append([leud, àirde])
        LOG_ràgh.update(passed=True, linux_loaded=False, physical_board_tested=False,
            checks=['RFB actual geometry and full-frame RGB32 pixels', 'terminal drag and close at bottom right',
                    'guest cc/javac and Python: Korean size API, last pixel, rejected out-of-bounds drawing',
                    'Swing centered placement, button callback and X', 'desktop and FTP networking together', 'invalid CLI sizes rejected'])
    finally:
        (tomhas_slighe/'report.json').write_text(json.dumps(LOG_ràgh, ensure_ascii=False, indent=2)+'\n')


if __name__ == '__main__': ruith()
