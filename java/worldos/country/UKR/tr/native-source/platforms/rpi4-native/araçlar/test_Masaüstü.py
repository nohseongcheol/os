#!/usr/bin/env python3
"""fiili_veri RFB 클라이언트로 QEMU 창의 한글/tuş_değer/클립보드/마우스와 ekran 전송을 검사한다."""
import hashlib
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from pathlib import Path
from Masaüstü_Görünüm import ÖZDEŞ_değer
from yürütmek_komut import işlem_kök


def çalıştır():
    çıktı=işlem_kök/'build/verification/desktop'; çıktı.mkdir(parents=True,exist_ok=True)
    Süreç=subprocess.Popen(['python3',str(işlem_kök/'araçlar/Masaüstü_Görünüm.py'),'--port','0'],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
    hazırOlmaİzleyicisi=selectors.DefaultSelector(); hazırOlmaİzleyicisi.register(Süreç.stdout,selectors.EVENT_READ)
    döküm=bytearray(); doğrulama_Rapor={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((işlem_kök/'build/kernel8.img').read_bytes()).hexdigest()}
    def bitişSınırı(işaret,çalıştır=0):
        son_tarih_saat=time.monotonic()+45
        while işaret not in döküm[çalıştır:]:
            if time.monotonic()>son_tarih_saat or Süreç.poll() is not None: raise AssertionError(döküm[çalıştır:].decode('utf-8','replace'))
            for basılanDeğer,_ in hazırOlmaİzleyicisi.select(.1):
                veri=basılanDeğer.fileobj.read(4096)
                if veri: döküm.extend(veri)
        return bytes(döküm[çalıştır:])
    try:
        bitişSınırı(b'TERMINAL READY')
        bağlantı_noktası_numarası=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',döküm).group(1))
        with socket.create_connection(('127.0.0.1',bağlantı_noktası_numarası),timeout=10) as istemci:
            assert ÖZDEŞ_değer(istemci,12)==b'RFB 003.008\n'; istemci.sendall(b'RFB 003.008\n')
            assert 1 in ÖZDEŞ_değer(istemci,ÖZDEŞ_değer(istemci,1)[0]); istemci.sendall(b'\x01'); assert ÖZDEŞ_değer(istemci,4)==b'\0'*4
            istemci.sendall(b'\x01'); başlangıçDeğeri=ÖZDEŞ_değer(istemci,24); assert struct.unpack('>HH',başlangıçDeğeri[:4])==(640,480); ÖZDEŞ_değer(istemci,struct.unpack('>I',başlangıçDeğeri[20:])[0])
            istemci.sendall(b'\x00\x00\x00\x00'+struct.pack('>BBBBHHHBBB3x',32,24,0,1,255,255,255,16,8,0))
            istemci.sendall(struct.pack('>BBHi',2,0,1,0))
            def basılanDeğer(simge_değer,basılıyorMu=True): istemci.sendall(struct.pack('>BBHI',4,int(basılıyorMu),0,simge_değer))
            def girilenKarakter(metin):
                for karakter_verileri in metin:
                    simge=0xff0d if karakter_verileri=='\n' else ord(karakter_verileri) if ord(karakter_verileri)<256 else 0x01000000|ord(karakter_verileri)
                    basılanDeğer(simge); basılanDeğer(simge,False)
            def bas_tuş(simge_değer): basılanDeğer(simge_değer); basılanDeğer(simge_değer,False)
            # Start with English keys only, as delivered without a host IME.
            Ofset_değer=len(döküm); girilenKarakter('echo '); bas_tuş(0xffc6)
            girilenKarakter('dkssudgktpdy gksrmf'); bas_tuş(0xffc6); girilenKarakter('\n')
            bitişSınırı('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('echo ')
            basılanDeğer(0xffe1); bas_tuş(32); basılanDeğer(0xffe1,False)
            girilenKarakter('dlfr'); bas_tuş(0xff08); bas_tuş(0xff08); girilenKarakter('fr')
            bas_tuş(0xff31); girilenKarakter(' EN\n')
            bitişSınırı('\r\n읽 EN\r\njkoros-native> '.encode(),Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('echo '); bas_tuş(0xff31)
            girilenKarakter('rhk rkqtk RkRnd'); bas_tuş(0xff31); girilenKarakter('\n')
            bitişSınırı('\r\n과 갑사 까꿍\r\njkoros-native> '.encode(),Ofset_değer)
            # The same composition edits UTF-8 text in the native vi editor.
            Ofset_değer=len(döküm); girilenKarakter('vi hangılGirdisi.txt\n'); bitişSınırı(b'NORMAL',Ofset_değer)
            girilenKarakter('i'); bas_tuş(0xffc6); girilenKarakter('gksrmf dlfr'); bas_tuş(0xffc6)
            bas_tuş(0xff1b); girilenKarakter(':wq\n'); bitişSınırı(b'jkoros-native> ',Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('cat hangılGirdisi.txt\n')
            bitişSınırı('한글 읽'.encode(),Ofset_değer); bitişSınırı(b'jkoros-native> ',Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('help ko\n')
            bitişSınırı('한/sıfır_işlenen tuş_değer, Shift+Space 또는 F9'.encode(),Ofset_değer); bitişSınırı(b'jkoros-native> ',Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('clear\necho "VNC 한글 artış_değer 😀"\n'); bitişSınırı('VNC 한글 artış_değer 😀\r\n'.encode(),Ofset_değer)
            Ofset_değer=len(döküm); basılanDeğer(0xffe3); basılanDeğer(ord('u')); basılanDeğer(ord('u'),False); basılanDeğer(0xffe3,False); girilenKarakter('echo CONTROL_OK\n'); bitişSınırı(b'\r\nCONTROL_OK\r\n',Ofset_değer)
            # A shared clipboard is not a paste command. Require explicit Ctrl+Shift+V.
            pano_değer='echo "yapıştırmak_değer tamamMı"\n'.encode(); Ofset_değer=len(döküm)
            istemci.sendall(struct.pack('>B3xI',6,len(pano_değer))+pano_değer)
            for Olay,_ in hazırOlmaİzleyicisi.select(.15):
                veri_bloğu=Olay.fileobj.read(4096)
                if veri_bloğu: döküm.extend(veri_bloğu)
            assert 'yapıştırmak_değer tamamMı'.encode() not in döküm[Ofset_değer:]
            basılanDeğer(0xffe3); basılanDeğer(0xffe1); basılanDeğer(ord('v')); basılanDeğer(ord('v'),False); basılanDeğer(0xffe1,False); basılanDeğer(0xffe3,False)
            # The prompt follows the guest's terminal redraw after command completion.
            bitişSınırı('\r\n붙여넣기 tamamMı\r\njkoros-native> '.encode(),Ofset_değer)
            istemci.sendall(struct.pack('>BBHHHH',3,0,0,0,640,480))
            kırmızıYeşilMaviRenk=bytearray(640*480*3); görülmüşGirdiler=False
            while not görülmüşGirdiler:
                uyarı_SMS=ÖZDEŞ_değer(istemci,1)[0]
                if uyarı_SMS==2: continue
                if uyarı_SMS==3:
                    Boyut=struct.unpack('>I',ÖZDEŞ_değer(istemci,7)[3:])[0]; ÖZDEŞ_değer(istemci,Boyut); continue
                assert uyarı_SMS==0,uyarı_SMS
                dikdörtgenListesi=struct.unpack('>H',ÖZDEŞ_değer(istemci,3)[1:])[0]
                for _ in range(dikdörtgenListesi):
                    x_koordinatı,Y_koordinat,istenenGenişlikDeğeri,istenenYükseklikDeğeri,karakter_kümesi=struct.unpack('>HHHHi',ÖZDEŞ_değer(istemci,12)); assert karakter_kümesi==0,karakter_kümesi
                    pikselListesi=ÖZDEŞ_değer(istemci,istenenGenişlikDeğeri*istenenYükseklikDeğeri*4)
                    for içSıra in range(istenenYükseklikDeğeri):
                        for sıraDizini in range(istenenGenişlikDeğeri):
                            özgünAdres=(içSıra*istenenGenişlikDeğeri+sıraDizini)*4; hedef_ADRES_08bbd577=((Y_koordinat+içSıra)*640+x_koordinatı+sıraDizini)*3
                            kırmızıYeşilMaviRenk[hedef_ADRES_08bbd577:hedef_ADRES_08bbd577+3]=bytes((pikselListesi[özgünAdres+2],pikselListesi[özgünAdres+1],pikselListesi[özgünAdres]))
                    görülmüşGirdiler=True
            assert kırmızıYeşilMaviRenk[(48*640+12)*3:(48*640+12)*3+3]==bytes((32,80,144))
            (çıktı/'vnc-terminal.ppm').write_bytes(b'P6\n640 480\n255\n'+kırmızıYeşilMaviRenk)
            from PIL import Image
            Image.frombytes('RGB',(640,480),bytes(kırmızıYeşilMaviRenk)).save(str(çıktı/'vnc-terminal.png'))
            Ofset_değer=len(döküm)
            basılanDeğer(0xffe3); basılanDeğer(0xffe1); basılanDeğer(ord('t')); basılanDeğer(ord('t'),False); basılanDeğer(0xffe1,False); basılanDeğer(0xffe3,False)
            bitişSınırı(b'TERMINAL FOCUS 2',Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('echo SECOND_VNC_WINDOW\n'); bitişSınırı(b'\r\nSECOND_VNC_WINDOW\r\n',Ofset_değer)
            Ofset_değer=len(döküm); istemci.sendall(struct.pack('>BBHH',5,1,576,81)); istemci.sendall(struct.pack('>BBHH',5,0,576,81)); bitişSınırı(b'TERMINAL FOCUS 1',Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('python -c \'print("x"*9000)\'\n'); bitişSınırı(b'\r\njkoros-native> ',Ofset_değer)
            assert len(döküm)-Ofset_değer>8192,'exercise output longer than bridge status buffer'
            Ofset_değer=len(döküm); istemci.sendall(struct.pack('>BBHH',5,1,560,63)); istemci.sendall(struct.pack('>BBHH',5,0,560,63)); bitişSınırı(b'TERMINAL FOCUS 1',Ofset_değer)
            Ofset_değer=len(döküm); istemci.sendall(struct.pack('>BBHH',5,1,80,16)); istemci.sendall(struct.pack('>BBHH',5,0,80,16)); bitişSınırı(b'TERMINAL FOCUS 1',Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('echo REOPENED_VNC_WINDOW\n'); bitişSınırı(b'\r\nREOPENED_VNC_WINDOW\r\n',Ofset_değer)
            Ofset_değer=len(döküm); girilenKarakter('gui\n'); bitişSınırı(b'GUI READY:',Ofset_değer)
            Ofset_değer=len(döküm); istemci.sendall(struct.pack('>BBHH',5,1,80,332)); istemci.sendall(struct.pack('>BBHH',5,0,80,332)); bitişSınırı(b'TERMINAL READY',Ofset_değer)
            doğrulama_Rapor.update(passed=True,checks=['RFB 3.8 handshake and actual 640x480 raw framebuffer','F9, Shift+Space and Hangul toggle: ASCII two-set keys compose Korean in shell and vi','compound vowels/finals, resyllabification and composition Backspace','help ko lists implemented shortcuts','Unicode Hangul/emoji keysyms -> guest shell','Ctrl modifiers and explicit clipboard paste; no clipboard auto-execution','Ctrl+Shift+T creates second native terminal, mouse X closes it','mouse close after 9 KiB output, desktop new-terminal button and legacy launcher button'])
        print('PASS: actual VNC keyboard/Unicode/paste/mouse/framebuffer -> native terminal')
    finally:
        if Süreç.poll() is None:
            Süreç.terminate()
            try: Süreç.wait(timeout=8)
            except subprocess.TimeoutExpired: Süreç.kill(); Süreç.wait()
        hazırOlmaİzleyicisi.close(); Süreç.stdout.close()
        (çıktı/'serial.log').write_bytes(döküm)
        (çıktı/'report.json').write_text(json.dumps(doğrulama_Rapor,indent=2)+'\n')


if __name__=='__main__': çalıştır()
