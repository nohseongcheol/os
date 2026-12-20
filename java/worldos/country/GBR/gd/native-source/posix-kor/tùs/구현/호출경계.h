#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int a_chiad, int an_dara, int treas, int an_ceathramh, int còigeamh);
int 호출결과(int tomhas);
#endif
