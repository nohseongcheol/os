#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int ইনডেক্স, int পহিলা, int দ্বিতীয়, int তৃতীয়, int চতুৰ্থ, int পঞ্চম);
int 호출결과(int পৰিমাপ);
#endif
