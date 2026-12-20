#!/usr/bin/env python3
"""Composition/shortcut tests independent of a host input method."""
import unittest
from iş_masası_baxmaq import klaviatura


class 한글입력시험(unittest.TestCase):
    def setUp(자신):
        자신.SMS_bufer = ''
        def göndərmək(verilənlər):
            for simvol_verilənlər_4d9f8719 in verilənlər.decode('utf-8'):
                if simvol_verilənlər_4d9f8719 == '\x7f': 자신.SMS_bufer = 자신.SMS_bufer[:-1]
                else: 자신.SMS_bufer += simvol_verilənlər_4d9f8719
        자신.klaviatura_daxiletmə = klaviatura(göndərmək)

    def bas_Açar(자신, simvol_VALUE):
        자신.klaviatura_daxiletmə.누름값(True, simvol_VALUE)
        자신.klaviatura_daxiletmə.누름값(False, simvol_VALUE)

    def TYPE_sahə(자신, 누름열):
        for 누름값 in 누름열: 자신.bas_Açar(ord(누름값))

    def test_kəlmə(자신):
        for 누름열,예상결과 in [('gksrmf','한글'),('dkssudgktpdy','안녕하세요'),
                ('rhk','과'),('rhos','괜'),('dml','의'),('rkqt','값'),
                ('rkqtk','갑사'),('dkswdk','앉아'),('qkfrk','발가'),
                ('RkRnd','까꿍'),('Wkfqdk','짧아'),('dkflfkddms','아리랑은')]:
            with 자신.subTest(누름열=누름열):
                자신.setUp(); 자신.bas_Açar(0xffc6); 자신.TYPE_sahə(누름열)
                자신.assertEqual(자신.SMS_bufer, 예상결과)

    def test_앞글자지우기(자신):
        자신.bas_Açar(0xff31); 자신.TYPE_sahə('dlfr')
        자신.assertEqual(자신.SMS_bufer,'읽')
        for 예상결과 in ('일','이','ㅇ',''):
            자신.bas_Açar(0xff08); 자신.assertEqual(자신.SMS_bufer,예상결과)
        자신.TYPE_sahə('gksk'); 자신.assertEqual(자신.SMS_bufer,'bir')
        자신.bas_Açar(0xff08); 자신.assertEqual(자신.SMS_bufer,'하ㄴ')

    def test_전환반복확정(자신):
        자신.TYPE_sahə('echo ')
        자신.klaviatura_daxiletmə.누름값(True,0xffe1)
        자신.klaviatura_daxiletmə.누름값(True,32); 자신.klaviatura_daxiletmə.누름값(True,32)
        자신.klaviatura_daxiletmə.누름값(False,32); 자신.klaviatura_daxiletmə.누름값(False,0xffe1)
        자신.assertTrue(자신.klaviatura_daxiletmə.한글여부)
        자신.TYPE_sahə('gksrmf'); 자신.bas_Açar(0xff31); 자신.TYPE_sahə(' English')
        자신.assertEqual(자신.SMS_bufer,'echo 한글 English')
        자신.assertFalse(자신.klaviatura_daxiletmə.한글여부)
        자신.bas_Açar(0xffc6); 자신.TYPE_sahə('rk'); 자신.bas_Açar(0xff51)
        자신.TYPE_sahə('sk'); 자신.assertTrue(자신.SMS_bufer.endswith('가\x1b[D나'))

    def test_붙이기유니코드(자신):
        자신.bas_Açar(0xffc6); 자신.TYPE_sahə('rk')
        자신.klaviatura_daxiletmə.mübadilə_buferi_VALUE='əlavə_etmək_VALUE'.encode()
        자신.klaviatura_daxiletmə.누름값(True,0xffe3); 자신.klaviatura_daxiletmə.누름값(True,0xffe1)
        자신.bas_Açar(ord('v'))
        자신.klaviatura_daxiletmə.누름값(False,0xffe1); 자신.klaviatura_daxiletmə.누름값(False,0xffe3)
        자신.bas_Açar(0x0100d55c); 자신.TYPE_sahə('sk')
        자신.assertEqual(자신.SMS_bufer,'가붙여넣기한나')


if __name__ == '__main__': unittest.main()
