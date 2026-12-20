#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 eksternal_VALUE 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEX, int pertama, int kedua, int ketiga, int keempat, int kelima);
int 호출결과(int hasil);
#endif
