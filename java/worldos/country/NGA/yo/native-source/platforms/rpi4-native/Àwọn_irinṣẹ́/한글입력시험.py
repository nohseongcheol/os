#!/usr/bin/env python3
"""Composition/shortcut tests independent of a host input method."""
import unittest
from àtẹ_iṣẹ́_wo import àtẹ_ìtẹ̀wé


class 한글입력시험(unittest.TestCase):
    def setUp(자신):
        자신.SMS_àká = ''
        def í_meèlì(détà):
            for ẹyọ_ọ̀rọ̀_détà in détà.decode('utf-8'):
                if ẹyọ_ọ̀rọ̀_détà == '\x7f': 자신.SMS_àká = 자신.SMS_àká[:-1]
                else: 자신.SMS_àká += ẹyọ_ọ̀rọ̀_détà
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé = àtẹ_ìtẹ̀wé(í_meèlì)

    def 글쇠누르기(자신, àmì_iye):
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(True, àmì_iye)
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(False, àmì_iye)

    def irú_ìsọ̀rí(자신, 누름열):
        for 누름값 in 누름열: 자신.글쇠누르기(ord(누름값))

    def test_ó̩ró̩gbólóhùn_kan(자신):
        for 누름열,예상결과 in [('gksrmf','한글'),('dkssudgktpdy','안녕하세요'),
                ('rhk','과'),('rhos','괜'),('dml','의'),('rkqt','값'),
                ('rkqtk','갑사'),('dkswdk','앉아'),('qkfrk','발가'),
                ('RkRnd','까꿍'),('Wkfqdk','짧아'),('dkflfkddms','아리랑은')]:
            with 자신.subTest(누름열=누름열):
                자신.setUp(); 자신.글쇠누르기(0xffc6); 자신.irú_ìsọ̀rí(누름열)
                자신.assertEqual(자신.SMS_àká, 예상결과)

    def test_앞글자지우기(자신):
        자신.글쇠누르기(0xff31); 자신.irú_ìsọ̀rí('dlfr')
        자신.assertEqual(자신.SMS_àká,'읽')
        for 예상결과 in ('일','이','ㅇ',''):
            자신.글쇠누르기(0xff08); 자신.assertEqual(자신.SMS_àká,예상결과)
        자신.irú_ìsọ̀rí('gksk'); 자신.assertEqual(자신.SMS_àká,'ọ̀kan')
        자신.글쇠누르기(0xff08); 자신.assertEqual(자신.SMS_àká,'하ㄴ')

    def test_전환반복확정(자신):
        자신.irú_ìsọ̀rí('echo ')
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(True,0xffe1)
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(True,32); 자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(True,32)
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(False,32); 자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(False,0xffe1)
        자신.assertTrue(자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.한글여부)
        자신.irú_ìsọ̀rí('gksrmf'); 자신.글쇠누르기(0xff31); 자신.irú_ìsọ̀rí(' English')
        자신.assertEqual(자신.SMS_àká,'echo 한글 English')
        자신.assertFalse(자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.한글여부)
        자신.글쇠누르기(0xffc6); 자신.irú_ìsọ̀rí('rk'); 자신.글쇠누르기(0xff51)
        자신.irú_ìsọ̀rí('sk'); 자신.assertTrue(자신.SMS_àká.endswith('가\x1b[D나'))

    def test_붙이기유니코드(자신):
        자신.글쇠누르기(0xffc6); 자신.irú_ìsọ̀rí('rk')
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.aka_ọlọ́pọ́n_iye='lẹ_iye'.encode()
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(True,0xffe3); 자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(True,0xffe1)
        자신.글쇠누르기(ord('v'))
        자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(False,0xffe1); 자신.àtẹ_ìtẹ̀wé_ìgbéwọlé.누름값(False,0xffe3)
        자신.글쇠누르기(0x0100d55c); 자신.irú_ìsọ̀rí('sk')
        자신.assertEqual(자신.SMS_àká,'가붙여넣기한나')


if __name__ == '__main__': unittest.main()
