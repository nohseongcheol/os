#!/usr/bin/env python3
"""Composition/shortcut tests independent of a host input method."""
import unittest
from desktop_Exibir import teclado


class TesteDeEntradaEmHangul(unittest.TestCase):
    def setUp(valorPróprioDaInstância):
        valorPróprioDaInstância.SMS_buffer = ''
        def enviar(dados):
            for dados_de_caractere in dados.decode('utf-8'):
                if dados_de_caractere == '\x7f': valorPróprioDaInstância.SMS_buffer = valorPróprioDaInstância.SMS_buffer[:-1]
                else: valorPróprioDaInstância.SMS_buffer += dados_de_caractere
        valorPróprioDaInstância.teclado_entrada = teclado(enviar)

    def premirTecla(valorPróprioDaInstância, símbolo_VALOR):
        valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(True, símbolo_VALOR)
        valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(False, símbolo_VALOR)

    def TIPO_área(valorPróprioDaInstância, sequênciaDeTeclasPremidas):
        for valorDaTeclaPremida in sequênciaDeTeclasPremidas: valorPróprioDaInstância.premirTecla(ord(valorDaTeclaPremida))

    def test_palavras_do_analisador(valorPróprioDaInstância):
        for sequênciaDeTeclasPremidas,resultadoEsperado in [('gksrmf','한글'),('dkssudgktpdy','안녕하세요'),
                ('rhk','과'),('rhos','괜'),('dml','의'),('rkqt','값'),
                ('rkqtk','갑사'),('dkswdk','앉아'),('qkfrk','발가'),
                ('RkRnd','까꿍'),('Wkfqdk','짧아'),('dkflfkddms','아리랑은')]:
            with valorPróprioDaInstância.subTest(sequênciaDeTeclasPremidas=sequênciaDeTeclasPremidas):
                valorPróprioDaInstância.setUp(); valorPróprioDaInstância.premirTecla(0xffc6); valorPróprioDaInstância.TIPO_área(sequênciaDeTeclasPremidas)
                valorPróprioDaInstância.assertEqual(valorPróprioDaInstância.SMS_buffer, resultadoEsperado)

    def test_apagar_carácter_anterior(valorPróprioDaInstância):
        valorPróprioDaInstância.premirTecla(0xff31); valorPróprioDaInstância.TIPO_área('dlfr')
        valorPróprioDaInstância.assertEqual(valorPróprioDaInstância.SMS_buffer,'읽')
        for resultadoEsperado in ('일','이','ㅇ',''):
            valorPróprioDaInstância.premirTecla(0xff08); valorPróprioDaInstância.assertEqual(valorPróprioDaInstância.SMS_buffer,resultadoEsperado)
        valorPróprioDaInstância.TIPO_área('gksk'); valorPróprioDaInstância.assertEqual(valorPróprioDaInstância.SMS_buffer,'valorUm')
        valorPróprioDaInstância.premirTecla(0xff08); valorPróprioDaInstância.assertEqual(valorPróprioDaInstância.SMS_buffer,'하ㄴ')

    def test_alternar_modo_repetir_e_confirmar(valorPróprioDaInstância):
        valorPróprioDaInstância.TIPO_área('echo ')
        valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(True,0xffe1)
        valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(True,32); valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(True,32)
        valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(False,32); valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(False,0xffe1)
        valorPróprioDaInstância.assertTrue(valorPróprioDaInstância.teclado_entrada.idiomaCoreano)
        valorPróprioDaInstância.TIPO_área('gksrmf'); valorPróprioDaInstância.premirTecla(0xff31); valorPróprioDaInstância.TIPO_área(' English')
        valorPróprioDaInstância.assertEqual(valorPróprioDaInstância.SMS_buffer,'echo 한글 English')
        valorPróprioDaInstância.assertFalse(valorPróprioDaInstância.teclado_entrada.idiomaCoreano)
        valorPróprioDaInstância.premirTecla(0xffc6); valorPróprioDaInstância.TIPO_área('rk'); valorPróprioDaInstância.premirTecla(0xff51)
        valorPróprioDaInstância.TIPO_área('sk'); valorPróprioDaInstância.assertTrue(valorPróprioDaInstância.SMS_buffer.endswith('primeiroOperando\x1b[D나'))

    def teste_colar_E_UNICODE(valorPróprioDaInstância):
        valorPróprioDaInstância.premirTecla(0xffc6); valorPróprioDaInstância.TIPO_área('rk')
        valorPróprioDaInstância.teclado_entrada.área_de_transferência_VALOR='colar_VALOR'.encode()
        valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(True,0xffe3); valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(True,0xffe1)
        valorPróprioDaInstância.premirTecla(ord('v'))
        valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(False,0xffe1); valorPróprioDaInstância.teclado_entrada.valorDaTeclaPremida(False,0xffe3)
        valorPróprioDaInstância.premirTecla(0x0100d55c); valorPróprioDaInstância.TIPO_área('sk')
        valorPróprioDaInstância.assertEqual(valorPróprioDaInstância.SMS_buffer,'가붙여넣기한나')


if __name__ == '__main__': unittest.main()
