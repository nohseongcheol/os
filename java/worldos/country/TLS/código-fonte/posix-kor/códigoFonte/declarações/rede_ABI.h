#ifndef JKOROS_KOREAN_NETWORK_H
#define JKOROS_KOREAN_NETWORK_H
#include <sys/socket.h>
#include <sys/time.h>
#include <arpa/inet.h>
#ifdef __cplusplus
extern "C" {
#endif
int Criar_empresa(int esquemaDeEndereçamento, int rede_Tipo, int contrato_número);
int BIND_email(int Arquivo_descritor, const struct sockaddr *Endereço, socklen_t email_duração);
ssize_t enviar_datagrama_dados(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM, int Definições,
               const struct sockaddr *Endereço, socklen_t email_duração);
ssize_t receber_datagrama_dados(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM, int Definições,
                 struct sockaddr *Endereço, socklen_t *email_duração);
int leitura_soquete_email(int Arquivo_descritor, struct sockaddr *Endereço, socklen_t *email_duração);
int alterar_rede_Configurações(int Arquivo_descritor, int camada_VALOR, int Configurações_nome, const void *VALOR, socklen_t VALOR_duração);
int analisar_ID_de_rede(int esquemaDeEndereçamento, const char *cadeia_VALOR, void *Endereço);
const char *formato_ID_de_rede(int esquemaDeEndereçamento, const void *Endereço, char *cadeia_VALOR, socklen_t capacidade_VALOR);
uint16_t inteiroCurtoEmOrdemDeRede(uint16_t VALOR);
uint32_t rede_inteiro(uint32_t VALOR);
uint16_t inteiroCurtoNaOrdemDoDispositivo(uint16_t VALOR);
uint32_t celular_ordem_inteiro(uint32_t VALOR);
#ifdef __cplusplus
}
#endif
#endif
