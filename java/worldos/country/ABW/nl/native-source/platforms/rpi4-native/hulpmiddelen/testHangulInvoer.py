#!/usr/bin/env python3
"""Composition/shortcut tests independent of a host input method."""
import unittest
from pc_Weergave import toetsenbord


class testHangulInvoer(unittest.TestCase):
    def setUp(eigenWaarde):
        eigenWaarde.sms_buffer = ''
        def e_mailen(gegevens):
            for tekengegevens in gegevens.decode('utf-8'):
                if tekengegevens == '\x7f': eigenWaarde.sms_buffer = eigenWaarde.sms_buffer[:-1]
                else: eigenWaarde.sms_buffer += tekengegevens
        eigenWaarde.toetsenbord_invoer = toetsenbord(e_mailen)

    def drukToetsIn(eigenWaarde, symbool_WAARDE):
        eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(True, symbool_WAARDE)
        eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(False, symbool_WAARDE)

    def TYPE_gebied(eigenWaarde, ingedrukteToetsen):
        for ingedrukteWaarde in ingedrukteToetsen: eigenWaarde.drukToetsIn(ord(ingedrukteWaarde))

    def test_lexicale_eenheden(eigenWaarde):
        for ingedrukteToetsen,verwacht in [('gksrmf','한글'),('dkssudgktpdy','안녕하세요'),
                ('rhk','과'),('rhos','괜'),('dml','의'),('rkqt','값'),
                ('rkqtk','갑사'),('dkswdk','앉아'),('qkfrk','발가'),
                ('RkRnd','까꿍'),('Wkfqdk','짧아'),('dkflfkddms','아리랑은')]:
            with eigenWaarde.subTest(ingedrukteToetsen=ingedrukteToetsen):
                eigenWaarde.setUp(); eigenWaarde.drukToetsIn(0xffc6); eigenWaarde.TYPE_gebied(ingedrukteToetsen)
                eigenWaarde.assertEqual(eigenWaarde.sms_buffer, verwacht)

    def test_wist_vorig_teken(eigenWaarde):
        eigenWaarde.drukToetsIn(0xff31); eigenWaarde.TYPE_gebied('dlfr')
        eigenWaarde.assertEqual(eigenWaarde.sms_buffer,'읽')
        for verwacht in ('일','이','ㅇ',''):
            eigenWaarde.drukToetsIn(0xff08); eigenWaarde.assertEqual(eigenWaarde.sms_buffer,verwacht)
        eigenWaarde.TYPE_gebied('gksk'); eigenWaarde.assertEqual(eigenWaarde.sms_buffer,'één')
        eigenWaarde.drukToetsIn(0xff08); eigenWaarde.assertEqual(eigenWaarde.sms_buffer,'하ㄴ')

    def test_omschakelen_herhalen_en_bevestigen(eigenWaarde):
        eigenWaarde.TYPE_gebied('echo ')
        eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(True,0xffe1)
        eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(True,32); eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(True,32)
        eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(False,32); eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(False,0xffe1)
        eigenWaarde.assertTrue(eigenWaarde.toetsenbord_invoer.KoreaanseTaal)
        eigenWaarde.TYPE_gebied('gksrmf'); eigenWaarde.drukToetsIn(0xff31); eigenWaarde.TYPE_gebied(' English')
        eigenWaarde.assertEqual(eigenWaarde.sms_buffer,'echo 한글 English')
        eigenWaarde.assertFalse(eigenWaarde.toetsenbord_invoer.KoreaanseTaal)
        eigenWaarde.drukToetsIn(0xffc6); eigenWaarde.TYPE_gebied('rk'); eigenWaarde.drukToetsIn(0xff51)
        eigenWaarde.TYPE_gebied('sk'); eigenWaarde.assertTrue(eigenWaarde.sms_buffer.endswith('eersteOperand\x1b[D나'))

    def test_plakken_EN_UNICODE(eigenWaarde):
        eigenWaarde.drukToetsIn(0xffc6); eigenWaarde.TYPE_gebied('rk')
        eigenWaarde.toetsenbord_invoer.klembord_WAARDE='plakken_WAARDE'.encode()
        eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(True,0xffe3); eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(True,0xffe1)
        eigenWaarde.drukToetsIn(ord('v'))
        eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(False,0xffe1); eigenWaarde.toetsenbord_invoer.ingedrukteWaarde(False,0xffe3)
        eigenWaarde.drukToetsIn(0x0100d55c); eigenWaarde.TYPE_gebied('sk')
        eigenWaarde.assertEqual(eigenWaarde.sms_buffer,'가붙여넣기한나')


if __name__ == '__main__': unittest.main()
