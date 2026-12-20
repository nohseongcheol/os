#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 внешний_ЗНАЧЕН 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int ИНДЕКС, int первыйПоПорядку, int второй, int третий, int четвёртый, int пятый);
int результатВызова(int результат);
#endif
