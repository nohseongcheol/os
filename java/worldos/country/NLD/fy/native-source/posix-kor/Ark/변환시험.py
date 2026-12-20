#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import 변환

Boarne_koade = '''#include <파일규약.h>
#include "통신규약.h"
// Iepenje_triem 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char Teken = '가';
int 파일열기_횟수 = 1;
'''
Utkomst = 변환(Boarne_koade)
assert '#include <파일규약.h>' in Utkomst
assert '#include "통신규약.h"' in Utkomst
assert '// Iepenje_triem 라는 주석' in Utkomst
assert '/* 자료이름 */' in Utkomst
assert '"한글 \\" 문자열"' in Utkomst
assert "'가'" in Utkomst
assert '\\ud30c\\uc77c\\uc774\\ub984' in Utkomst
assert '파일열기_횟수' not in Utkomst
assert 변환(Utkomst) == Utkomst
print('PASS: 한국어 식별자 변환/문자열·주석·경로 보존')
