#!/usr/bin/env python3
"""Composition/shortcut tests independent of a host input method."""
import unittest
from PC_Vista import tastiera


class VerificaInserimentoHangul(unittest.TestCase):
    def setUp(valoreProprioDellIstanza):
        valoreProprioDellIstanza.SMS_buffer = ''
        def inviare(dati):
            for dati_di_tipo_carattere in dati.decode('utf-8'):
                if dati_di_tipo_carattere == '\x7f': valoreProprioDellIstanza.SMS_buffer = valoreProprioDellIstanza.SMS_buffer[:-1]
                else: valoreProprioDellIstanza.SMS_buffer += dati_di_tipo_carattere
        valoreProprioDellIstanza.tastiera_voce = tastiera(inviare)

    def premiTasto(valoreProprioDellIstanza, simbolo_VALORE):
        valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(True, simbolo_VALORE)
        valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(False, simbolo_VALORE)

    def TIPO_area(valoreProprioDellIstanza, sequenzaDeiTastiPremuti):
        for valoreDelTastoPremuto in sequenzaDeiTastiPremuti: valoreProprioDellIstanza.premiTasto(ord(valoreDelTastoPremuto))

    def test_elementi_lessicali(valoreProprioDellIstanza):
        for sequenzaDeiTastiPremuti,risultatoAtteso in [('gksrmf','한글'),('dkssudgktpdy','안녕하세요'),
                ('rhk','과'),('rhos','괜'),('dml','의'),('rkqt','값'),
                ('rkqtk','갑사'),('dkswdk','앉아'),('qkfrk','발가'),
                ('RkRnd','까꿍'),('Wkfqdk','짧아'),('dkflfkddms','아리랑은')]:
            with valoreProprioDellIstanza.subTest(sequenzaDeiTastiPremuti=sequenzaDeiTastiPremuti):
                valoreProprioDellIstanza.setUp(); valoreProprioDellIstanza.premiTasto(0xffc6); valoreProprioDellIstanza.TIPO_area(sequenzaDeiTastiPremuti)
                valoreProprioDellIstanza.assertEqual(valoreProprioDellIstanza.SMS_buffer, risultatoAtteso)

    def test_cancella_il_carattere_precedente(valoreProprioDellIstanza):
        valoreProprioDellIstanza.premiTasto(0xff31); valoreProprioDellIstanza.TIPO_area('dlfr')
        valoreProprioDellIstanza.assertEqual(valoreProprioDellIstanza.SMS_buffer,'읽')
        for risultatoAtteso in ('일','이','ㅇ',''):
            valoreProprioDellIstanza.premiTasto(0xff08); valoreProprioDellIstanza.assertEqual(valoreProprioDellIstanza.SMS_buffer,risultatoAtteso)
        valoreProprioDellIstanza.TIPO_area('gksk'); valoreProprioDellIstanza.assertEqual(valoreProprioDellIstanza.SMS_buffer,'uno')
        valoreProprioDellIstanza.premiTasto(0xff08); valoreProprioDellIstanza.assertEqual(valoreProprioDellIstanza.SMS_buffer,'하ㄴ')

    def test_alterna_modalità_ripete_e_conferma(valoreProprioDellIstanza):
        valoreProprioDellIstanza.TIPO_area('echo ')
        valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(True,0xffe1)
        valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(True,32); valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(True,32)
        valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(False,32); valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(False,0xffe1)
        valoreProprioDellIstanza.assertTrue(valoreProprioDellIstanza.tastiera_voce.linguaCoreana)
        valoreProprioDellIstanza.TIPO_area('gksrmf'); valoreProprioDellIstanza.premiTasto(0xff31); valoreProprioDellIstanza.TIPO_area(' English')
        valoreProprioDellIstanza.assertEqual(valoreProprioDellIstanza.SMS_buffer,'echo 한글 English')
        valoreProprioDellIstanza.assertFalse(valoreProprioDellIstanza.tastiera_voce.linguaCoreana)
        valoreProprioDellIstanza.premiTasto(0xffc6); valoreProprioDellIstanza.TIPO_area('rk'); valoreProprioDellIstanza.premiTasto(0xff51)
        valoreProprioDellIstanza.TIPO_area('sk'); valoreProprioDellIstanza.assertTrue(valoreProprioDellIstanza.SMS_buffer.endswith('primoOperando\x1b[D나'))

    def test_incollare_E_UNICODE(valoreProprioDellIstanza):
        valoreProprioDellIstanza.premiTasto(0xffc6); valoreProprioDellIstanza.TIPO_area('rk')
        valoreProprioDellIstanza.tastiera_voce.Appunti_VALORE='incollare_VALORE'.encode()
        valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(True,0xffe3); valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(True,0xffe1)
        valoreProprioDellIstanza.premiTasto(ord('v'))
        valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(False,0xffe1); valoreProprioDellIstanza.tastiera_voce.valoreDelTastoPremuto(False,0xffe3)
        valoreProprioDellIstanza.premiTasto(0x0100d55c); valoreProprioDellIstanza.TIPO_area('sk')
        valoreProprioDellIstanza.assertEqual(valoreProprioDellIstanza.SMS_buffer,'가붙여넣기한나')


if __name__ == '__main__': unittest.main()
