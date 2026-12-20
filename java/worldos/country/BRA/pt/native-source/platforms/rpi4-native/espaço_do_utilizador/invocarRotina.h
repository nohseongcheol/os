#ifndef nativo_usuário_Ligar_Cabeçalho
#define nativo_usuário_Ligar_Cabeçalho
#include <stdint.h>
#include <stddef.h>
// JKOROS ABI v1: x8=invocarRotina ÍNDICE, x0..x5=argumentos, x0=resultado/negativo_VALOR erro. Linux ABI 아님.
static inline intptr_t invocarCódigoDoUsuário(uintptr_t ÍNDICE, uintptr_t primeiroOperando, uintptr_t SEGUNDO_operando, uintptr_t terceiroOperando,
                                uintptr_t quartoOperando, uintptr_t quintoOperando, uintptr_t sextoOperando) {
    register uintptr_t registro_zero __asm__("x0") = primeiroOperando;
    register uintptr_t primeiroRegistro __asm__("x1") = SEGUNDO_operando;
    register uintptr_t segundoRegistro __asm__("x2") = terceiroOperando;
    register uintptr_t terceiroRegistro __asm__("x3") = quartoOperando;
    register uintptr_t quartoRegistro __asm__("x4") = quintoOperando;
    register uintptr_t quintoRegistro __asm__("x5") = sextoOperando;
    register uintptr_t oitavoRegistro __asm__("x8") = ÍNDICE;
    __asm__ volatile("svc #0" : "+r"(registro_zero) : "r"(primeiroRegistro), "r"(segundoRegistro), "r"(terceiroRegistro), "r"(quartoRegistro), "r"(quintoRegistro), "r"(oitavoRegistro) : "memory", "cc");
    return (intptr_t)registro_zero;
}
static inline intptr_t tela_retângulo(unsigned coordenada_X, unsigned Y_coordenada, unsigned larguraPedida, unsigned solicitado_altura_VALOR, unsigned corRGB) {
    return invocarCódigoDoUsuário(13, coordenada_X, Y_coordenada, corRGB, larguraPedida, solicitado_altura_VALOR, 0);
}
static inline intptr_t usuário_Memória_encerrar(uintptr_t extremidadeFinal) { return invocarCódigoDoUsuário(8, extremidadeFinal, 0, 0, 0, 0, 0); }
static inline intptr_t lerLarguraDaTela(void) { return invocarCódigoDoUsuário(22, 0, 0, 0, 0, 0, 0); }
static inline intptr_t leitura_tela_altura(void) { return invocarCódigoDoUsuário(22, 1, 0, 0, 0, 0, 0); }
static inline intptr_t aguardarTeclaDaTela(void) {
    intptr_t resultado = invocarCódigoDoUsuário(16, 0, 0, 0, 0, 0, 0);
    if (resultado < 0) return resultado;
    do { resultado = invocarCódigoDoUsuário(16, 1, 0, 0, 0, 0, 0); } while (resultado == -11);
    invocarCódigoDoUsuário(16, 2, 0, 0, 0, 0, 0);
    return resultado;
}
static inline intptr_t usuário_argumento_CONT_NÚM(void) { return invocarCódigoDoUsuário(15, UINTPTR_MAX, 0, 0, 0, 0, 0); }
static inline intptr_t usuário_argumento(unsigned ÍNDICE, char *Conteúdo_VALOR, size_t Tamanho) {
    return invocarCódigoDoUsuário(15, ÍNDICE, (uintptr_t)Conteúdo_VALOR, Tamanho, 0, 0, 0);
}
#endif
