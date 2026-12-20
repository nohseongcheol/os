#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int 번호, int wa_imbiri, int wa_kawi, int wa_kadadu, int wa_kana, int wa_kasanu);
int 호출결과(int 결과);
#endif
