#include <rede_ABI.h>
#include <errno.h>
#include "Ligar_limite.h"

int Criar_empresa(int esquemaDeEndereçamento, int rede_Tipo, int contrato_número) {
    return resultadoDaInvocação(jkoros_syscall(41, esquemaDeEndereçamento, rede_Tipo, contrato_número, 0, 0));
}
int BIND_email(int Arquivo_descritor, const struct sockaddr *Endereço, socklen_t email_duração) {
    return resultadoDaInvocação(jkoros_syscall(42, Arquivo_descritor, (int)Endereço, email_duração, 0, 0));
}
ssize_t enviar_datagrama_dados(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM, int Definições,
               const struct sockaddr *Endereço, socklen_t email_duração) {
    int solicitação[2] = {(int)Endereço, email_duração};
    return resultadoDaInvocação(jkoros_syscall(43, Arquivo_descritor, (int)dados, byte_CONT_NÚM, Definições, (int)solicitação));
}
ssize_t receber_datagrama_dados(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM, int Definições,
                 struct sockaddr *Endereço, socklen_t *email_duração) {
    int solicitação[2] = {(int)Endereço, (int)email_duração};
    return resultadoDaInvocação(jkoros_syscall(44, Arquivo_descritor, (int)dados, byte_CONT_NÚM, Definições, (int)solicitação));
}
int leitura_soquete_email(int Arquivo_descritor, struct sockaddr *Endereço, socklen_t *email_duração) {
    return resultadoDaInvocação(jkoros_syscall(45, Arquivo_descritor, (int)Endereço, (int)email_duração, 0, 0));
}
int alterar_rede_Configurações(int Arquivo_descritor, int camada_VALOR, int Configurações_nome, const void *VALOR, socklen_t VALOR_duração) {
    if (camada_VALOR != SOL_SOCKET || Configurações_nome != SO_RCVTIMEO) { errno = ENOPROTOOPT; return -1; }
    if (!VALOR) { errno = EFAULT; return -1; }
    if (VALOR_duração != sizeof(struct timeval)) { errno = EINVAL; return -1; }
    const struct timeval *valor_temporal = VALOR;
    if (valor_temporal->tv_sec < 0 || valor_temporal->tv_sec > 2 || valor_temporal->tv_usec < 0 || valor_temporal->tv_usec >= 1000000) {
        errno = EINVAL; return -1;
    }
    int milissegundos = valor_temporal->tv_sec * 1000 + (valor_temporal->tv_usec + 999) / 1000;
    return resultadoDaInvocação(jkoros_syscall(46, Arquivo_descritor, milissegundos, 0, 0, 0));
}
uint16_t inteiroCurtoEmOrdemDeRede(uint16_t VALOR) { return (VALOR << 8) | (VALOR >> 8); }
uint16_t inteiroCurtoNaOrdemDoDispositivo(uint16_t VALOR) { return inteiroCurtoEmOrdemDeRede(VALOR); }
uint32_t rede_inteiro(uint32_t VALOR) {
    return (VALOR << 24) | ((VALOR << 8) & 0xff0000U) | ((VALOR >> 8) & 0xff00U) | (VALOR >> 24);
}
uint32_t celular_ordem_inteiro(uint32_t VALOR) { return rede_inteiro(VALOR); }
int analisar_ID_de_rede(int esquemaDeEndereçamento, const char *cadeia_VALOR, void *Endereço) {
    if (esquemaDeEndereçamento != AF_INET) { errno = EAFNOSUPPORT; return -1; }
    if (!cadeia_VALOR || !Endereço) { errno = EFAULT; return -1; }
    unsigned char valorTemporário[4];
    for (int slot_entrada = 0; slot_entrada < 4; slot_entrada++) {
        int VALOR = 0, dígitos = 0;
        const char *iniciar = cadeia_VALOR;
        while (*cadeia_VALOR >= '0' && *cadeia_VALOR <= '9') {
            if (++dígitos > 3) return 0;
            VALOR = VALOR * 10 + *cadeia_VALOR++ - '0';
        }
        if (!dígitos || VALOR > 255 || (dígitos > 1 && *iniciar == '0')) return 0;
        valorTemporário[slot_entrada] = VALOR;
        if (slot_entrada < 3) { if (*cadeia_VALOR++ != '.') return 0; }
        else if (*cadeia_VALOR) return 0;
    }
    for (int slot_entrada = 0; slot_entrada < 4; slot_entrada++) ((unsigned char *)Endereço)[slot_entrada] = valorTemporário[slot_entrada];
    return 1;
}
const char *formato_ID_de_rede(int esquemaDeEndereçamento, const void *Endereço, char *cadeia_VALOR, socklen_t capacidade_VALOR) {
    if (esquemaDeEndereçamento != AF_INET) { errno = EAFNOSUPPORT; return 0; }
    if (!Endereço || !cadeia_VALOR) { errno = EFAULT; return 0; }
    const unsigned char *número = Endereço;
    char valorTemporário[16]; unsigned int duração_VALOR = 0;
    for (int slot_entrada = 0; slot_entrada < 4; slot_entrada++) {
        unsigned int VALOR = número[slot_entrada];
        if (VALOR >= 100) valorTemporário[duração_VALOR++] = '0' + VALOR / 100;
        if (VALOR >= 10) valorTemporário[duração_VALOR++] = '0' + VALOR / 10 % 10;
        valorTemporário[duração_VALOR++] = '0' + VALOR % 10;
        if (slot_entrada < 3) valorTemporário[duração_VALOR++] = '.';
    }
    valorTemporário[duração_VALOR++] = 0;
    if (capacidade_VALOR < duração_VALOR) { errno = ENOSPC; return 0; }
    for (unsigned int slot_entrada = 0; slot_entrada < duração_VALOR; slot_entrada++) cadeia_VALOR[slot_entrada] = valorTemporário[slot_entrada];
    return cadeia_VALOR;
}

