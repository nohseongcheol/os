#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 външен_стойност 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int индекс, int първи, int втори, int трети, int четвърти, int пети);
int 호출결과(int РЕЗУЛТАТ);
#endif
