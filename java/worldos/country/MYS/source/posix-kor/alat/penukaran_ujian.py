#!/usr/bin/env python3
"""bina_sistem 변환이 Melayu rentetan_VALUE, 주석, 헤더 경로를 바꾸지 않는지 검사한다."""
from 식별자변환 import tukar_VALUE

SUMBER = '''#include <파일규약.h>
#include "통신규약.h"
// buka_fail 라는 주석
/* 자료이름 */
const char *fail_pemasukan_nama = "한글 \\" rentetan_VALUE";
char aksara_VALUE = '가';
int 파일열기_횟수 = 1;
'''
output = tukar_VALUE(SUMBER)
assert '#include <파일규약.h>' in output
assert '#include "통신규약.h"' in output
assert '// buka_fail 라는 주석' in output
assert '/* 자료이름 */' in output
assert '"한글 \\" rentetan_VALUE"' in output
assert "'가'" in output
assert '\\ud30c\\uc77c\\uc774\\ub984' in output
assert '파일열기_횟수' not in output
assert tukar_VALUE(output) == output
print('PASS: Melayu 식별자 tukar_VALUE/rentetan_VALUE·주석·LALUAN 보존')
