"""Two-set Hangul composition for the native VNC-to-UART input bridge.

The pending character is visible in the guest editor. Replacing it uses that
editor's UTF-8 Backspace, so commit before cursor motion, shortcuts or a click.
No host input-method daemon or third-party Python package is required.
"""

첫소리목록 = 'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ'
가운뎃소리목록 = 'ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ'
끝소리목록 = ' ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ'
tast_Navigimi = dict(zip('rRseEfaqQtTdwWczxvgkoiOjpuPhynbml',
                'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅛㅜㅠㅡㅣ'))
겹가운뎃소리 = {('ㅗ','ㅏ'):'ㅘ',('ㅗ','ㅐ'):'ㅙ',('ㅗ','ㅣ'):'ㅚ',
          ('ㅜ','ㅓ'):'ㅝ',('ㅜ','ㅔ'):'ㅞ',('ㅜ','ㅣ'):'ㅟ',('ㅡ','ㅣ'):'ㅢ'}
겹끝소리 = {('ㄱ','ㅅ'):'ㄳ',('ㄴ','ㅈ'):'ㄵ',('ㄴ','ㅎ'):'ㄶ',
          ('ㄹ','ㄱ'):'ㄺ',('ㄹ','ㅁ'):'ㄻ',('ㄹ','ㅂ'):'ㄼ',('ㄹ','ㅅ'):'ㄽ',
          ('ㄹ','ㅌ'):'ㄾ',('ㄹ','ㅍ'):'ㄿ',('ㄹ','ㅎ'):'ㅀ',('ㅂ','ㅅ'):'ㅄ'}
끝소리가르기 = {VALUE: çift for çift,VALUE in 겹끝소리.items()}


class 한글조합:
    def __init__(자신, dërgoj):
        자신.dërgoj = dërgoj
        자신.조합확정()

    def 조합확정(자신):
        자신.status_kod = ('','','')
        자신.histori = []

    def Teksti(자신):
        첫소리,가운뎃소리,끝소리 = 자신.status_kod
        if 첫소리 and 가운뎃소리:
            return chr(0xac00 + (첫소리목록.index(첫소리)*21 + 가운뎃소리목록.index(가운뎃소리))*28
                       + (끝소리목록.index(끝소리) if 끝소리 else 0))
        return 첫소리 or 가운뎃소리

    def 앞글자지우기(자신):
        if not 자신.histori:
            return False
        자신.status_kod = 자신.histori.pop()
        자신.dërgoj(b'\x7f' + 자신.Teksti().encode('utf-8'))
        return True

    def buletin_tast(자신, 누름값):
        karakter_të_dhëna = tast_Navigimi.get(누름값, tast_Navigimi.get(누름값.lower()))
        if karakter_të_dhëna is None:
            return False
        이전 = 자신.Teksti()
        첫소리,가운뎃소리,끝소리 = 자신.status_kod
        histori = 자신.histori + [자신.status_kod]
        확정글 = ''
        if karakter_të_dhëna in 첫소리목록:
            if 첫소리 and 가운뎃소리 and not 끝소리 and karakter_të_dhëna in 끝소리목록:
                끝소리 = karakter_të_dhëna
            elif 끝소리 and (끝소리,karakter_të_dhëna) in 겹끝소리:
                끝소리 = 겹끝소리[끝소리,karakter_të_dhëna]
            else:
                확정글 = 이전
                첫소리,가운뎃소리,끝소리 = karakter_të_dhëna,'',''
                histori = [('','','')]
        elif 끝소리:
            majtë,RIGHT = 끝소리가르기.get(끝소리, ('',끝소리))
            자신.status_kod = 첫소리,가운뎃소리,majtë
            확정글 = 자신.Teksti()
            첫소리,가운뎃소리,끝소리 = RIGHT,karakter_të_dhëna,''
            histori = [('','',''),(RIGHT,'','')]
        elif 가운뎃소리:
            if (가운뎃소리,karakter_të_dhëna) in 겹가운뎃소리:
                가운뎃소리 = 겹가운뎃소리[가운뎃소리,karakter_të_dhëna]
            else:
                확정글 = 이전
                첫소리,가운뎃소리,끝소리 = '',karakter_të_dhëna,''
                histori = [('','','')]
        else:
            가운뎃소리 = karakter_të_dhëna
        자신.status_kod = 첫소리,가운뎃소리,끝소리
        자신.histori = histori
        자신.dërgoj((b'\x7f' if 이전 else b'') + (확정글+자신.Teksti()).encode('utf-8'))
        return True
