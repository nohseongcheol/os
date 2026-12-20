#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 외부 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int 번호, int kun_su_ou_klikli, int nnyɔn_su, int nsan_su, int nnan_su, int nnun_su);
int 호출결과(int 결과);
#endif
