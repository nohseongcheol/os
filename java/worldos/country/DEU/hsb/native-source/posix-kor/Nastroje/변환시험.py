#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import 변환

Žórłowy_kod = '''#include <파일규약.h>
#include "통신규약.h"
// Dataju_wočinić 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char Znamješko = '가';
int 파일열기_횟수 = 1;
'''
Wudaće = 변환(Žórłowy_kod)
assert '#include <파일규약.h>' in Wudaće
assert '#include "통신규약.h"' in Wudaće
assert '// Dataju_wočinić 라는 주석' in Wudaće
assert '/* 자료이름 */' in Wudaće
assert '"한글 \\" 문자열"' in Wudaće
assert "'가'" in Wudaće
assert '\\ud30c\\uc77c\\uc774\\ub984' in Wudaće
assert '파일열기_횟수' not in Wudaće
assert 변환(Wudaće) == Wudaće
print('PASS: 한국어 식별자 변환/문자열·주석·경로 보존')
