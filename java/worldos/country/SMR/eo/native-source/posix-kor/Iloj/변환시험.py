#!/usr/bin/env python3
"""빌드 변환이 한국어 signoĉeno, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import Konverti

FONTO = '''#include <파일규약.h>
#include "통신규약.h"
// Malfermi_dosieron 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" signoĉeno";
char signo = '가';
int 파일열기_횟수 = 1;
'''
Eligo = Konverti(FONTO)
assert '#include <파일규약.h>' in Eligo
assert '#include "통신규약.h"' in Eligo
assert '// Malfermi_dosieron 라는 주석' in Eligo
assert '/* 자료이름 */' in Eligo
assert '"한글 \\" signoĉeno"' in Eligo
assert "'가'" in Eligo
assert '\\ud30c\\uc77c\\uc774\\ub984' in Eligo
assert '파일열기_횟수' not in Eligo
assert Konverti(Eligo) == Eligo
print('PASS: 한국어 식별자 Konverti/signoĉeno·주석·Vojo 보존')
