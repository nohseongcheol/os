#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int 번호, int di_promer, int di_dos, int di_tres, int di_kuater, int di_sinku);
int 호출결과(int resultado);
#endif
