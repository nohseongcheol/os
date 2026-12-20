#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t tipoDoResultadoDeEntradaSaída;
typedef size_t byte_CONT_NÚM_TIPO;
typedef int64_t Arquivo_DESLOC_TIPO;
int *pk_errno_location(void);
int pk_open(const char *caminho, int abrir_Configurações, ...);
tipoDoResultadoDeEntradaSaída pk_read(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM);
tipoDoResultadoDeEntradaSaída pk_write(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM);
int pk_close(int Arquivo_descritor);
Arquivo_DESLOC_TIPO pk_lseek(int Arquivo_descritor, Arquivo_DESLOC_TIPO DESLOC_VALOR, int busca_origem);
int pk_unlink(const char *caminho);
int pk_ftruncate(int Arquivo_descritor, Arquivo_DESLOC_TIPO Tamanho);
int pk_fsync(int Arquivo_descritor);
int pk_size(int Arquivo_descritor);
int abrir_Arquivo(const char *caminho, int método_MODO, ...);
tipoDoResultadoDeEntradaSaída leitura_Arquivo_dados(int ficheiro, void *dados, size_t item_CONT_NÚM);
tipoDoResultadoDeEntradaSaída gravar_Arquivo_dados(int ficheiro, const void *dados, size_t item_CONT_NÚM);
int Close_Arquivo(int ficheiro);
Arquivo_DESLOC_TIPO busca_Arquivo(int ficheiro, Arquivo_DESLOC_TIPO valorDaDistância, int ação_raiz);
int remover_Arquivo_entrada_nome(const char *caminho);
int set_Arquivo_duração(int ficheiro, Arquivo_DESLOC_TIPO Tamanho);
int commit_Arquivos(int ficheiro);
int tamanho_do_arquivo(int ficheiro);
#ifdef __cplusplus
}
#endif
#define número_do_erro (*pk_errno_location())
#define somente_leitura_VALOR 0
#define somente_gravação_VALOR 1
#define de_leitura_gravação 2
#define CriarSeAusente 0x40
#define criarNovoFicheiro 0xc0
#define cortar_Sumário 0x200
#define acrescentarNoFim 0x400
#define DesdeOInício 0
#define em_dia_raiz 1
#define encerrar_origem 2
#endif
