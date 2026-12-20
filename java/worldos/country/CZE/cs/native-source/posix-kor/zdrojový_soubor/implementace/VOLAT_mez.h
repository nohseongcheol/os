#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 externí_HODNOTA 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int první, int druhý, int třetí, int čtvrtý, int pátý);
int 호출결과(int VÝSLEDEK);
#endif
