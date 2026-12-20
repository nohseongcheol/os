#ifndef nativo_usuário_Ligar_Cabeçalho
#define nativo_usuário_Ligar_Cabeçalho
#include <stdint.h>
#include <stddef.h>
// JKOROS ABI v1: x8=invocarRotina ÍNDICE, x0..x5=argumentos, x0=resultado/negativo_VALOR erro. Linux ABI 아님.
static inline intptr_t invocarCódigoDoUtilizador(uintptr_t ÍNDICE, uintptr_t primeiroOperando, uintptr_t SEGUNDO_operando, uintptr_t terceiroOperando,
                                uintptr_t quartoOperando, uintptr_t quintoOperando, uintptr_t sextoOperando) {
    register uintptr_t registro_zero __asm__("x0") = primeiroOperando;
    register uintptr_t primeiroRegisto __asm__("x1") = SEGUNDO_operando;
    register uintptr_t segundoRegisto __asm__("x2") = terceiroOperando;
    register uintptr_t terceiroRegisto __asm__("x3") = quartoOperando;
    register uintptr_t quartoRegisto __asm__("x4") = quintoOperando;
    register uintptr_t quintoRegisto __asm__("x5") = sextoOperando;
    register uintptr_t oitavoRegisto __asm__("x8") = ÍNDICE;
    __asm__ volatile("svc #0" : "+r"(registro_zero) : "r"(primeiroRegisto), "r"(segundoRegisto), "r"(terceiroRegisto), "r"(quartoRegisto), "r"(quintoRegisto), "r"(oitavoRegisto) : "memory", "cc");
    return (intptr_t)registro_zero;
}
static inline intptr_t tela_retângulo(unsigned coordenada_X, unsigned Y_coordenada, unsigned larguraPedida, unsigned solicitado_altura_VALOR, unsigned corRGB) {
    return invocarCódigoDoUtilizador(13, coordenada_X, Y_coordenada, corRGB, larguraPedida, solicitado_altura_VALOR, 0);
}
static inline intptr_t usuário_Memória_encerrar(uintptr_t extremoFinal) { return invocarCódigoDoUtilizador(8, extremoFinal, 0, 0, 0, 0, 0); }
static inline intptr_t lerLarguraDoEcrã(void) { return invocarCódigoDoUtilizador(22, 0, 0, 0, 0, 0, 0); }
static inline intptr_t leitura_tela_altura(void) { return invocarCódigoDoUtilizador(22, 1, 0, 0, 0, 0, 0); }
static inline intptr_t aguardarTeclaDoEcrã(void) {
    intptr_t resultado = invocarCódigoDoUtilizador(16, 0, 0, 0, 0, 0, 0);
    if (resultado < 0) return resultado;
    do { resultado = invocarCódigoDoUtilizador(16, 1, 0, 0, 0, 0, 0); } while (resultado == -11);
    invocarCódigoDoUtilizador(16, 2, 0, 0, 0, 0, 0);
    return resultado;
}
static inline intptr_t usuário_argumento_CONT_NÚM(void) { return invocarCódigoDoUtilizador(15, UINTPTR_MAX, 0, 0, 0, 0, 0); }
static inline intptr_t usuário_argumento(unsigned ÍNDICE, char *Conteúdo_VALOR, size_t Tamanho) {
    return invocarCódigoDoUtilizador(15, ÍNDICE, (uintptr_t)Conteúdo_VALOR, Tamanho, 0, 0, 0);
}
#endif
