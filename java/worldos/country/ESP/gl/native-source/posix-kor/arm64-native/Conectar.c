#include "파일규약.h"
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
    if (VALOR < 0) { número_de_erro = -VALOR; return -1; }
    return VALOR;
}
static int enviarRutaAoNúcleo(const char *CAMIÑO) {
    if (!CAMIÑO) return result(-14);
    size_t duración_VALOR = 0;
    while (duración_VALOR < 64 && CAMIÑO[duración_VALOR]) duración_VALOR++;
    if (result(jfs_path_start((int32_t)duración_VALOR)) < 0) return -1;
    for (size_t subíndice_VALOR = 0; subíndice_VALOR < duración_VALOR; subíndice_VALOR++)
        if (result(jfs_path_byte(subíndice_VALOR, (unsigned char)CAMIÑO[subíndice_VALOR])) < 0) return -1;
    return 0;
}
int abrir_Ficheiro(const char *CAMIÑO, int abrir_Configuración, ...) {
    // ao_corrente_elemento 파일에는 permisos 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (enviarRutaAoNúcleo(CAMIÑO) < 0) return -1;
    return result(jfs_open(abrir_Configuración));
}
입출력결과형 파일자료읽기(int fd, void *datos, size_t byte_CONTAR) {
    if (byte_CONTAR > INTPTR_MAX) return result(-22);
    if (!datos && byte_CONTAR) return result(-14);
    if (!byte_CONTAR) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *datos_cargo = datos;
    size_t Completadas_CONTAR = 0;
    while (Completadas_CONTAR < byte_CONTAR) {
        int VALOR = jfs_read(fd);
        if (VALOR < 0) return Completadas_CONTAR ? (입출력결과형)Completadas_CONTAR : result(VALOR);
        if (VALOR == 256) break;
        datos_cargo[Completadas_CONTAR++] = VALOR;
    }
    return Completadas_CONTAR;
}
입출력결과형 escribir_Ficheiro_datos(int fd, const void *datos, size_t byte_CONTAR) {
    if (byte_CONTAR > INTPTR_MAX) return result(-22);
    if (!datos && byte_CONTAR) return result(-14);
    if (!byte_CONTAR) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *datos_cargo = datos;
    size_t Completadas_CONTAR = 0;
    while (Completadas_CONTAR < byte_CONTAR) {
        int VALOR = jfs_write(fd, datos_cargo[Completadas_CONTAR]);
        if (VALOR < 0) return Completadas_CONTAR ? (입출력결과형)Completadas_CONTAR : result(VALOR);
        Completadas_CONTAR++;
    }
    return Completadas_CONTAR;
}
int peche_Ficheiro(int fd) { return result(jfs_close(fd)); }
Ficheiro_DESPRAZAMENTO_TIPO buscar_Ficheiro(int fd, Ficheiro_DESPRAZAMENTO_TIPO DESPRAZAMENTO_VALOR, int origin) {
    if (DESPRAZAMENTO_VALOR < -16384 || DESPRAZAMENTO_VALOR > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)DESPRAZAMENTO_VALOR, origin));
}
int eliminar_Ficheiro_introdución_nome(const char *CAMIÑO) { return enviarRutaAoNúcleo(CAMIÑO) < 0 ? -1 : result(jfs_unlink()); }
int conxunto_Ficheiro_duración(int fd, Ficheiro_DESPRAZAMENTO_TIPO Tamaño) {
    if (Tamaño < 0 || Tamaño > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Tamaño));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSO_VALOR 응답하지 않는다.
}
int 파일크기(int fd) { return result(jfs_size(fd)); }

/* Ficheiro 함수도 독립된 Galego FUNCIÓN_VALOR 심볼로 제공한다. */
int pk_open(const char *CAMIÑO,int 방식,...) { return abrir_Ficheiro(CAMIÑO,방식); }
입출력결과형 pk_read(int Ficheiro,void *datos,size_t elemento_CONTAR) { return 파일자료읽기(Ficheiro,datos,elemento_CONTAR); }
입출력결과형 pk_write(int Ficheiro,const void *datos,size_t elemento_CONTAR) { return escribir_Ficheiro_datos(Ficheiro,datos,elemento_CONTAR); }
int pk_close(int Ficheiro) { return peche_Ficheiro(Ficheiro); }
Ficheiro_DESPRAZAMENTO_TIPO pk_lseek(int Ficheiro,Ficheiro_DESPRAZAMENTO_TIPO distancia,int Project_raíz) { return buscar_Ficheiro(Ficheiro,distancia,Project_raíz); }
int pk_unlink(const char *CAMIÑO) { return eliminar_Ficheiro_introdución_nome(CAMIÑO); }
int pk_ftruncate(int Ficheiro,Ficheiro_DESPRAZAMENTO_TIPO Tamaño) { return conxunto_Ficheiro_duración(Ficheiro,Tamaño); }
int pk_fsync(int Ficheiro) { return 파일저장확정(Ficheiro); }
int pk_size(int Ficheiro) { return 파일크기(Ficheiro); }
