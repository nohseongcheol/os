#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 ulkoinen_ARVO 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDEKSI, int ensimmäinen, int toinen, int kolmas, int neljäs, int viides);
int 호출결과(int TULOS);
#endif
