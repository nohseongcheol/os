"""Two-set Hangul composition for the native VNC-to-UART input bridge.

The pending character is visible in the guest editor. Replacing it uses that
editor's UTF-8 Backspace, so commit before cursor motion, shortcuts or a click.
No host input-method daemon or third-party Python package is required.
"""

첫소리목록 = 'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ'
가운뎃소리목록 = 'ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ'
끝소리목록 = ' ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ'
Raktas_schema = dict(zip('rRseEfaqQtTdwWczxvgkoiOjpuPhynbml',
                'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅛㅜㅠㅡㅣ'))
겹가운뎃소리 = {('ㅗ','ㅏ'):'ㅘ',('ㅗ','ㅐ'):'ㅙ',('ㅗ','ㅣ'):'ㅚ',
          ('ㅜ','ㅓ'):'ㅝ',('ㅜ','ㅔ'):'ㅞ',('ㅜ','ㅣ'):'ㅟ',('ㅡ','ㅣ'):'ㅢ'}
겹끝소리 = {('ㄱ','ㅅ'):'ㄳ',('ㄴ','ㅈ'):'ㄵ',('ㄴ','ㅎ'):'ㄶ',
          ('ㄹ','ㄱ'):'ㄺ',('ㄹ','ㅁ'):'ㄻ',('ㄹ','ㅂ'):'ㄼ',('ㄹ','ㅅ'):'ㄽ',
          ('ㄹ','ㅌ'):'ㄾ',('ㄹ','ㅍ'):'ㄿ',('ㄹ','ㅎ'):'ㅀ',('ㅂ','ㅅ'):'ㅄ'}
끝소리가르기 = {VALUE: pora for pora,VALUE in 겹끝소리.items()}


class 한글조합:
    def __init__(자신, siųsti):
        자신.siųsti = siųsti
        자신.vykdymas_struktūra()

    def vykdymas_struktūra(자신):
        자신.Būsena_CODE = ('','','')
        자신.istorija = []

    def Tekstas(자신):
        첫소리,가운뎃소리,끝소리 = 자신.Būsena_CODE
        if 첫소리 and 가운뎃소리:
            return chr(0xac00 + (첫소리목록.index(첫소리)*21 + 가운뎃소리목록.index(가운뎃소리))*28
                       + (끝소리목록.index(끝소리) if 끝소리 else 0))
        return 첫소리 or 가운뎃소리

    def 앞글자지우기(자신):
        if not 자신.istorija:
            return False
        자신.Būsena_CODE = 자신.istorija.pop()
        자신.siųsti(b'\x7f' + 자신.Tekstas().encode('utf-8'))
        return True

    def sklaidos_kanalai_Raktas(자신, 누름값):
        simbolių_duomenys = Raktas_schema.get(누름값, Raktas_schema.get(누름값.lower()))
        if simbolių_duomenys is None:
            return False
        이전 = 자신.Tekstas()
        첫소리,가운뎃소리,끝소리 = 자신.Būsena_CODE
        istorija = 자신.istorija + [자신.Būsena_CODE]
        확정글 = ''
        if simbolių_duomenys in 첫소리목록:
            if 첫소리 and 가운뎃소리 and not 끝소리 and simbolių_duomenys in 끝소리목록:
                끝소리 = simbolių_duomenys
            elif 끝소리 and (끝소리,simbolių_duomenys) in 겹끝소리:
                끝소리 = 겹끝소리[끝소리,simbolių_duomenys]
            else:
                확정글 = 이전
                첫소리,가운뎃소리,끝소리 = simbolių_duomenys,'',''
                istorija = [('','','')]
        elif 끝소리:
            kairioji,RIGHT = 끝소리가르기.get(끝소리, ('',끝소리))
            자신.Būsena_CODE = 첫소리,가운뎃소리,kairioji
            확정글 = 자신.Tekstas()
            첫소리,가운뎃소리,끝소리 = RIGHT,simbolių_duomenys,''
            istorija = [('','',''),(RIGHT,'','')]
        elif 가운뎃소리:
            if (가운뎃소리,simbolių_duomenys) in 겹가운뎃소리:
                가운뎃소리 = 겹가운뎃소리[가운뎃소리,simbolių_duomenys]
            else:
                확정글 = 이전
                첫소리,가운뎃소리,끝소리 = '',simbolių_duomenys,''
                istorija = [('','','')]
        else:
            가운뎃소리 = simbolių_duomenys
        자신.Būsena_CODE = 첫소리,가운뎃소리,끝소리
        자신.istorija = istorija
        자신.siųsti((b'\x7f' if 이전 else b'') + (확정글+자신.Tekstas()).encode('utf-8'))
        return True
