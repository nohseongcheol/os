#!/usr/bin/env python3
"""фактический_данные RFB 클라이언트로 QEMU 창의 한글/Ключ_ЗНАЧЕН/클립보드/마우스와 экран 전송을 검사한다."""
import hashlib
import json
import re
import selectors
import socket
import struct
import subprocess
import time
from pathlib import Path
from компьютер_Вид import СОВПАД_ЗНАЧЕН
from ВыполнитьСистемнуюКоманду import задача_корень


def запустить():
    выход=задача_корень/'build/verification/desktop'; выход.mkdir(parents=True,exist_ok=True)
    Процесс=subprocess.Popen(['python3',str(задача_корень/'инструменты/компьютер_Вид.py'),'--port','0'],stdout=subprocess.PIPE,stderr=subprocess.STDOUT,bufsize=0)
    готовность_монитор=selectors.DefaultSelector(); готовность_монитор.register(Процесс.stdout,selectors.EVENT_READ)
    расшифровка=bytearray(); проверка_Отчет={'passed':False,'linux_loaded':False,'kernel_sha256':hashlib.sha256((задача_корень/'build/kernel8.img').read_bytes()).hexdigest()}
    def доПредела(метка,запустить=0):
        крайний_срок_ВРЕМЯ=time.monotonic()+45
        while метка not in расшифровка[запустить:]:
            if time.monotonic()>крайний_срок_ВРЕМЯ or Процесс.poll() is not None: raise AssertionError(расшифровка[запустить:].decode('utf-8','replace'))
            for значениеНажатойКлавиши,_ in готовность_монитор.select(.1):
                данные=значениеНажатойКлавиши.fileobj.read(4096)
                if данные: расшифровка.extend(данные)
        return bytes(расшифровка[запустить:])
    try:
        доПредела(b'TERMINAL READY')
        номер_порта=int(re.search(rb'DESKTOP VNC 127.0.0.1:(\d+)',расшифровка).group(1))
        with socket.create_connection(('127.0.0.1',номер_порта),timeout=10) as клиент:
            assert СОВПАД_ЗНАЧЕН(клиент,12)==b'RFB 003.008\n'; клиент.sendall(b'RFB 003.008\n')
            assert 1 in СОВПАД_ЗНАЧЕН(клиент,СОВПАД_ЗНАЧЕН(клиент,1)[0]); клиент.sendall(b'\x01'); assert СОВПАД_ЗНАЧЕН(клиент,4)==b'\0'*4
            клиент.sendall(b'\x01'); начальноеЗначение=СОВПАД_ЗНАЧЕН(клиент,24); assert struct.unpack('>HH',начальноеЗначение[:4])==(640,480); СОВПАД_ЗНАЧЕН(клиент,struct.unpack('>I',начальноеЗначение[20:])[0])
            клиент.sendall(b'\x00\x00\x00\x00'+struct.pack('>BBBBHHHBBB3x',32,24,0,1,255,255,255,16,8,0))
            клиент.sendall(struct.pack('>BBHi',2,0,1,0))
            def значениеНажатойКлавиши(символ_ЗНАЧЕН,клавишаНажимается=True): клиент.sendall(struct.pack('>BBHI',4,int(клавишаНажимается),0,символ_ЗНАЧЕН))
            def введённыйСимвол(текст):
                for символьные_данные in текст:
                    символ=0xff0d if символьные_данные=='\n' else ord(символьные_данные) if ord(символьные_данные)<256 else 0x01000000|ord(символьные_данные)
                    значениеНажатойКлавиши(символ); значениеНажатойКлавиши(символ,False)
            def нажатьКлавишу(символ_ЗНАЧЕН): значениеНажатойКлавиши(символ_ЗНАЧЕН); значениеНажатойКлавиши(символ_ЗНАЧЕН,False)
            # Start with English keys only, as delivered without a host IME.
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('echo '); нажатьКлавишу(0xffc6)
            введённыйСимвол('dkssudgktpdy gksrmf'); нажатьКлавишу(0xffc6); введённыйСимвол('\n')
            доПредела('\r\n안녕하세요 한글\r\njkoros-native> '.encode(),СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('echo ')
            значениеНажатойКлавиши(0xffe1); нажатьКлавишу(32); значениеНажатойКлавиши(0xffe1,False)
            введённыйСимвол('dlfr'); нажатьКлавишу(0xff08); нажатьКлавишу(0xff08); введённыйСимвол('fr')
            нажатьКлавишу(0xff31); введённыйСимвол(' EN\n')
            доПредела('\r\n읽 EN\r\njkoros-native> '.encode(),СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('echo '); нажатьКлавишу(0xff31)
            введённыйСимвол('rhk rkqtk RkRnd'); нажатьКлавишу(0xff31); введённыйСимвол('\n')
            доПредела('\r\n과 갑사 까꿍\r\njkoros-native> '.encode(),СМЕЩ_ЗНАЧЕН)
            # The same composition edits UTF-8 text in the native vi editor.
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('vi ВводХангыля.txt\n'); доПредела(b'NORMAL',СМЕЩ_ЗНАЧЕН)
            введённыйСимвол('i'); нажатьКлавишу(0xffc6); введённыйСимвол('gksrmf dlfr'); нажатьКлавишу(0xffc6)
            нажатьКлавишу(0xff1b); введённыйСимвол(':wq\n'); доПредела(b'jkoros-native> ',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('cat ВводХангыля.txt\n')
            доПредела('한글 읽'.encode(),СМЕЩ_ЗНАЧЕН); доПредела(b'jkoros-native> ',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('help ko\n')
            доПредела('한/нуль_операнд Ключ_ЗНАЧЕН, Shift+Space 또는 F9'.encode(),СМЕЩ_ЗНАЧЕН); доПредела(b'jkoros-native> ',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('clear\necho "VNC 한글 входные_данные_ЗНАЧЕН 😀"\n'); доПредела('VNC 한글 входные_данные_ЗНАЧЕН 😀\r\n'.encode(),СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); значениеНажатойКлавиши(0xffe3); значениеНажатойКлавиши(ord('u')); значениеНажатойКлавиши(ord('u'),False); значениеНажатойКлавиши(0xffe3,False); введённыйСимвол('echo CONTROL_OK\n'); доПредела(b'\r\nCONTROL_OK\r\n',СМЕЩ_ЗНАЧЕН)
            # A shared clipboard is not a paste command. Require explicit Ctrl+Shift+V.
            буфер_обмена_ЗНАЧЕН='echo "вставить_ЗНАЧЕН завершено"\n'.encode(); СМЕЩ_ЗНАЧЕН=len(расшифровка)
            клиент.sendall(struct.pack('>B3xI',6,len(буфер_обмена_ЗНАЧЕН))+буфер_обмена_ЗНАЧЕН)
            for Событие,_ in готовность_монитор.select(.15):
                блок_данных=Событие.fileobj.read(4096)
                if блок_данных: расшифровка.extend(блок_данных)
            assert 'вставить_ЗНАЧЕН завершено'.encode() not in расшифровка[СМЕЩ_ЗНАЧЕН:]
            значениеНажатойКлавиши(0xffe3); значениеНажатойКлавиши(0xffe1); значениеНажатойКлавиши(ord('v')); значениеНажатойКлавиши(ord('v'),False); значениеНажатойКлавиши(0xffe1,False); значениеНажатойКлавиши(0xffe3,False)
            # The prompt follows the guest's terminal redraw after command completion.
            доПредела('\r\n붙여넣기 завершено\r\njkoros-native> '.encode(),СМЕЩ_ЗНАЧЕН)
            клиент.sendall(struct.pack('>BBHHHH',3,0,0,0,640,480))
            цветRGB=bytearray(640*480*3); просмотренныеЗаписи=False
            while not просмотренныеЗаписи:
                уведомление_SMS=СОВПАД_ЗНАЧЕН(клиент,1)[0]
                if уведомление_SMS==2: continue
                if уведомление_SMS==3:
                    Размер=struct.unpack('>I',СОВПАД_ЗНАЧЕН(клиент,7)[3:])[0]; СОВПАД_ЗНАЧЕН(клиент,Размер); continue
                assert уведомление_SMS==0,уведомление_SMS
                списокПрямоугольников=struct.unpack('>H',СОВПАД_ЗНАЧЕН(клиент,3)[1:])[0]
                for _ in range(списокПрямоугольников):
                    координата_X,Y_координата,запрошеннаяШирина,запрошеннаяВысота,кодировка=struct.unpack('>HHHHi',СОВПАД_ЗНАЧЕН(клиент,12)); assert кодировка==0,кодировка
                    списокПикселей=СОВПАД_ЗНАЧЕН(клиент,запрошеннаяШирина*запрошеннаяВысота*4)
                    for внутреннийПорядковыйНомер in range(запрошеннаяВысота):
                        for порядковыйИндекс in range(запрошеннаяШирина):
                            исходныйАдрес=(внутреннийПорядковыйНомер*запрошеннаяШирина+порядковыйИндекс)*4; цель_АДРЕС_08bbd577=((Y_координата+внутреннийПорядковыйНомер)*640+координата_X+порядковыйИндекс)*3
                            цветRGB[цель_АДРЕС_08bbd577:цель_АДРЕС_08bbd577+3]=bytes((списокПикселей[исходныйАдрес+2],списокПикселей[исходныйАдрес+1],списокПикселей[исходныйАдрес]))
                    просмотренныеЗаписи=True
            assert цветRGB[(48*640+12)*3:(48*640+12)*3+3]==bytes((32,80,144))
            (выход/'vnc-terminal.ppm').write_bytes(b'P6\n640 480\n255\n'+цветRGB)
            from PIL import Image
            Image.frombytes('RGB',(640,480),bytes(цветRGB)).save(str(выход/'vnc-terminal.png'))
            СМЕЩ_ЗНАЧЕН=len(расшифровка)
            значениеНажатойКлавиши(0xffe3); значениеНажатойКлавиши(0xffe1); значениеНажатойКлавиши(ord('t')); значениеНажатойКлавиши(ord('t'),False); значениеНажатойКлавиши(0xffe1,False); значениеНажатойКлавиши(0xffe3,False)
            доПредела(b'TERMINAL FOCUS 2',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('echo SECOND_VNC_WINDOW\n'); доПредела(b'\r\nSECOND_VNC_WINDOW\r\n',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); клиент.sendall(struct.pack('>BBHH',5,1,576,81)); клиент.sendall(struct.pack('>BBHH',5,0,576,81)); доПредела(b'TERMINAL FOCUS 1',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('python -c \'print("x"*9000)\'\n'); доПредела(b'\r\njkoros-native> ',СМЕЩ_ЗНАЧЕН)
            assert len(расшифровка)-СМЕЩ_ЗНАЧЕН>8192,'exercise output longer than bridge status buffer'
            СМЕЩ_ЗНАЧЕН=len(расшифровка); клиент.sendall(struct.pack('>BBHH',5,1,560,63)); клиент.sendall(struct.pack('>BBHH',5,0,560,63)); доПредела(b'TERMINAL FOCUS 1',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); клиент.sendall(struct.pack('>BBHH',5,1,80,16)); клиент.sendall(struct.pack('>BBHH',5,0,80,16)); доПредела(b'TERMINAL FOCUS 1',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('echo REOPENED_VNC_WINDOW\n'); доПредела(b'\r\nREOPENED_VNC_WINDOW\r\n',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); введённыйСимвол('gui\n'); доПредела(b'GUI READY:',СМЕЩ_ЗНАЧЕН)
            СМЕЩ_ЗНАЧЕН=len(расшифровка); клиент.sendall(struct.pack('>BBHH',5,1,80,332)); клиент.sendall(struct.pack('>BBHH',5,0,80,332)); доПредела(b'TERMINAL READY',СМЕЩ_ЗНАЧЕН)
            проверка_Отчет.update(passed=True,checks=['RFB 3.8 handshake and actual 640x480 raw framebuffer','F9, Shift+Space and Hangul toggle: ASCII two-set keys compose Korean in shell and vi','compound vowels/finals, resyllabification and composition Backspace','help ko lists implemented shortcuts','Unicode Hangul/emoji keysyms -> guest shell','Ctrl modifiers and explicit clipboard paste; no clipboard auto-execution','Ctrl+Shift+T creates second native terminal, mouse X closes it','mouse close after 9 KiB output, desktop new-terminal button and legacy launcher button'])
        print('PASS: actual VNC keyboard/Unicode/paste/mouse/framebuffer -> native terminal')
    finally:
        if Процесс.poll() is None:
            Процесс.terminate()
            try: Процесс.wait(timeout=8)
            except subprocess.TimeoutExpired: Процесс.kill(); Процесс.wait()
        готовность_монитор.close(); Процесс.stdout.close()
        (выход/'serial.log').write_bytes(расшифровка)
        (выход/'report.json').write_text(json.dumps(проверка_Отчет,indent=2)+'\n')


if __name__=='__main__': запустить()
