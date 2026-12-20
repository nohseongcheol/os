#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import Претвори

ИЗВОР = '''#include <파일규약.h>
#include "통신규약.h"
// Отвори_датотеку 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char Знак = '가';
int 파일열기_횟수 = 1;
'''
Излаз = Претвори(ИЗВОР)
assert '#include <파일규약.h>' in Излаз
assert '#include "통신규약.h"' in Излаз
assert '// Отвори_датотеку 라는 주석' in Излаз
assert '/* 자료이름 */' in Излаз
assert '"한글 \\" 문자열"' in Излаз
assert "'가'" in Излаз
assert '\\ud30c\\uc77c\\uc774\\ub984' in Излаз
assert '파일열기_횟수' not in Излаз
assert Претвори(Излаз) == Излаз
print('PASS: 한국어 식별자 Претвори/문자열·주석·ПУТАЊА 보존')
