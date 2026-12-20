// 동일 Português 헤더를 사용하는 별도 EL0 biblioteca. kernel_VALOR 직접 호출판과 혼합 valorProibido.
#include "Arquivo_ABI.h"
#include "invocarRotina.h"
#include "rede_ABI.h"
static int código_de_erro;
int *pk_errno_location(void) { return &código_de_erro; }
static intptr_t jáVerificado(intptr_t resultado) { if (resultado < 0) { código_de_erro = -resultado; return -1; } return resultado; }
int pk_open(const char *caminho, int abrir_Configurações, ...) { return jáVerificado(invocarCódigoDoUtilizador(3, (uintptr_t)caminho, abrir_Configurações, 0, 0, 0, 0)); }
tipoDoResultadoDeEntradaSaída pk_read(int Arquivo_descritor, void *dados_cargo, size_t n) { return jáVerificado(invocarCódigoDoUtilizador(2, Arquivo_descritor, (uintptr_t)dados_cargo, n, 0, 0, 0)); }
tipoDoResultadoDeEntradaSaída pk_write(int Arquivo_descritor, const void *dados_cargo, size_t n) { return jáVerificado(invocarCódigoDoUtilizador(1, Arquivo_descritor, (uintptr_t)dados_cargo, n, 0, 0, 0)); }
int pk_close(int Arquivo_descritor) { return jáVerificado(invocarCódigoDoUtilizador(4, Arquivo_descritor, 0, 0, 0, 0, 0)); }
Arquivo_DESLOC_TIPO pk_lseek(int Arquivo_descritor, Arquivo_DESLOC_TIPO DESLOC_VALOR, int busca_origem) { return jáVerificado(invocarCódigoDoUtilizador(5, Arquivo_descritor, DESLOC_VALOR, busca_origem, 0, 0, 0)); }
int pk_unlink(const char *caminho) { return jáVerificado(invocarCódigoDoUtilizador(11, (uintptr_t)caminho, 0, 0, 0, 0, 0)); }
int pk_ftruncate(int Arquivo_descritor, Arquivo_DESLOC_TIPO Tamanho) { return jáVerificado(invocarCódigoDoUtilizador(10, Arquivo_descritor, Tamanho, 0, 0, 0, 0)); }
int pk_fsync(int Arquivo_descritor) { return jáVerificado(invocarCódigoDoUtilizador(12, Arquivo_descritor, 0, 0, 0, 0, 0)); }
int pk_size(int Arquivo_descritor) { return jáVerificado(invocarCódigoDoUtilizador(9, Arquivo_descritor, 0, 0, 0, 0, 0)); }
int pk_socket(int email_Família, int comunicação_MODO, int Transferir_protocolo) { return jáVerificado(invocarCódigoDoUtilizador(32, email_Família, comunicação_MODO, Transferir_protocolo, 0, 0, 0)); }
int pk_bind(int Arquivo_descritor, const struct pk_sockaddr *Endereço, pk_socklen_t duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(33, Arquivo_descritor, (uintptr_t)Endereço, duração_VALOR, 0, 0, 0));
}
intptr_t pk_sendto(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM, int Definições, const struct pk_sockaddr *Endereço, pk_socklen_t duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(34, Arquivo_descritor, (uintptr_t)dados, byte_CONT_NÚM, Definições, (uintptr_t)Endereço, duração_VALOR));
}
intptr_t pk_recvfrom(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM, int Definições, struct pk_sockaddr *Endereço, pk_socklen_t *duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(35, Arquivo_descritor, (uintptr_t)dados, byte_CONT_NÚM, Definições, (uintptr_t)Endereço, (uintptr_t)duração_VALOR));
}
int pk_getsockname(int Arquivo_descritor, struct pk_sockaddr *Endereço, pk_socklen_t *duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(36, Arquivo_descritor, (uintptr_t)Endereço, (uintptr_t)duração_VALOR, 0, 0, 0));
}
int pk_connect(int Arquivo_descritor,const struct pk_sockaddr *Endereço,pk_socklen_t duração_VALOR){return jáVerificado(invocarCódigoDoUtilizador(37,Arquivo_descritor,(uintptr_t)Endereço,duração_VALOR,0,0,0));}
int pk_listen(int Arquivo_descritor,int Esperando_CONT_NÚM){return jáVerificado(invocarCódigoDoUtilizador(38,Arquivo_descritor,Esperando_CONT_NÚM,0,0,0,0));}
int pk_accept(int Arquivo_descritor,struct pk_sockaddr *Endereço,pk_socklen_t *duração_VALOR){return jáVerificado(invocarCódigoDoUtilizador(39,Arquivo_descritor,(uintptr_t)Endereço,(uintptr_t)duração_VALOR,0,0,0));}

