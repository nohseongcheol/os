#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import 변환

Kod_zdrzōdłowy = '''#include <파일규약.h>
#include "통신규약.h"
// Ôtwōrz_zbiōr 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char Znak = '가';
int 파일열기_횟수 = 1;
'''
Wychōd = 변환(Kod_zdrzōdłowy)
assert '#include <파일규약.h>' in Wychōd
assert '#include "통신규약.h"' in Wychōd
assert '// Ôtwōrz_zbiōr 라는 주석' in Wychōd
assert '/* 자료이름 */' in Wychōd
assert '"한글 \\" 문자열"' in Wychōd
assert "'가'" in Wychōd
assert '\\ud30c\\uc77c\\uc774\\ub984' in Wychōd
assert '파일열기_횟수' not in Wychōd
assert 변환(Wychōd) == Wychōd
print('PASS: 한국어 식별자 변환/문자열·주석·경로 보존')
