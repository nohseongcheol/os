#!/usr/bin/env python3
"""RFB 화면은 QEMU에서, açar_baha 입력은 자체 ýadro_baha UART로 전달한다. localhost 전용, 단일 dolandyryş_baha 클라이언트.
RFB 3.8: https://www.rfc-editor.org/rfc/rfc6143.html
"""
import argparse
from contextlib import ExitStack
from pathlib import Path
import signal
import socket
import struct
import subprocess
import sys
import tempfile
import threading
import time
from ýerine_ýetir_buýruk import buýruk
from local_input import create


def 정확한값(소켓, Ululyk):
    maglumat = bytearray()
    while len(maglumat) < Ululyk:
        조각 = 소켓.recv(Ululyk - len(maglumat))
        if not 조각: raise EOFError()
        maglumat.extend(조각)
    return bytes(maglumat)


class klawiatura:
    def __init__(자신, iber, 입력방식알림=None):
        자신.바이트전송 = iber; 자신.modifisirleme_düwmesi = set(); 자신.çalşyk_buferi_baha = b''
        자신.한글조합기 = create(iber, Path(__file__).resolve().parents[1]); 자신.한글여부 = False; 자신.calşyr_açar = set()
        자신.유니코드입력 = None
        자신.입력방식알림 = 입력방식알림
        if 입력방식알림: 입력방식알림(False)

    def iber(자신, maglumat):
        자신.한글조합기.조합확정()
        자신.바이트전송(maglumat)

    def calşyr_reje(자신):
        자신.한글조합기.조합확정(); 자신.한글여부 = not 자신.한글여부
        if 자신.입력방식알림: 자신.입력방식알림(자신.한글여부)

    def 누름값(자신, 누르는중, açar_nyşan):
        if açar_nyşan in (0xffe1, 0xffe2, 0xffe3, 0xffe4, 0xffe9, 0xffea, 0xfe03, 0xff7e):
            if 누르는중: 자신.modifisirleme_düwmesi.add(açar_nyşan)
            else: 자신.modifisirleme_düwmesi.discard(açar_nyşan)
            return
        if not 누르는중:
            자신.calşyr_açar.discard(açar_nyşan)
            return
        CTRL = bool(자신.modifisirleme_düwmesi & {0xffe3, 0xffe4})
        SHIFT_klawişasy = bool(자신.modifisirleme_düwmesi & {0xffe1, 0xffe2})
        if CTRL and SHIFT_klawişasy and açar_nyşan in (ord('u'),ord('U')):
            자신.한글조합기.조합확정(); 자신.유니코드입력 = ''; return
        if 자신.유니코드입력 is not None:
            if açar_nyşan in (32,0xff0d):
                try:
                    baha=int(자신.유니코드입력,16)
                    if 32<=baha<=0x10ffff and not 0xd800<=baha<=0xdfff: 자신.iber(chr(baha).encode('utf-8'))
                except ValueError: pass
                자신.유니코드입력=None
            elif açar_nyşan==0xff1b: 자신.유니코드입력=None
            elif açar_nyşan==0xff08: 자신.유니코드입력=자신.유니코드입력[:-1]
            elif açar_nyşan<128 and chr(açar_nyşan) in '0123456789abcdefABCDEF' and len(자신.유니코드입력)<6: 자신.유니코드입력+=chr(açar_nyşan)
            return
        if açar_nyşan in (0xff31,0xffc6) or açar_nyşan==32 and SHIFT_klawişasy and not CTRL:
            if açar_nyşan not in 자신.calşyr_açar: 자신.calşyr_reje()
            자신.calşyr_açar.add(açar_nyşan)
            return
        if açar_nyşan==0xff08 and 자신.한글여부 and not CTRL and 자신.한글조합기.앞글자지우기(): return
        if CTRL and SHIFT_klawişasy and açar_nyşan in (ord('t'),ord('T')):
            자신.iber(bytes([30,2,1,0,0,0,0])); return
        if açar_nyşan==0xffc3: 자신.iber(bytes([30,2,2,0,0,0,0])); return
        if açar_nyşan==0xffc9: 자신.iber(bytes([30,2,3,0,0,0,0])); return
        if CTRL and SHIFT_klawişasy and açar_nyşan in (ord('v'), ord('V')):
            # Clipboard updates alone never execute text. An explicit paste key is required.
            자신.iber(자신.çalşyk_buferi_baha); return
        특수글쇠 = {0xff08:b'\x7f',0xff09:b'\t',0xff0d:b'\r',0xff1b:b'\x1b',0xffff:b'\x1b[3~',
                   0xff50:b'\x1b[H',0xff57:b'\x1b[F',0xff51:b'\x1b[D',0xff52:b'\x1b[A',
                   0xff53:b'\x1b[C',0xff54:b'\x1b[B',0xff55:b'\x1b[5~',0xff56:b'\x1b[6~',0xffc9:b'\x1b[24~'}
        if açar_nyşan in 특수글쇠: 자신.iber(특수글쇠[açar_nyşan]); return
        nyşan_kodlaşdyrma = açar_nyşan & 0xffffff if açar_nyşan & 0xff000000 == 0x01000000 else açar_nyşan
        if nyşan_kodlaşdyrma > 0x10ffff or 0xd800 <= nyşan_kodlaşdyrma <= 0xdfff or açar_nyşan >= 0xff00 and açar_nyşan < 0x1000000: return
        if CTRL and 0x40 <= nyşan_kodlaşdyrma <= 0x7f: 자신.iber(bytes([nyşan_kodlaşdyrma & 31])); return
        if nyşan_kodlaşdyrma < 32: return
        if 자신.한글여부 and 자신.modifisirleme_düwmesi & {0xffea,0xfe03,0xff7e} and not CTRL and hasattr(자신.한글조합기, 'profile'):
            if 자신.한글조합기.beýan_açar(chr(nyşan_kodlaşdyrma), altgr=True): return
        앞부분 = b'\x1b' if 자신.modifisirleme_düwmesi & {0xffe9, 0xffea} else b''
        if 자신.한글여부 and not CTRL and not 앞부분 and 32<=nyşan_kodlaşdyrma<127:
            nyşan_maglumat_4d9f8719=chr(nyşan_kodlaşdyrma).upper() if SHIFT_klawişasy else chr(nyşan_kodlaşdyrma)
            if 자신.한글조합기.beýan_açar(nyşan_maglumat_4d9f8719): return
        자신.iber(앞부분 + chr(nyşan_kodlaşdyrma).encode('utf-8'))


