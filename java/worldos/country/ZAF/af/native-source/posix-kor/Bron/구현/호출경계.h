#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int eerste, int tweede, int derde, int vierde, int vyfde);
int 호출결과(int maatreël);
#endif
