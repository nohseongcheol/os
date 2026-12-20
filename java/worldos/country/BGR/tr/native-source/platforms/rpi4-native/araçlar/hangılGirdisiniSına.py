#!/usr/bin/env python3
"""Composition/shortcut tests independent of a host input method."""
import unittest
from Masaüstü_Görünüm import klavye


class hangılGirdisiniSına(unittest.TestCase):
    def setUp(özDeğer):
        özDeğer.SMS_tampon = ''
        def göndermek(veri):
            for karakter_verileri in veri.decode('utf-8'):
                if karakter_verileri == '\x7f': özDeğer.SMS_tampon = özDeğer.SMS_tampon[:-1]
                else: özDeğer.SMS_tampon += karakter_verileri
        özDeğer.klavye_girdi = klavye(göndermek)

    def bas_tuş(özDeğer, simge_değer):
        özDeğer.klavye_girdi.basılanDeğer(True, simge_değer)
        özDeğer.klavye_girdi.basılanDeğer(False, simge_değer)

    def TÜR_alan(özDeğer, basılıTuşlar):
        for basılanDeğer in basılıTuşlar: özDeğer.bas_tuş(ord(basılanDeğer))

    def test_sözcükler(özDeğer):
        for basılıTuşlar,beklenen in [('gksrmf','한글'),('dkssudgktpdy','안녕하세요'),
                ('rhk','과'),('rhos','괜'),('dml','의'),('rkqt','값'),
                ('rkqtk','갑사'),('dkswdk','앉아'),('qkfrk','발가'),
                ('RkRnd','까꿍'),('Wkfqdk','짧아'),('dkflfkddms','아리랑은')]:
            with özDeğer.subTest(basılıTuşlar=basılıTuşlar):
                özDeğer.setUp(); özDeğer.bas_tuş(0xffc6); özDeğer.TÜR_alan(basılıTuşlar)
                özDeğer.assertEqual(özDeğer.SMS_tampon, beklenen)

    def test_önceki_karakteri_sil(özDeğer):
        özDeğer.bas_tuş(0xff31); özDeğer.TÜR_alan('dlfr')
        özDeğer.assertEqual(özDeğer.SMS_tampon,'읽')
        for beklenen in ('일','이','ㅇ',''):
            özDeğer.bas_tuş(0xff08); özDeğer.assertEqual(özDeğer.SMS_tampon,beklenen)
        özDeğer.TÜR_alan('gksk'); özDeğer.assertEqual(özDeğer.SMS_tampon,'bir')
        özDeğer.bas_tuş(0xff08); özDeğer.assertEqual(özDeğer.SMS_tampon,'하ㄴ')

    def test_kip_geçişini_yinele_ve_onayla(özDeğer):
        özDeğer.TÜR_alan('echo ')
        özDeğer.klavye_girdi.basılanDeğer(True,0xffe1)
        özDeğer.klavye_girdi.basılanDeğer(True,32); özDeğer.klavye_girdi.basılanDeğer(True,32)
        özDeğer.klavye_girdi.basılanDeğer(False,32); özDeğer.klavye_girdi.basılanDeğer(False,0xffe1)
        özDeğer.assertTrue(özDeğer.klavye_girdi.korece)
        özDeğer.TÜR_alan('gksrmf'); özDeğer.bas_tuş(0xff31); özDeğer.TÜR_alan(' English')
        özDeğer.assertEqual(özDeğer.SMS_tampon,'echo 한글 English')
        özDeğer.assertFalse(özDeğer.klavye_girdi.korece)
        özDeğer.bas_tuş(0xffc6); özDeğer.TÜR_alan('rk'); özDeğer.bas_tuş(0xff51)
        özDeğer.TÜR_alan('sk'); özDeğer.assertTrue(özDeğer.SMS_tampon.endswith('birinciİşlenen\x1b[D나'))

    def test_yapıştırmak_VE_UNICODE(özDeğer):
        özDeğer.bas_tuş(0xffc6); özDeğer.TÜR_alan('rk')
        özDeğer.klavye_girdi.pano_değer='yapıştırmak_değer'.encode()
        özDeğer.klavye_girdi.basılanDeğer(True,0xffe3); özDeğer.klavye_girdi.basılanDeğer(True,0xffe1)
        özDeğer.bas_tuş(ord('v'))
        özDeğer.klavye_girdi.basılanDeğer(False,0xffe1); özDeğer.klavye_girdi.basılanDeğer(False,0xffe3)
        özDeğer.bas_tuş(0x0100d55c); özDeğer.TÜR_alan('sk')
        özDeğer.assertEqual(özDeğer.SMS_tampon,'가붙여넣기한나')


if __name__ == '__main__': unittest.main()
