#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int индекс, int биринчи, int экинчи, int үчүнчү, int төртүнчү, int бешинчи);
int 호출결과(int натыйжа);
#endif