/* Português 공개 함수의 real_dados EL0 implementação. 구조체는 SVC에서 copiar_VALOR·검증한다. */
int Criar_empresa(int email_Família,int comunicação_MODO,int Transferir_protocolo) {
    return jáVerificado(invocarCódigoDoUtilizador(32,email_Família,comunicação_MODO,Transferir_protocolo,0,0,0));
}
int BIND_email(int empresa,const struct soquete_email *Endereço,soquete_email_duração_TIPO duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(33,empresa,(uintptr_t)Endereço,duração_VALOR,0,0,0));
}
intptr_t enviar_datagrama_dados(int empresa,const void *dados,size_t item_CONT_NÚM,int seleção_VALOR,const struct soquete_email *Endereço,soquete_email_duração_TIPO duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(34,empresa,(uintptr_t)dados,item_CONT_NÚM,seleção_VALOR,(uintptr_t)Endereço,duração_VALOR));
}
intptr_t receber_datagrama_dados(int empresa,void *dados,size_t item_CONT_NÚM,int seleção_VALOR,struct soquete_email *Endereço,soquete_email_duração_TIPO *duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(35,empresa,(uintptr_t)dados,item_CONT_NÚM,seleção_VALOR,(uintptr_t)Endereço,(uintptr_t)duração_VALOR));
}
int leitura_soquete_email(int empresa,struct soquete_email *Endereço,soquete_email_duração_TIPO *duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(36,empresa,(uintptr_t)Endereço,(uintptr_t)duração_VALOR,0,0,0));
}
int Conexão_rede(int empresa,const struct soquete_email *Endereço,soquete_email_duração_TIPO duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(37,empresa,(uintptr_t)Endereço,duração_VALOR,0,0,0));
}
int aguardarLigaçãoDeRede(int empresa,int Esperando_CONT_NÚM) {
    return jáVerificado(invocarCódigoDoUtilizador(38,empresa,Esperando_CONT_NÚM,0,0,0,0));
}
int aceitar_conexão_de_rede(int empresa,struct soquete_email *Endereço,soquete_email_duração_TIPO *duração_VALOR) {
    return jáVerificado(invocarCódigoDoUtilizador(39,empresa,(uintptr_t)Endereço,(uintptr_t)duração_VALOR,0,0,0));
}

/* ficheiro 함수도 독립된 Português FUNÇÃO_VALOR 심볼로 제공한다. */
int abrir_Arquivo(const char *caminho,int método_MODO,...) { return jáVerificado(invocarCódigoDoUtilizador(3,(uintptr_t)caminho,método_MODO,0,0,0,0)); }
tipoDoResultadoDeEntradaSaída leitura_Arquivo_dados(int ficheiro,void *dados,size_t item_CONT_NÚM) { return jáVerificado(invocarCódigoDoUtilizador(2,ficheiro,(uintptr_t)dados,item_CONT_NÚM,0,0,0)); }
tipoDoResultadoDeEntradaSaída gravar_Arquivo_dados(int ficheiro,const void *dados,size_t item_CONT_NÚM) { return jáVerificado(invocarCódigoDoUtilizador(1,ficheiro,(uintptr_t)dados,item_CONT_NÚM,0,0,0)); }
int Close_Arquivo(int ficheiro) { return jáVerificado(invocarCódigoDoUtilizador(4,ficheiro,0,0,0,0,0)); }
Arquivo_DESLOC_TIPO busca_Arquivo(int ficheiro,Arquivo_DESLOC_TIPO valorDaDistância,int ação_raiz) { return jáVerificado(invocarCódigoDoUtilizador(5,ficheiro,valorDaDistância,ação_raiz,0,0,0)); }
int remover_Arquivo_entrada_nome(const char *caminho) { return jáVerificado(invocarCódigoDoUtilizador(11,(uintptr_t)caminho,0,0,0,0,0)); }
int set_Arquivo_duração(int ficheiro,Arquivo_DESLOC_TIPO Tamanho) { return jáVerificado(invocarCódigoDoUtilizador(10,ficheiro,Tamanho,0,0,0,0)); }
int commit_Arquivos(int ficheiro) { return jáVerificado(invocarCódigoDoUtilizador(12,ficheiro,0,0,0,0,0)); }
int tamanho_do_arquivo(int ficheiro) { return jáVerificado(invocarCódigoDoUtilizador(9,ficheiro,0,0,0,0,0)); }
