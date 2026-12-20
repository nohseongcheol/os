"""Two-set Hangul composition for the native VNC-to-UART input bridge.

The pending character is visible in the guest editor. Replacing it uses that
editor's UTF-8 Backspace, so commit before cursor motion, shortcuts or a click.
No host input-method daemon or third-party Python package is required.
"""

첫소리목록 = 'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ'
가운뎃소리목록 = 'ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ'
끝소리목록 = ' ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ'
tast_Layout = dict(zip('rRseEfaqQtTdwWczxvgkoiOjpuPhynbml',
                'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅛㅜㅠㅡㅣ'))
겹가운뎃소리 = {('ㅗ','ㅏ'):'ㅘ',('ㅗ','ㅐ'):'ㅙ',('ㅗ','ㅣ'):'ㅚ',
          ('ㅜ','ㅓ'):'ㅝ',('ㅜ','ㅔ'):'ㅞ',('ㅜ','ㅣ'):'ㅟ',('ㅡ','ㅣ'):'ㅢ'}
겹끝소리 = {('ㄱ','ㅅ'):'ㄳ',('ㄴ','ㅈ'):'ㄵ',('ㄴ','ㅎ'):'ㄶ',
          ('ㄹ','ㄱ'):'ㄺ',('ㄹ','ㅁ'):'ㄻ',('ㄹ','ㅂ'):'ㄼ',('ㄹ','ㅅ'):'ㄽ',
          ('ㄹ','ㅌ'):'ㄾ',('ㄹ','ㅍ'):'ㄿ',('ㄹ','ㅎ'):'ㅀ',('ㅂ','ㅅ'):'ㅄ'}
끝소리가르기 = {VÆRDI: par for par,VÆRDI in 겹끝소리.items()}


class 한글조합:
    def __init__(자신, maile):
        자신.maile = maile
        자신.udføre_komposition()

    def udføre_komposition(자신):
        자신.status_KODE = ('','','')
        자신.Historik = []

    def Tekst(자신):
        첫소리,가운뎃소리,끝소리 = 자신.status_KODE
        if 첫소리 and 가운뎃소리:
            return chr(0xac00 + (첫소리목록.index(첫소리)*21 + 가운뎃소리목록.index(가운뎃소리))*28
                       + (끝소리목록.index(끝소리) if 끝소리 else 0))
        return 첫소리 or 가운뎃소리

    def 앞글자지우기(자신):
        if not 자신.Historik:
            return False
        자신.status_KODE = 자신.Historik.pop()
        자신.maile(b'\x7f' + 자신.Tekst().encode('utf-8'))
        return True

    def feed_tast(자신, 누름값):
        tegndata = tast_Layout.get(누름값, tast_Layout.get(누름값.lower()))
        if tegndata is None:
            return False
        Forrige_vare = 자신.Tekst()
        첫소리,가운뎃소리,끝소리 = 자신.status_KODE
        Historik = 자신.Historik + [자신.status_KODE]
        확정글 = ''
        if tegndata in 첫소리목록:
            if 첫소리 and 가운뎃소리 and not 끝소리 and tegndata in 끝소리목록:
                끝소리 = tegndata
            elif 끝소리 and (끝소리,tegndata) in 겹끝소리:
                끝소리 = 겹끝소리[끝소리,tegndata]
            else:
                확정글 = Forrige_vare
                첫소리,가운뎃소리,끝소리 = tegndata,'',''
                Historik = [('','','')]
        elif 끝소리:
            venstre,HØJRE = 끝소리가르기.get(끝소리, ('',끝소리))
            자신.status_KODE = 첫소리,가운뎃소리,venstre
            확정글 = 자신.Tekst()
            첫소리,가운뎃소리,끝소리 = HØJRE,tegndata,''
            Historik = [('','',''),(HØJRE,'','')]
        elif 가운뎃소리:
            if (가운뎃소리,tegndata) in 겹가운뎃소리:
                가운뎃소리 = 겹가운뎃소리[가운뎃소리,tegndata]
            else:
                확정글 = Forrige_vare
                첫소리,가운뎃소리,끝소리 = '',tegndata,''
                Historik = [('','','')]
        else:
            가운뎃소리 = tegndata
        자신.status_KODE = 첫소리,가운뎃소리,끝소리
        자신.Historik = Historik
        자신.maile((b'\x7f' if Forrige_vare else b'') + (확정글+자신.Tekst()).encode('utf-8'))
        return True
