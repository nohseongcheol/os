"""Two-set Hangul composition for the native VNC-to-UART input bridge.

The pending character is visible in the guest editor. Replacing it uses that
editor's UTF-8 Backspace, so commit before cursor motion, shortcuts or a click.
No host input-method daemon or third-party Python package is required.
"""

tabelaDeConsoantesIniciaisHangul = 'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎ'
tabelaDeVogaisMediaisHangul = 'ㅏㅐㅑㅒㅓㅔㅕㅖㅗㅘㅙㅚㅛㅜㅝㅞㅟㅠㅡㅢㅣ'
tabelaDeConsoantesFinaisHangul = ' ㄱㄲㄳㄴㄵㄶㄷㄹㄺㄻㄼㄽㄾㄿㅀㅁㅂㅄㅅㅆㅇㅈㅊㅋㅌㅍㅎ'
Chave_Layout = dict(zip('rRseEfaqQtTdwWczxvgkoiOjpuPhynbml',
                'ㄱㄲㄴㄷㄸㄹㅁㅂㅃㅅㅆㅇㅈㅉㅊㅋㅌㅍㅎㅏㅐㅑㅒㅓㅔㅕㅖㅗㅛㅜㅠㅡㅣ'))
vogalMedialCompostaHangul = {('ㅗ','ㅏ'):'ㅘ',('ㅗ','ㅐ'):'ㅙ',('ㅗ','ㅣ'):'ㅚ',
          ('ㅜ','ㅓ'):'ㅝ',('ㅜ','ㅔ'):'ㅞ',('ㅜ','ㅣ'):'ㅟ',('ㅡ','ㅣ'):'ㅢ'}
consoanteFinalCompostaHangul = {('ㄱ','ㅅ'):'ㄳ',('ㄴ','ㅈ'):'ㄵ',('ㄴ','ㅎ'):'ㄶ',
          ('ㄹ','ㄱ'):'ㄺ',('ㄹ','ㅁ'):'ㄻ',('ㄹ','ㅂ'):'ㄼ',('ㄹ','ㅅ'):'ㄽ',
          ('ㄹ','ㅌ'):'ㄾ',('ㄹ','ㅍ'):'ㄿ',('ㄹ','ㅎ'):'ㅀ',('ㅂ','ㅅ'):'ㅄ'}
separarConsoanteFinalHangul = {VALOR: umPar for umPar,VALOR in consoanteFinalCompostaHangul.items()}


class comporHangul:
    def __init__(valorPróprioDaInstância, enviar):
        valorPróprioDaInstância.enviar = enviar
        valorPróprioDaInstância.commit_composição()

    def commit_composição(valorPróprioDaInstância):
        valorPróprioDaInstância.código_de_estado = ('','','')
        valorPróprioDaInstância.Histórico = []

    def texto(valorPróprioDaInstância):
        consoanteInicialHangul,vogalMedialHangul,consoanteFinalHangul = valorPróprioDaInstância.código_de_estado
        if consoanteInicialHangul and vogalMedialHangul:
            return chr(0xac00 + (tabelaDeConsoantesIniciaisHangul.index(consoanteInicialHangul)*21 + tabelaDeVogaisMediaisHangul.index(vogalMedialHangul))*28
                       + (tabelaDeConsoantesFinaisHangul.index(consoanteFinalHangul) if consoanteFinalHangul else 0))
        return consoanteInicialHangul or vogalMedialHangul

    def apagarCaractereAnterior(valorPróprioDaInstância):
        if not valorPróprioDaInstância.Histórico:
            return False
        valorPróprioDaInstância.código_de_estado = valorPróprioDaInstância.Histórico.pop()
        valorPróprioDaInstância.enviar(b'\x7f' + valorPróprioDaInstância.texto().encode('utf-8'))
        return True

    def feed_Chave(valorPróprioDaInstância, valorDaTeclaPressionada):
        dados_de_caractere = Chave_Layout.get(valorDaTeclaPressionada, Chave_Layout.get(valorDaTeclaPressionada.lower()))
        if dados_de_caractere is None:
            return False
        Anterior_item = valorPróprioDaInstância.texto()
        consoanteInicialHangul,vogalMedialHangul,consoanteFinalHangul = valorPróprioDaInstância.código_de_estado
        Histórico = valorPróprioDaInstância.Histórico + [valorPróprioDaInstância.código_de_estado]
        textoConfirmado = ''
        if dados_de_caractere in tabelaDeConsoantesIniciaisHangul:
            if consoanteInicialHangul and vogalMedialHangul and not consoanteFinalHangul and dados_de_caractere in tabelaDeConsoantesFinaisHangul:
                consoanteFinalHangul = dados_de_caractere
            elif consoanteFinalHangul and (consoanteFinalHangul,dados_de_caractere) in consoanteFinalCompostaHangul:
                consoanteFinalHangul = consoanteFinalCompostaHangul[consoanteFinalHangul,dados_de_caractere]
            else:
                textoConfirmado = Anterior_item
                consoanteInicialHangul,vogalMedialHangul,consoanteFinalHangul = dados_de_caractere,'',''
                Histórico = [('','','')]
        elif consoanteFinalHangul:
            ladoEsquerdo,DIREITA = separarConsoanteFinalHangul.get(consoanteFinalHangul, ('',consoanteFinalHangul))
            valorPróprioDaInstância.código_de_estado = consoanteInicialHangul,vogalMedialHangul,ladoEsquerdo
            textoConfirmado = valorPróprioDaInstância.texto()
            consoanteInicialHangul,vogalMedialHangul,consoanteFinalHangul = DIREITA,dados_de_caractere,''
            Histórico = [('','',''),(DIREITA,'','')]
        elif vogalMedialHangul:
            if (vogalMedialHangul,dados_de_caractere) in vogalMedialCompostaHangul:
                vogalMedialHangul = vogalMedialCompostaHangul[vogalMedialHangul,dados_de_caractere]
            else:
                textoConfirmado = Anterior_item
                consoanteInicialHangul,vogalMedialHangul,consoanteFinalHangul = '',dados_de_caractere,''
                Histórico = [('','','')]
        else:
            vogalMedialHangul = dados_de_caractere
        valorPróprioDaInstância.código_de_estado = consoanteInicialHangul,vogalMedialHangul,consoanteFinalHangul
        valorPróprioDaInstância.Histórico = Histórico
        valorPróprioDaInstância.enviar((b'\x7f' if Anterior_item else b'') + (textoConfirmado+valorPróprioDaInstância.texto()).encode('utf-8'))
        return True