class Birikme_iş_stoly:
    def __init__(자신, Proses):
        자신.Proses=Proses; 자신.잠금=threading.Lock(); 자신.준비완료=False; 자신.터미널=False; 자신.시작화면=False; 자신.닫힘=False

    def iber(자신, maglumat):
        if not maglumat or 자신.닫힘: return
        with 자신.잠금:
            try: 자신.Proses.stdin.write(maglumat); 자신.Proses.stdin.flush()
            except (BrokenPipeError, ValueError): pass

    def 직렬입출력(자신):
        끝부분=b''
        try:
            while True:
                maglumat=자신.Proses.stdout.read(4096)
                if not maglumat: break
                sys.stdout.buffer.write(maglumat); sys.stdout.buffer.flush()
                끝부분=(끝부분+maglumat)[-8192:]
                열림=끝부분.rfind(b'TERMINAL READY'); 닫힘=끝부분.rfind(b'TERMINAL CLOSED'); 그림화면=끝부분.rfind(b'GUI READY:'); 종료됨=끝부분.rfind(b'GUI EXIT')
                # Preserve the mode after its marker has left the rolling UART buffer.
                if max(열림,닫힘,그림화면,종료됨)>=0:
                    자신.터미널=열림>max(닫힘,그림화면,종료됨)
                    자신.시작화면=그림화면>max(열림,닫힘,종료됨)
                if not 자신.준비완료 and b'jkoros-native> ' in 끝부분:
                    자신.준비완료=True; 자신.iber(b'terminal\n')
        finally: 자신.닫힘=True

    def müşderi(자신, müşderi, Ýol):
        serwer_baha=socket.socket(socket.AF_UNIX); serwer_baha.settimeout(10); müşderi.settimeout(10)
        klawiatura_girizmeklik=klawiatura(자신.iber,lambda 한글여부:자신.iber(bytes([30,3,int(한글여부),0,0,0,0])))
        이전단추=0
        try:
            serwer_baha.connect(str(Ýol))
            # 초기 협상은 순서대로 끝낸다. 이후 출력 가닥만 클라이언트에 쓴다.
            müşderi.sendall(정확한값(serwer_baha,12))
            Wersiýa=정확한값(müşderi,12)
            if Wersiýa not in (b'RFB 003.008\n',b'RFB 003.007\n'): raise ValueError('RFB 3.7/3.8 required')
            serwer_baha.sendall(Wersiýa)
            개수=정확한값(serwer_baha,1);müşderi.sendall(개수+정확한값(serwer_baha,개수[0]))
            Gorag=정확한값(müşderi,1)
            if Gorag!=b'\x01': raise ValueError('unexpected security type')
            serwer_baha.sendall(Gorag)
            if Wersiýa==b'RFB 003.008\n':müşderi.sendall(정확한값(serwer_baha,4))
            serwer_baha.sendall(정확한값(müşderi,1))
            초기값=정확한값(serwer_baha,24)
            müşderi.sendall(초기값+정확한값(serwer_baha,struct.unpack('>I',초기값[20:])[0]))
            화소바이트=초기값[4]//8;포인터지원=False
            müşderi.settimeout(None);serwer_baha.settimeout(None)
            def 출력결과():
                try:
                    while True:
                        kategoriýa_baha=정확한값(serwer_baha,1)[0]
                        if kategoriýa_baha==0:
                            머리=정확한값(serwer_baha,3);항목수=struct.unpack('>H',머리[1:])[0]
                            # RFC 6143 §7.8.1: 커널이 그린 포인터와 uzakdan_baha 포인터의 중복을 피한다.
                            gizlin_baha=포인터지원
                            if gizlin_baha:müşderi.sendall(struct.pack('>BBHHHHHi',0,0,1,0,0,0,0,-239))
                            müşderi.sendall(bytes([kategoriýa_baha])+머리)
                            for _ in range(항목수):
                                gönüburçluk=정확한값(serwer_baha,12);가로,세로,폭,beýiklik,kodlaşdyrma_baha=struct.unpack('>HHHHi',gönüburçluk)
                                if kodlaşdyrma_baha!=0:raise ValueError('unexpected framebuffer encoding: '+str(kodlaşdyrma_baha))
                                müşderi.sendall(gönüburçluk)
                                남음=폭*beýiklik*화소바이트
                                while 남음:
                                    maglumat=정확한값(serwer_baha,min(남음,65536));müşderi.sendall(maglumat);남음-=len(maglumat)
                        elif kategoriýa_baha==1:
                            머리=정확한값(serwer_baha,5);개수=struct.unpack('>H',머리[3:])[0]
                            müşderi.sendall(bytes([kategoriýa_baha])+머리+정확한값(serwer_baha,개수*6))
                        elif kategoriýa_baha==2:müşderi.sendall(bytes([kategoriýa_baha]))
                        elif kategoriýa_baha==3:
                            머리=정확한값(serwer_baha,7);개수=struct.unpack('>I',머리[3:])[0]
                            if 개수>1048576:raise ValueError('server clipboard too large')
                            müşderi.sendall(bytes([kategoriýa_baha])+머리+정확한값(serwer_baha,개수))
                        else:raise ValueError('unexpected RFB server message: '+str(kategoriýa_baha))
                except (OSError,EOFError,ValueError):pass
                finally:
                    try:müşderi.shutdown(socket.SHUT_RDWR)
                    except OSError:pass
            작업가닥=threading.Thread(target=출력결과,daemon=True);작업가닥.start()
            while not 자신.닫힘:
                kategoriýa_baha=정확한값(müşderi,1)[0]
                if kategoriýa_baha==4:
                    göwre_teksti=정확한값(müşderi,7); klawiatura_girizmeklik.누름값(göwre_teksti[0]!=0,struct.unpack('>I',göwre_teksti[3:])[0]); continue
                if kategoriýa_baha==255:
                    göwre_teksti=정확한값(müşderi,11)
                    if göwre_teksti[0]!=0: raise ValueError('unsupported QEMU input extension')
                    klawiatura_girizmeklik.누름값(struct.unpack('>H',göwre_teksti[1:3])[0]!=0,struct.unpack('>I',göwre_teksti[3:7])[0]); continue
                if kategoriýa_baha==5:
                    göwre_teksti=정확한값(müşderi,5); 단추들,x_koordinatasy,세로좌표=struct.unpack('>BHH',göwre_teksti)
                    눌림=단추들&~이전단추; 이전단추=단추들
                    if 눌림: klawiatura_girizmeklik.한글조합기.조합확정()
                    if 눌림&1 and 자신.시작화면 and 64<=x_koordinatasy<576 and 112<=세로좌표<372:
                        색인=(세로좌표-112)//52
                        if (세로좌표-112)%52<40 and 색인<5: 자신.iber(bytes([ord('1')+색인]))
                    else: 자신.iber(bytes([30,1,단추들,x_koordinatasy&255,x_koordinatasy>>8,세로좌표&255,세로좌표>>8]))
                    continue
                if kategoriýa_baha==6:
                    göwre_teksti=정확한값(müşderi,7); dowamlylyk_baha=struct.unpack('>i',göwre_teksti[3:])[0]
                    if abs(dowamlylyk_baha)>65536: raise ValueError('clipboard too large')
                    Metin=정확한값(müşderi,abs(dowamlylyk_baha))
                    if dowamlylyk_baha>=0:
                        try: klawiatura_girizmeklik.çalşyk_buferi_baha=Metin.decode('utf-8').encode('utf-8')
                        except UnicodeDecodeError: klawiatura_girizmeklik.çalşyk_buferi_baha=Metin.decode('latin-1').encode('utf-8')
                        klawiatura_girizmeklik.çalşyk_buferi_baha=klawiatura_girizmeklik.çalşyk_buferi_baha[:65536].decode('utf-8','ignore').encode('utf-8')
                    serwer_baha.sendall(bytes([kategoriýa_baha])+göwre_teksti+Metin); continue
                if kategoriýa_baha==0:
                    göwre_teksti=정확한값(müşderi,19)
                    if göwre_teksti[3] not in (8,16,32):raise ValueError('unsupported pixel size')
                    화소바이트=göwre_teksti[3]//8
                elif kategoriýa_baha==2:
                    göwre_teksti=정확한값(müşderi,3); 항목수=struct.unpack('>H',göwre_teksti[1:])[0]
                    if 항목수>512: raise ValueError('too many encodings')
                    부호들=struct.unpack('>'+str(항목수)+'i',정확한값(müşderi,항목수*4))
                    포인터지원=-239 in 부호들
                    # 로컬 화면 중계는 öňünden_kabul_edilen_baha Raw만 요청하여 프레임 경계에서 포인터를 숨긴다.
                    göwre_teksti=struct.pack('>BHi',0,1,0)
                elif kategoriýa_baha in (3,150): göwre_teksti=정확한값(müşderi,9)
                elif kategoriýa_baha==248:
                    göwre_teksti=정확한값(müşderi,8)
                    if göwre_teksti[7]>64: raise ValueError('fence too large')
                    göwre_teksti+=정확한값(müşderi,göwre_teksti[7])
                elif kategoriýa_baha==250: göwre_teksti=정확한값(müşderi,3)
                elif kategoriýa_baha==251:
                    göwre_teksti=정확한값(müşderi,7)
                    if göwre_teksti[5]>16: raise ValueError('too many screens')
                    göwre_teksti+=정확한값(müşderi,göwre_teksti[5]*16)
                else: raise ValueError('unsupported RFB message {}'.format(kategoriýa_baha))
                serwer_baha.sendall(bytes([kategoriýa_baha])+göwre_teksti)
        except (OSError,EOFError,ValueError) as Hata:
            if str(Hata): print('VNC client:',Hata,file=sys.stderr,flush=True)
        finally:
            for 소켓 in (müşderi,serwer_baha):
                try: 소켓.shutdown(socket.SHUT_RDWR)
                except OSError: pass
                소켓.close()


