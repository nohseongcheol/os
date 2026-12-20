#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 esterno_VALORE 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int INDICE, int primo, int secondo, int terzo, int quarto, int quinto);
int risultatoDellInvocazione(int risultato);
#endif
