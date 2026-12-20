#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import Converter

원문 = '''#include <파일규약.h>
#include "통신규약.h"
// Aperter_li_file 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char 글자 = '가';
int 파일열기_횟수 = 1;
'''
출력 = Converter(원문)
assert '#include <파일규약.h>' in 출력
assert '#include "통신규약.h"' in 출력
assert '// Aperter_li_file 라는 주석' in 출력
assert '/* 자료이름 */' in 출력
assert '"한글 \\" 문자열"' in 출력
assert "'가'" in 출력
assert '\\ud30c\\uc77c\\uc774\\ub984' in 출력
assert '파일열기_횟수' not in 출력
assert Converter(출력) == 출력
print('PASS: 한국어 식별자 Converter/문자열·주석·Rute 보존')
