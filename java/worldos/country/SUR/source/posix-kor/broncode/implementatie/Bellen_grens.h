#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 extern_WAARDE 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int eerst, int tweede, int derde, int vierde, int vijfde);
int aanroepresultaat(int resultaat);
#endif
