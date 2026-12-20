#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import Selket

Tangalt_taɣbalut = '''#include <파일규약.h>
#include "통신규약.h"
// Ldi_afaylu 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char Asekkil = '가';
int 파일열기_횟수 = 1;
'''
tuffɣa = Selket(Tangalt_taɣbalut)
assert '#include <파일규약.h>' in tuffɣa
assert '#include "통신규약.h"' in tuffɣa
assert '// Ldi_afaylu 라는 주석' in tuffɣa
assert '/* 자료이름 */' in tuffɣa
assert '"한글 \\" 문자열"' in tuffɣa
assert "'가'" in tuffɣa
assert '\\ud30c\\uc77c\\uc774\\ub984' in tuffɣa
assert '파일열기_횟수' not in tuffɣa
assert Selket(tuffɣa) == tuffɣa
print('PASS: 한국어 식별자 Selket/문자열·주석·Abrid 보존')
