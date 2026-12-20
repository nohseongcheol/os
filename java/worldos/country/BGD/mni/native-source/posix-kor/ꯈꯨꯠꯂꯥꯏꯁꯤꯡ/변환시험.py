#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import 변환

হৌরকফম_কোদ = '''#include <파일규약.h>
#include "통신규약.h"
// 파일열기 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char 글자 = '가';
int 파일열기_횟수 = 1;
'''
আউতপুত = 변환(হৌরকফম_কোদ)
assert '#include <파일규약.h>' in আউতপুত
assert '#include "통신규약.h"' in আউতপুত
assert '// 파일열기 라는 주석' in আউতপুত
assert '/* 자료이름 */' in আউতপুত
assert '"한글 \\" 문자열"' in আউতপুত
assert "'가'" in আউতপুত
assert '\\ud30c\\uc77c\\uc774\\ub984' in আউতপুত
assert '파일열기_횟수' not in আউতপুত
assert 변환(আউতপুত) == আউতপুত
print('PASS: 한국어 식별자 변환/문자열·주석·경로 보존')
