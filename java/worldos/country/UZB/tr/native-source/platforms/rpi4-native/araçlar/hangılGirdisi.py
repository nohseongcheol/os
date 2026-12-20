"""Two-set Hangul composition for the native VNC-to-UART input bridge.

The pending character is visible in the guest editor. Replacing it uses that
editor's UTF-8 Backspace, so commit before cursor motion, shortcuts or a click.
No host input-method daemon or third-party Python package is required.
"""

başJamoTablosu = 'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ'
ortaJamoTablosu = 'ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ'
sonJamoTablosu = ' ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ'
tuş_Düzen = dict(zip('rRseEfaqQtTdwWczxvgkoiOjpuPhynbml',
                'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅛㅜㅠㅡㅣ'))
bileşikOrtaJamo = {('ㅗ','ㅏ'):'ㅘ',('ㅗ','ㅐ'):'ㅙ',('ㅗ','ㅣ'):'ㅚ',
          ('ㅜ','ㅓ'):'ㅝ',('ㅜ','ㅔ'):'ㅞ',('ㅜ','ㅣ'):'ㅟ',('ㅡ','ㅣ'):'ㅢ'}
bileşikSonJamo = {('ㄱ','ㅅ'):'ㄳ',('ㄴ','ㅈ'):'ㄵ',('ㄴ','ㅎ'):'ㄶ',
          ('ㄹ','ㄱ'):'ㄺ',('ㄹ','ㅁ'):'ㄻ',('ㄹ','ㅂ'):'ㄼ',('ㄹ','ㅅ'):'ㄽ',
          ('ㄹ','ㅌ'):'ㄾ',('ㄹ','ㅍ'):'ㄿ',('ㄹ','ㅎ'):'ㅀ',('ㅂ','ㅅ'):'ㅄ'}
sonJamoyuAyır = {değer: çift for çift,değer in bileşikSonJamo.items()}


class hangılBirleştir:
    def __init__(özDeğer, göndermek):
        özDeğer.göndermek = göndermek
        özDeğer.bileşimiOnayla()

    def bileşimiOnayla(özDeğer):
        özDeğer.Durum_KOD = ('','','')
        özDeğer.Geçmiş = []

    def metin(özDeğer):
        başJamo,ortaJamo,sonJamo = özDeğer.Durum_KOD
        if başJamo and ortaJamo:
            return chr(0xac00 + (başJamoTablosu.index(başJamo)*21 + ortaJamoTablosu.index(ortaJamo))*28
                       + (sonJamoTablosu.index(sonJamo) if sonJamo else 0))
        return başJamo or ortaJamo

    def öncekiKarakteriSil(özDeğer):
        if not özDeğer.Geçmiş:
            return False
        özDeğer.Durum_KOD = özDeğer.Geçmiş.pop()
        özDeğer.göndermek(b'\x7f' + özDeğer.metin().encode('utf-8'))
        return True

    def akış_tuş(özDeğer, basılanDeğer):
        karakter_verileri = tuş_Düzen.get(basılanDeğer, tuş_Düzen.get(basılanDeğer.lower()))
        if karakter_verileri is None:
            return False
        Önceki_öğe = özDeğer.metin()
        başJamo,ortaJamo,sonJamo = özDeğer.Durum_KOD
        Geçmiş = özDeğer.Geçmiş + [özDeğer.Durum_KOD]
        onaylanmış = ''
        if karakter_verileri in başJamoTablosu:
            if başJamo and ortaJamo and not sonJamo and karakter_verileri in sonJamoTablosu:
                sonJamo = karakter_verileri
            elif sonJamo and (sonJamo,karakter_verileri) in bileşikSonJamo:
                sonJamo = bileşikSonJamo[sonJamo,karakter_verileri]
            else:
                onaylanmış = Önceki_öğe
                başJamo,ortaJamo,sonJamo = karakter_verileri,'',''
                Geçmiş = [('','','')]
        elif sonJamo:
            sol,hak = sonJamoyuAyır.get(sonJamo, ('',sonJamo))
            özDeğer.Durum_KOD = başJamo,ortaJamo,sol
            onaylanmış = özDeğer.metin()
            başJamo,ortaJamo,sonJamo = hak,karakter_verileri,''
            Geçmiş = [('','',''),(hak,'','')]
        elif ortaJamo:
            if (ortaJamo,karakter_verileri) in bileşikOrtaJamo:
                ortaJamo = bileşikOrtaJamo[ortaJamo,karakter_verileri]
            else:
                onaylanmış = Önceki_öğe
                başJamo,ortaJamo,sonJamo = '',karakter_verileri,''
                Geçmiş = [('','','')]
        else:
            ortaJamo = karakter_verileri
        özDeğer.Durum_KOD = başJamo,ortaJamo,sonJamo
        özDeğer.Geçmiş = Geçmiş
        özDeğer.göndermek((b'\x7f' if Önceki_öğe else b'') + (onaylanmış+özDeğer.metin()).encode('utf-8'))
        return True