def işe_goýber_iş_stoly(접속번호=5902, Tor=False, 파일전송접속번호=2121, 전달규칙들=(), çözgüt_baha=(640, 480), 게스트주소=None, esasy_salgy='127.0.0.1'):
    with ExitStack() as Gorlar, tempfile.TemporaryDirectory(prefix='jkoros-desktop-') as 작업경로:
        통신다리항목 = None
        if Tor:
            from 통신다리 import 통신다리
            통신다리항목 = Gorlar.enter_context(통신다리(파일전송접속번호, 전달규칙들, 게스트주소=게스트주소, esasy_salgy=esasy_salgy))
        Ýol=Path(작업경로)/'display.sock'
        with socket.socket() as 수신창구:
            수신창구.setsockopt(socket.SOL_SOCKET,socket.SO_REUSEADDR,1)
            수신창구.bind(('127.0.0.1',접속번호)); 수신창구.listen(1); 수신창구.settimeout(.2)
            원격화면접속번호=수신창구.getsockname()[1]
            if 통신다리항목 and (원격화면접속번호==파일전송접속번호 or 50000<=원격화면접속번호<=50007 or any(통신규약=='tcp' and esasy==원격화면접속번호 for 통신규약,esasy,_ in 통신다리항목.전달규칙들)):
                raise ValueError('VNC port conflicts with an FTP/TCP forwarding port')
            Proses=subprocess.Popen(buýruk(çözgüt_baha)+['-display','none','-monitor','none','-serial','stdio','-vnc','unix:'+str(Ýol)]+(통신다리항목.전달인수() if 통신다리항목 else []),stdin=subprocess.PIPE,stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
            연결다리=Birikme_iş_stoly(Proses); okyjy=threading.Thread(target=연결다리.직렬입출력,daemon=True); okyjy.start()
            print('DESKTOP VNC 127.0.0.1:{} — Remmina VNC; keyboard/Unicode/paste bridge; Ctrl+C stops VM'.format(수신창구.getsockname()[1]),flush=True)
            if 통신다리항목: print('NETWORK FTP {}:{} — guest command: ftpd start'.format(esasy_salgy,파일전송접속번호),flush=True)
            def 종료시키기(신호번호,실행틀): raise KeyboardInterrupt()
            이전항목=signal.signal(signal.SIGTERM,종료시키기)
            처리작업=None; 가로채기됨=False
            try:
                while Proses.poll() is None:
                    try: müşderi,_=수신창구.accept()
                    except socket.timeout: continue
                    if 처리작업 is not None and 처리작업.is_alive(): müşderi.close(); continue
                    if not Ýol.exists(): müşderi.close(); continue
                    처리작업=threading.Thread(target=연결다리.müşderi,args=(müşderi,Ýol),daemon=True); 처리작업.start()
            except KeyboardInterrupt: 가로채기됨=True
            finally:
                연결다리.닫힘=True
                if 통신다리항목: 통신다리항목.sägin_waka.set()
                if Proses.poll() is None:
                    Proses.terminate()
                    try: Proses.wait(timeout=5)
                    except subprocess.TimeoutExpired: Proses.kill(); Proses.wait()
                okyjy.join(timeout=2); Proses.stdin.close(); Proses.stdout.close(); signal.signal(signal.SIGTERM,이전항목)
            if 통신다리항목 and 통신다리항목.Hata: raise RuntimeError('network bridge: '+통신다리항목.Hata)
            return 0 if 가로채기됨 else Proses.returncode


if __name__=='__main__':
    from ýerine_ýetir_buýruk import 해상도읽기
    인수해석기=argparse.ArgumentParser(description=__doc__); 인수해석기.add_argument('--port',type=int,default=5902)
    인수해석기.add_argument('--resolution',type=해상도읽기,default=(640,480))
    인수해석기.add_argument('--network',action='store_true'); 인수해석기.add_argument('--ftp-port',type=int,default=2121)
    인수해석기.add_argument('--forward',action='append',default=[])
    argument_ARRAY=인수해석기.parse_args()
    if argument_ARRAY.forward and not argument_ARRAY.network: 인수해석기.error('--forward requires --network')
    raise SystemExit(işe_goýber_iş_stoly(argument_ARRAY.port,Tor=argument_ARRAY.network,파일전송접속번호=argument_ARRAY.ftp_port,전달규칙들=argument_ARRAY.forward,çözgüt_baha=argument_ARRAY.resolution))
