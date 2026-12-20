#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 dış_değer 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int Dizin, int birinci, int ikinci, int üçüncü, int dördüncü, int beşinci);
int çağrı_KR(int sonuç);
#endif
