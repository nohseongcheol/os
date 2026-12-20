#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int abrir_Arquivo(const char *Arquivo_entrada_nome, int abrir_Configurações, ...);
int Criar_Arquivo(const char *Arquivo_entrada_nome, mode_t concessão_Permissão);
ssize_t leitura_Arquivo_dados(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM);
ssize_t gravar_Arquivo_dados(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM);
int Close_Arquivo(int Arquivo_descritor);
off_t busca_Arquivo(int Arquivo_descritor, off_t DESLOC_VALOR, int ação_raiz);
int Duplicar_Arquivo_descritor(int Arquivo_descritor);
int duplicarDescritorDeFicheiroNaPosição(int Arquivo_descritor, int novoDescritor);
int remover_Arquivo_entrada_nome(const char *Arquivo_entrada_nome);
int set_Arquivo_duração(int Arquivo_descritor, off_t byte_CONT_NÚM);
int commit_Arquivos(int Arquivo_descritor);
int leitura_Arquivo_Status(int Arquivo_descritor, struct stat *Estado_VALOR);
int visual_Arquivo_descritor(int Arquivo_descritor, int comando, ...);
#ifdef __cplusplus
}
#endif
#define somente_leitura_VALOR O_RDONLY
#define somente_gravação_VALOR O_WRONLY
#define de_leitura_gravação O_RDWR
#define CriarSeAusente O_CREAT
#define criarNovoFicheiro (O_CREAT | O_EXCL)
#define cortar_Sumário O_TRUNC
#define acrescentarNoFim O_APPEND
#define dispensarEspera O_NONBLOCK
#define DesdeOInício SEEK_SET
#define em_dia_raiz SEEK_CUR
#define encerrar_origem SEEK_END
#define estado_de_ficheiro stat
typedef size_t byte_CONT_NÚM_TIPO;
typedef ssize_t tipoDoResultadoDeEntradaSaída;
typedef off_t Arquivo_DESLOC_TIPO;
#endif
