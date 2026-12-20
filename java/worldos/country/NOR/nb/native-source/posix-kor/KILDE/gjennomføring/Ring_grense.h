#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 ekstern_VERDI 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEKS, int første, int annen, int tredje, int fjerde, int femte);
int 호출결과(int KR);
#endif
