#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 ekstern_VALUE 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int første, int andre, int tredje, int fjerde, int femte);
int 호출결과(int forretningsmål);
#endif