int socket(int esquemaDeEndereçamento, int rede_Tipo, int contrato_número) {
    return Criar_empresa(esquemaDeEndereçamento, rede_Tipo, contrato_número);
}
int bind(int Arquivo_descritor, const struct sockaddr *Endereço, socklen_t email_duração) {
    return BIND_email(Arquivo_descritor, Endereço, email_duração);
}
ssize_t sendto(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM, int Definições,
               const struct sockaddr *Endereço, socklen_t email_duração) {
    return enviar_datagrama_dados(Arquivo_descritor, dados, byte_CONT_NÚM, Definições, Endereço, email_duração);
}
ssize_t recvfrom(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM, int Definições,
                 struct sockaddr *Endereço, socklen_t *email_duração) {
    return receber_datagrama_dados(Arquivo_descritor, dados, byte_CONT_NÚM, Definições, Endereço, email_duração);
}
int getsockname(int Arquivo_descritor, struct sockaddr *Endereço, socklen_t *email_duração) {
    return leitura_soquete_email(Arquivo_descritor, Endereço, email_duração);
}
int setsockopt(int Arquivo_descritor, int camada_VALOR, int Configurações_nome, const void *VALOR, socklen_t VALOR_duração) {
    return alterar_rede_Configurações(Arquivo_descritor, camada_VALOR, Configurações_nome, VALOR, VALOR_duração);
}
int inet_pton(int esquemaDeEndereçamento, const char *cadeia_VALOR, void *Endereço) {
    return analisar_ID_de_rede(esquemaDeEndereçamento, cadeia_VALOR, Endereço);
}
const char *inet_ntop(int esquemaDeEndereçamento, const void *Endereço, char *cadeia_VALOR, socklen_t capacidade_VALOR) {
    return formato_ID_de_rede(esquemaDeEndereçamento, Endereço, cadeia_VALOR, capacidade_VALOR);
}
uint16_t htons(uint16_t VALOR) {
    return inteiroCurtoEmOrdemDeRede(VALOR);
}
uint32_t htonl(uint32_t VALOR) {
    return rede_inteiro(VALOR);
}
uint16_t ntohs(uint16_t VALOR) {
    return inteiroCurtoNaOrdemDoDispositivo(VALOR);
}
uint32_t ntohl(uint32_t VALOR) {
    return celular_ordem_inteiro(VALOR);
}
