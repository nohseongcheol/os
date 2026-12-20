#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import Convertir

Sorga = '''#include <파일규약.h>
#include "통신규약.h"
// Dobrir_lo_fichièr 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char Caractèr = '가';
int 파일열기_횟수 = 1;
'''
Sortida = Convertir(Sorga)
assert '#include <파일규약.h>' in Sortida
assert '#include "통신규약.h"' in Sortida
assert '// Dobrir_lo_fichièr 라는 주석' in Sortida
assert '/* 자료이름 */' in Sortida
assert '"한글 \\" 문자열"' in Sortida
assert "'가'" in Sortida
assert '\\ud30c\\uc77c\\uc774\\ub984' in Sortida
assert '파일열기_횟수' not in Sortida
assert Convertir(Sortida) == Sortida
print('PASS: 한국어 식별자 Convertir/문자열·주석·CAMIN 보존')
