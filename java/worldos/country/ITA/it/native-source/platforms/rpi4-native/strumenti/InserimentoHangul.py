"""Two-set Hangul composition for the native VNC-to-UART input bridge.

The pending character is visible in the guest editor. Replacing it uses that
editor's UTF-8 Backspace, so commit before cursor motion, shortcuts or a click.
No host input-method daemon or third-party Python package is required.
"""

tabellaDelleConsonantiInizialiHangul = 'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ'
tabellaDelleVocaliMedianeHangul = 'ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ'
tabellaDelleConsonantiFinaliHangul = ' ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ'
tasto_Layout = dict(zip('rRseEfaqQtTdwWczxvgkoiOjpuPhynbml',
                'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅛㅜㅠㅡㅣ'))
vocaleMedianaCompostaHangul = {('ㅗ','ㅏ'):'ㅘ',('ㅗ','ㅐ'):'ㅙ',('ㅗ','ㅣ'):'ㅚ',
          ('ㅜ','ㅓ'):'ㅝ',('ㅜ','ㅔ'):'ㅞ',('ㅜ','ㅣ'):'ㅟ',('ㅡ','ㅣ'):'ㅢ'}
consonanteFinaleCompostaHangul = {('ㄱ','ㅅ'):'ㄳ',('ㄴ','ㅈ'):'ㄵ',('ㄴ','ㅎ'):'ㄶ',
          ('ㄹ','ㄱ'):'ㄺ',('ㄹ','ㅁ'):'ㄻ',('ㄹ','ㅂ'):'ㄼ',('ㄹ','ㅅ'):'ㄽ',
          ('ㄹ','ㅌ'):'ㄾ',('ㄹ','ㅍ'):'ㄿ',('ㄹ','ㅎ'):'ㅀ',('ㅂ','ㅅ'):'ㅄ'}
separaConsonanteFinaleHangul = {VALORE: paio for paio,VALORE in consonanteFinaleCompostaHangul.items()}


class componiHangul:
    def __init__(valoreProprioDellIstanza, inviare):
        valoreProprioDellIstanza.inviare = inviare
        valoreProprioDellIstanza.commit_composizione()

    def commit_composizione(valoreProprioDellIstanza):
        valoreProprioDellIstanza.codice_di_stato = ('','','')
        valoreProprioDellIstanza.Cronologia = []

    def testo(valoreProprioDellIstanza):
        consonanteInizialeHangul,vocaleMedianaHangul,consonanteFinaleHangul = valoreProprioDellIstanza.codice_di_stato
        if consonanteInizialeHangul and vocaleMedianaHangul:
            return chr(0xac00 + (tabellaDelleConsonantiInizialiHangul.index(consonanteInizialeHangul)*21 + tabellaDelleVocaliMedianeHangul.index(vocaleMedianaHangul))*28
                       + (tabellaDelleConsonantiFinaliHangul.index(consonanteFinaleHangul) if consonanteFinaleHangul else 0))
        return consonanteInizialeHangul or vocaleMedianaHangul

    def cancellaCaratterePrecedente(valoreProprioDellIstanza):
        if not valoreProprioDellIstanza.Cronologia:
            return False
        valoreProprioDellIstanza.codice_di_stato = valoreProprioDellIstanza.Cronologia.pop()
        valoreProprioDellIstanza.inviare(b'\x7f' + valoreProprioDellIstanza.testo().encode('utf-8'))
        return True

    def feed_tasto(valoreProprioDellIstanza, valoreDelTastoPremuto):
        dati_di_tipo_carattere = tasto_Layout.get(valoreDelTastoPremuto, tasto_Layout.get(valoreDelTastoPremuto.lower()))
        if dati_di_tipo_carattere is None:
            return False
        Indietro_articolo = valoreProprioDellIstanza.testo()
        consonanteInizialeHangul,vocaleMedianaHangul,consonanteFinaleHangul = valoreProprioDellIstanza.codice_di_stato
        Cronologia = valoreProprioDellIstanza.Cronologia + [valoreProprioDellIstanza.codice_di_stato]
        testoConfermato = ''
        if dati_di_tipo_carattere in tabellaDelleConsonantiInizialiHangul:
            if consonanteInizialeHangul and vocaleMedianaHangul and not consonanteFinaleHangul and dati_di_tipo_carattere in tabellaDelleConsonantiFinaliHangul:
                consonanteFinaleHangul = dati_di_tipo_carattere
            elif consonanteFinaleHangul and (consonanteFinaleHangul,dati_di_tipo_carattere) in consonanteFinaleCompostaHangul:
                consonanteFinaleHangul = consonanteFinaleCompostaHangul[consonanteFinaleHangul,dati_di_tipo_carattere]
            else:
                testoConfermato = Indietro_articolo
                consonanteInizialeHangul,vocaleMedianaHangul,consonanteFinaleHangul = dati_di_tipo_carattere,'',''
                Cronologia = [('','','')]
        elif consonanteFinaleHangul:
            sinistro,DESTRA = separaConsonanteFinaleHangul.get(consonanteFinaleHangul, ('',consonanteFinaleHangul))
            valoreProprioDellIstanza.codice_di_stato = consonanteInizialeHangul,vocaleMedianaHangul,sinistro
            testoConfermato = valoreProprioDellIstanza.testo()
            consonanteInizialeHangul,vocaleMedianaHangul,consonanteFinaleHangul = DESTRA,dati_di_tipo_carattere,''
            Cronologia = [('','',''),(DESTRA,'','')]
        elif vocaleMedianaHangul:
            if (vocaleMedianaHangul,dati_di_tipo_carattere) in vocaleMedianaCompostaHangul:
                vocaleMedianaHangul = vocaleMedianaCompostaHangul[vocaleMedianaHangul,dati_di_tipo_carattere]
            else:
                testoConfermato = Indietro_articolo
                consonanteInizialeHangul,vocaleMedianaHangul,consonanteFinaleHangul = '',dati_di_tipo_carattere,''
                Cronologia = [('','','')]
        else:
            vocaleMedianaHangul = dati_di_tipo_carattere
        valoreProprioDellIstanza.codice_di_stato = consonanteInizialeHangul,vocaleMedianaHangul,consonanteFinaleHangul
        valoreProprioDellIstanza.Cronologia = Cronologia
        valoreProprioDellIstanza.inviare((b'\x7f' if Indietro_articolo else b'') + (testoConfermato+valoreProprioDellIstanza.testo()).encode('utf-8'))
        return True
