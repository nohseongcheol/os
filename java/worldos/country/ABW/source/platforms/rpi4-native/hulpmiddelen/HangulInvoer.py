"""Two-set Hangul composition for the native VNC-to-UART input bridge.

The pending character is visible in the guest editor. Replacing it uses that
editor's UTF-8 Backspace, so commit before cursor motion, shortcuts or a click.
No host input-method daemon or third-party Python package is required.
"""

tabelMetInitiëleJamo = 'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ'
tabelMetMedialeJamo = 'ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ'
tabelMetFinaleJamo = ' ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ'
toets_Indeling = dict(zip('rRseEfaqQtTdwWczxvgkoiOjpuPhynbml',
                'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅛㅜㅠㅡㅣ'))
samengesteldeMedialeJamo = {('ㅗ','ㅏ'):'ㅘ',('ㅗ','ㅐ'):'ㅙ',('ㅗ','ㅣ'):'ㅚ',
          ('ㅜ','ㅓ'):'ㅝ',('ㅜ','ㅔ'):'ㅞ',('ㅜ','ㅣ'):'ㅟ',('ㅡ','ㅣ'):'ㅢ'}
samengesteldeFinaleJamo = {('ㄱ','ㅅ'):'ㄳ',('ㄴ','ㅈ'):'ㄵ',('ㄴ','ㅎ'):'ㄶ',
          ('ㄹ','ㄱ'):'ㄺ',('ㄹ','ㅁ'):'ㄻ',('ㄹ','ㅂ'):'ㄼ',('ㄹ','ㅅ'):'ㄽ',
          ('ㄹ','ㅌ'):'ㄾ',('ㄹ','ㅍ'):'ㄿ',('ㄹ','ㅎ'):'ㅀ',('ㅂ','ㅅ'):'ㅄ'}
splitsFinaleJamo = {WAARDE: paar for paar,WAARDE in samengesteldeFinaleJamo.items()}


class stelHangulSamen:
    def __init__(eigenWaarde, e_mailen):
        eigenWaarde.e_mailen = e_mailen
        eigenWaarde.doorvoeren_samenstelling()

    def doorvoeren_samenstelling(eigenWaarde):
        eigenWaarde.Status_CODE = ('','','')
        eigenWaarde.Geschiedenis = []

    def tekst(eigenWaarde):
        initiëleJamo,medialeJamo,finaleJamo = eigenWaarde.Status_CODE
        if initiëleJamo and medialeJamo:
            return chr(0xac00 + (tabelMetInitiëleJamo.index(initiëleJamo)*21 + tabelMetMedialeJamo.index(medialeJamo))*28
                       + (tabelMetFinaleJamo.index(finaleJamo) if finaleJamo else 0))
        return initiëleJamo or medialeJamo

    def wisVorigTeken(eigenWaarde):
        if not eigenWaarde.Geschiedenis:
            return False
        eigenWaarde.Status_CODE = eigenWaarde.Geschiedenis.pop()
        eigenWaarde.e_mailen(b'\x7f' + eigenWaarde.tekst().encode('utf-8'))
        return True

    def feed_toets(eigenWaarde, ingedrukteWaarde):
        tekengegevens = toets_Indeling.get(ingedrukteWaarde, toets_Indeling.get(ingedrukteWaarde.lower()))
        if tekengegevens is None:
            return False
        Vorige_item = eigenWaarde.tekst()
        initiëleJamo,medialeJamo,finaleJamo = eigenWaarde.Status_CODE
        Geschiedenis = eigenWaarde.Geschiedenis + [eigenWaarde.Status_CODE]
        bevestigd = ''
        if tekengegevens in tabelMetInitiëleJamo:
            if initiëleJamo and medialeJamo and not finaleJamo and tekengegevens in tabelMetFinaleJamo:
                finaleJamo = tekengegevens
            elif finaleJamo and (finaleJamo,tekengegevens) in samengesteldeFinaleJamo:
                finaleJamo = samengesteldeFinaleJamo[finaleJamo,tekengegevens]
            else:
                bevestigd = Vorige_item
                initiëleJamo,medialeJamo,finaleJamo = tekengegevens,'',''
                Geschiedenis = [('','','')]
        elif finaleJamo:
            links,recht = splitsFinaleJamo.get(finaleJamo, ('',finaleJamo))
            eigenWaarde.Status_CODE = initiëleJamo,medialeJamo,links
            bevestigd = eigenWaarde.tekst()
            initiëleJamo,medialeJamo,finaleJamo = recht,tekengegevens,''
            Geschiedenis = [('','',''),(recht,'','')]
        elif medialeJamo:
            if (medialeJamo,tekengegevens) in samengesteldeMedialeJamo:
                medialeJamo = samengesteldeMedialeJamo[medialeJamo,tekengegevens]
            else:
                bevestigd = Vorige_item
                initiëleJamo,medialeJamo,finaleJamo = '',tekengegevens,''
                Geschiedenis = [('','','')]
        else:
            medialeJamo = tekengegevens
        eigenWaarde.Status_CODE = initiëleJamo,medialeJamo,finaleJamo
        eigenWaarde.Geschiedenis = Geschiedenis
        eigenWaarde.e_mailen((b'\x7f' if Vorige_item else b'') + (bevestigd+eigenWaarde.tekst()).encode('utf-8'))
        return True
