#include "Arquivo_ABI.h"
// 이 기호는 ARM64 AOT 변환기가 Java 메서드의 AAPCS64 래퍼로 만든다.
extern int32_t jfs_path_start(int32_t);
extern int32_t jfs_path_byte(int32_t, int32_t);
extern int32_t jfs_open(int32_t);
extern int32_t jfs_read(int32_t);
extern int32_t jfs_write(int32_t, int32_t);
extern int32_t jfs_close(int32_t);
extern int32_t jfs_seek(int32_t, int32_t, int32_t);
extern int32_t jfs_unlink(void);
extern int32_t jfs_truncate(int32_t, int32_t);
extern int32_t jfs_size(int32_t);

static int result(int VALOR) {
    if (VALOR < 0) { número_do_erro = -VALOR; return -1; }
    return VALOR;
}
static int enviarCaminhoAoNúcleo(const char *caminho) {
    if (!caminho) return result(-14);
    size_t duração_VALOR = 0;
    while (duração_VALOR < 64 && caminho[duração_VALOR]) duração_VALOR++;
    if (result(jfs_path_start((int32_t)duração_VALOR)) < 0) return -1;
    for (size_t subscrito_VALOR = 0; subscrito_VALOR < duração_VALOR; subscrito_VALOR++)
        if (result(jfs_path_byte(subscrito_VALOR, (unsigned char)caminho[subscrito_VALOR])) < 0) return -1;
    return 0;
}
int abrir_Arquivo(const char *caminho, int abrir_Configurações, ...) {
    // em_dia_item 파일에는 permissões 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (enviarCaminhoAoNúcleo(caminho) < 0) return -1;
    return result(jfs_open(abrir_Configurações));
}
tipoDoResultadoDeEntradaSaída leitura_Arquivo_dados(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM) {
    if (byte_CONT_NÚM > INTPTR_MAX) return result(-22);
    if (!dados && byte_CONT_NÚM) return result(-14);
    if (!byte_CONT_NÚM) return result(jfs_seek(Arquivo_descritor, 0, 1)) < 0 ? -1 : 0;
    unsigned char *dados_cargo = dados;
    size_t concluído_CONT_NÚM = 0;
    while (concluído_CONT_NÚM < byte_CONT_NÚM) {
        int VALOR = jfs_read(Arquivo_descritor);
        if (VALOR < 0) return concluído_CONT_NÚM ? (tipoDoResultadoDeEntradaSaída)concluído_CONT_NÚM : result(VALOR);
        if (VALOR == 256) break;
        dados_cargo[concluído_CONT_NÚM++] = VALOR;
    }
    return concluído_CONT_NÚM;
}
tipoDoResultadoDeEntradaSaída gravar_Arquivo_dados(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM) {
    if (byte_CONT_NÚM > INTPTR_MAX) return result(-22);
    if (!dados && byte_CONT_NÚM) return result(-14);
    if (!byte_CONT_NÚM) return result(jfs_seek(Arquivo_descritor, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *dados_cargo = dados;
    size_t concluído_CONT_NÚM = 0;
    while (concluído_CONT_NÚM < byte_CONT_NÚM) {
        int VALOR = jfs_write(Arquivo_descritor, dados_cargo[concluído_CONT_NÚM]);
        if (VALOR < 0) return concluído_CONT_NÚM ? (tipoDoResultadoDeEntradaSaída)concluído_CONT_NÚM : result(VALOR);
        concluído_CONT_NÚM++;
    }
    return concluído_CONT_NÚM;
}
int Close_Arquivo(int Arquivo_descritor) { return result(jfs_close(Arquivo_descritor)); }
Arquivo_DESLOC_TIPO busca_Arquivo(int Arquivo_descritor, Arquivo_DESLOC_TIPO DESLOC_VALOR, int busca_origem) {
    if (DESLOC_VALOR < -16384 || DESLOC_VALOR > 16384) return result(-22);
    return result(jfs_seek(Arquivo_descritor, (int32_t)DESLOC_VALOR, busca_origem));
}
int remover_Arquivo_entrada_nome(const char *caminho) { return enviarCaminhoAoNúcleo(caminho) < 0 ? -1 : result(jfs_unlink()); }
int set_Arquivo_duração(int Arquivo_descritor, Arquivo_DESLOC_TIPO Tamanho) {
    if (Tamanho < 0 || Tamanho > 16384) return result(-22);
    return result(jfs_truncate(Arquivo_descritor, (int32_t)Tamanho));
}
int commit_Arquivos(int Arquivo_descritor) {
    if (result(jfs_size(Arquivo_descritor)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSO_VALOR 응답하지 않는다.
}
int tamanho_do_arquivo(int Arquivo_descritor) { return result(jfs_size(Arquivo_descritor)); }

/* ficheiro 함수도 독립된 Português FUNÇÃO_VALOR 심볼로 제공한다. */
int pk_open(const char *caminho,int método_MODO,...) { return abrir_Arquivo(caminho,método_MODO); }
tipoDoResultadoDeEntradaSaída pk_read(int ficheiro,void *dados,size_t item_CONT_NÚM) { return leitura_Arquivo_dados(ficheiro,dados,item_CONT_NÚM); }
tipoDoResultadoDeEntradaSaída pk_write(int ficheiro,const void *dados,size_t item_CONT_NÚM) { return gravar_Arquivo_dados(ficheiro,dados,item_CONT_NÚM); }
int pk_close(int ficheiro) { return Close_Arquivo(ficheiro); }
Arquivo_DESLOC_TIPO pk_lseek(int ficheiro,Arquivo_DESLOC_TIPO valorDaDistância,int ação_raiz) { return busca_Arquivo(ficheiro,valorDaDistância,ação_raiz); }
int pk_unlink(const char *caminho) { return remover_Arquivo_entrada_nome(caminho); }
int pk_ftruncate(int ficheiro,Arquivo_DESLOC_TIPO Tamanho) { return set_Arquivo_duração(ficheiro,Tamanho); }
int pk_fsync(int ficheiro) { return commit_Arquivos(ficheiro); }
int pk_size(int ficheiro) { return tamanho_do_arquivo(ficheiro); }
