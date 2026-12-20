#!/usr/bin/env python3
"""Composition/shortcut tests independent of a host input method."""
import unittest
from iş_stoly_görkez import klawiatura


class 한글입력시험(unittest.TestCase):
    def setUp(자신):
        자신.SMS_bufer = ''
        def iber(maglumat):
            for nyşan_maglumat_4d9f8719 in maglumat.decode('utf-8'):
                if nyşan_maglumat_4d9f8719 == '\x7f': 자신.SMS_bufer = 자신.SMS_bufer[:-1]
                else: 자신.SMS_bufer += nyşan_maglumat_4d9f8719
        자신.klawiatura_girizmeklik = klawiatura(iber)

    def 글쇠누르기(자신, nyşan_baha):
        자신.klawiatura_girizmeklik.누름값(True, nyşan_baha)
        자신.klawiatura_girizmeklik.누름값(False, nyşan_baha)

    def ýaz_kategoriýa(자신, 누름열):
        for 누름값 in 누름열: 자신.글쇠누르기(ord(누름값))

    def test_söz(자신):
        for 누름열,예상결과 in [('gksrmf','한글'),('dkssudgktpdy','안녕하세요'),
                ('rhk','과'),('rhos','괜'),('dml','의'),('rkqt','값'),
                ('rkqtk','갑사'),('dkswdk','앉아'),('qkfrk','발가'),
                ('RkRnd','까꿍'),('Wkfqdk','짧아'),('dkflfkddms','아리랑은')]:
            with 자신.subTest(누름열=누름열):
                자신.setUp(); 자신.글쇠누르기(0xffc6); 자신.ýaz_kategoriýa(누름열)
                자신.assertEqual(자신.SMS_bufer, 예상결과)

    def test_앞글자지우기(자신):
        자신.글쇠누르기(0xff31); 자신.ýaz_kategoriýa('dlfr')
        자신.assertEqual(자신.SMS_bufer,'읽')
        for 예상결과 in ('일','이','ㅇ',''):
            자신.글쇠누르기(0xff08); 자신.assertEqual(자신.SMS_bufer,예상결과)
        자신.ýaz_kategoriýa('gksk'); 자신.assertEqual(자신.SMS_bufer,'bir')
        자신.글쇠누르기(0xff08); 자신.assertEqual(자신.SMS_bufer,'하ㄴ')

    def test_전환반복확정(자신):
        자신.ýaz_kategoriýa('echo ')
        자신.klawiatura_girizmeklik.누름값(True,0xffe1)
        자신.klawiatura_girizmeklik.누름값(True,32); 자신.klawiatura_girizmeklik.누름값(True,32)
        자신.klawiatura_girizmeklik.누름값(False,32); 자신.klawiatura_girizmeklik.누름값(False,0xffe1)
        자신.assertTrue(자신.klawiatura_girizmeklik.한글여부)
        자신.ýaz_kategoriýa('gksrmf'); 자신.글쇠누르기(0xff31); 자신.ýaz_kategoriýa(' English')
        자신.assertEqual(자신.SMS_bufer,'echo 한글 English')
        자신.assertFalse(자신.klawiatura_girizmeklik.한글여부)
        자신.글쇠누르기(0xffc6); 자신.ýaz_kategoriýa('rk'); 자신.글쇠누르기(0xff51)
        자신.ýaz_kategoriýa('sk'); 자신.assertTrue(자신.SMS_bufer.endswith('가\x1b[D나'))

    def test_붙이기유니코드(자신):
        자신.글쇠누르기(0xffc6); 자신.ýaz_kategoriýa('rk')
        자신.klawiatura_girizmeklik.çalşyk_buferi_baha='ýelme_baha'.encode()
        자신.klawiatura_girizmeklik.누름값(True,0xffe3); 자신.klawiatura_girizmeklik.누름값(True,0xffe1)
        자신.글쇠누르기(ord('v'))
        자신.klawiatura_girizmeklik.누름값(False,0xffe1); 자신.klawiatura_girizmeklik.누름값(False,0xffe3)
        자신.글쇠누르기(0x0100d55c); 자신.ýaz_kategoriýa('sk')
        자신.assertEqual(자신.SMS_bufer,'가붙여넣기한나')


if __name__ == '__main__': unittest.main()
