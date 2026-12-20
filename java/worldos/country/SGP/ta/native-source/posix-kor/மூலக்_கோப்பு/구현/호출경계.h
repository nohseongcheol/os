#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int அடைவு, int முதல், int இரண்டாம், int மூன்றாம், int நான்காம், int ஐந்தாம்);
int 호출결과(int அளவிடக்கூடியது);
#endif
