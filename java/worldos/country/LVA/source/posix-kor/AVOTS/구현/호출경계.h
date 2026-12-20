#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 ārējs_VALUE 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int pirmais, int otrais, int trešais, int ceturtais, int piektais);
int 호출결과(int mērs);
#endif
