#!/usr/bin/env python3
"""빌드 변환이 한국어 문자열, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import 변환

Žrědłowy_kod = '''#include <파일규약.h>
#include "통신규약.h"
// Dataju_wócyniś 라는 주석
/* 자료이름 */
const char *파일이름 = "한글 \\" 문자열";
char Znamuško = '가';
int 파일열기_횟수 = 1;
'''
Wudaśe = 변환(Žrědłowy_kod)
assert '#include <파일규약.h>' in Wudaśe
assert '#include "통신규약.h"' in Wudaśe
assert '// Dataju_wócyniś 라는 주석' in Wudaśe
assert '/* 자료이름 */' in Wudaśe
assert '"한글 \\" 문자열"' in Wudaśe
assert "'가'" in Wudaśe
assert '\\ud30c\\uc77c\\uc774\\ub984' in Wudaśe
assert '파일열기_횟수' not in Wudaśe
assert 변환(Wudaśe) == Wudaśe
print('PASS: 한국어 식별자 변환/문자열·주석·경로 보존')
