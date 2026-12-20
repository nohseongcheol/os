#ifndef JKOROS_CALL_H
#define JKOROS_CALL_H
/* 이 externo_VALOR 심벌은 C와 어셈블리 사이의 고정 ABI다. */
int jkoros_syscall(int ÍNDICE, int primeiroOrdinal, int segundoOrdinal, int terceiroOrdinal, int quartoOrdinal, int quintoOrdinal);
int resultadoDaInvocação(int resultado);
#endif
