#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 spoljni_VALUE 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int prvi, int drugi, int treći, int četvrti, int peti);
int 호출결과(int KR);
#endif
