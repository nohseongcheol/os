#include <Arquivo_ABI.h>
#include "Ligar_limite.h"

int número_do_erro;
int resultadoDaInvocação(int resultado) {
    if (resultado < 0) { número_do_erro = -resultado; return -1; }
    return resultado;
}
int abrir_Arquivo(const char *Arquivo_entrada_nome, int abrir_Configurações, ...) {
    mode_t concessão_Permissão = 0;
    if (abrir_Configurações & O_CREAT) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, abrir_Configurações);
        concessão_Permissão = __builtin_va_arg(argumentos, mode_t);
        __builtin_va_end(argumentos);
    }
    return resultadoDaInvocação(jkoros_syscall(30, (int)Arquivo_entrada_nome, abrir_Configurações, concessão_Permissão, 0, 0));
}
int Criar_Arquivo(const char *Arquivo_entrada_nome, mode_t concessão_Permissão) { return abrir_Arquivo(Arquivo_entrada_nome, O_WRONLY | O_CREAT | O_TRUNC, concessão_Permissão); }
ssize_t leitura_Arquivo_dados(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM) {
    return resultadoDaInvocação(jkoros_syscall(31, Arquivo_descritor, (int)dados, byte_CONT_NÚM, 0, 0));
}
ssize_t gravar_Arquivo_dados(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM) {
    return resultadoDaInvocação(jkoros_syscall(32, Arquivo_descritor, (int)dados, byte_CONT_NÚM, 0, 0));
}
int Close_Arquivo(int Arquivo_descritor) { return resultadoDaInvocação(jkoros_syscall(33, Arquivo_descritor, 0, 0, 0, 0)); }
off_t busca_Arquivo(int Arquivo_descritor, off_t DESLOC_VALOR, int ação_raiz) {
    return resultadoDaInvocação(jkoros_syscall(34, Arquivo_descritor, DESLOC_VALOR, ação_raiz, 0, 0));
}
int Duplicar_Arquivo_descritor(int Arquivo_descritor) { return resultadoDaInvocação(jkoros_syscall(35, Arquivo_descritor, 0, 0, 0, 0)); }
int duplicarDescritorDeFicheiroNaPosição(int Arquivo_descritor, int novoDescritor) { return resultadoDaInvocação(jkoros_syscall(36, Arquivo_descritor, novoDescritor, 0, 0, 0)); }
int leitura_Arquivo_Status(int Arquivo_descritor, struct stat *Estado_VALOR) { return resultadoDaInvocação(jkoros_syscall(37, Arquivo_descritor, (int)Estado_VALOR, 0, 0, 0)); }
int remover_Arquivo_entrada_nome(const char *Arquivo_entrada_nome) { return resultadoDaInvocação(jkoros_syscall(38, (int)Arquivo_entrada_nome, 0, 0, 0, 0)); }
int set_Arquivo_duração(int Arquivo_descritor, off_t byte_CONT_NÚM) { return resultadoDaInvocação(jkoros_syscall(39, Arquivo_descritor, byte_CONT_NÚM, 0, 0, 0)); }
int commit_Arquivos(int Arquivo_descritor) { return resultadoDaInvocação(jkoros_syscall(47, Arquivo_descritor, 0, 0, 0, 0)); }
int visual_Arquivo_descritor(int Arquivo_descritor, int comando, ...) {
    int VALOR = 0;
    if (comando == F_DUPFD || comando == F_DUPFD_CLOEXEC || comando == F_SETFD || comando == F_SETFL) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, comando); VALOR = __builtin_va_arg(argumentos, int); __builtin_va_end(argumentos);
    }
    return resultadoDaInvocação(jkoros_syscall(40, Arquivo_descritor, comando, VALOR, 0, 0));
}

int open(const char *Arquivo_entrada_nome, int abrir_Configurações, ...) {
    mode_t concessão_Permissão = 0;
    if (abrir_Configurações & O_CREAT) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, abrir_Configurações);
        concessão_Permissão = __builtin_va_arg(argumentos, mode_t);
        __builtin_va_end(argumentos);
    }
    return abrir_Arquivo(Arquivo_entrada_nome, abrir_Configurações, concessão_Permissão);
}
int creat(const char *Arquivo_entrada_nome, mode_t concessão_Permissão) {
    return Criar_Arquivo(Arquivo_entrada_nome, concessão_Permissão);
}
ssize_t read(int Arquivo_descritor, void *dados, size_t byte_CONT_NÚM) {
    return leitura_Arquivo_dados(Arquivo_descritor, dados, byte_CONT_NÚM);
}
ssize_t write(int Arquivo_descritor, const void *dados, size_t byte_CONT_NÚM) {
    return gravar_Arquivo_dados(Arquivo_descritor, dados, byte_CONT_NÚM);
}
int close(int Arquivo_descritor) {
    return Close_Arquivo(Arquivo_descritor);
}
off_t lseek(int Arquivo_descritor, off_t DESLOC_VALOR, int ação_raiz) {
    return busca_Arquivo(Arquivo_descritor, DESLOC_VALOR, ação_raiz);
}
int dup(int Arquivo_descritor) {
    return Duplicar_Arquivo_descritor(Arquivo_descritor);
}
int dup2(int Arquivo_descritor, int novoDescritor) {
    return duplicarDescritorDeFicheiroNaPosição(Arquivo_descritor, novoDescritor);
}
int unlink(const char *Arquivo_entrada_nome) {
    return remover_Arquivo_entrada_nome(Arquivo_entrada_nome);
}
int ftruncate(int Arquivo_descritor, off_t byte_CONT_NÚM) {
    return set_Arquivo_duração(Arquivo_descritor, byte_CONT_NÚM);
}
int fsync(int Arquivo_descritor) {
    return commit_Arquivos(Arquivo_descritor);
}
int fstat(int Arquivo_descritor, struct stat *Estado_VALOR) {
    return leitura_Arquivo_Status(Arquivo_descritor, Estado_VALOR);
}
int fcntl(int Arquivo_descritor, int comando, ...) {
    int VALOR = 0;
    if (comando == F_DUPFD || comando == F_DUPFD_CLOEXEC || comando == F_SETFD || comando == F_SETFL) {
        __builtin_va_list argumentos;
        __builtin_va_start(argumentos, comando); VALOR = __builtin_va_arg(argumentos, int); __builtin_va_end(argumentos);
    }
    return visual_Arquivo_descritor(Arquivo_descritor, comando, VALOR);
}
