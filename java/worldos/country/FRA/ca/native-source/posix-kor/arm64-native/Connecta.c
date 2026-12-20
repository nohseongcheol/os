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
    if (VALOR < 0) { número_d_error = -VALOR; return -1; }
    return VALOR;
}
static int enviaRutaAlNucli(const char *Camí) {
    if (!Camí) return result(-14);
    size_t durada_VALOR = 0;
    while (durada_VALOR < 64 && Camí[durada_VALOR]) durada_VALOR++;
    if (result(jfs_path_start((int32_t)durada_VALOR)) < 0) return -1;
    for (size_t subíndex_VALOR = 0; subíndex_VALOR < durada_VALOR; subíndex_VALOR++)
        if (result(jfs_path_byte(subíndex_VALOR, (unsigned char)Camí[subíndex_VALOR])) < 0) return -1;
    return 0;
}
int crear_arxiu(const char *Camí, int crear_Configuració, ...) {
    // 현재 파일에는 permisos 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (enviaRutaAlNucli(Camí) < 0) return -1;
    return result(jfs_open(crear_Configuració));
}
입출력결과형 tancar_arxiu_dades(int fd, void *dades, size_t byte_COMPT) {
    if (byte_COMPT > INTPTR_MAX) return result(-22);
    if (!dades && byte_COMPT) return result(-14);
    if (!byte_COMPT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *dades_càrrec = dades;
    size_t Completades_COMPT = 0;
    while (Completades_COMPT < byte_COMPT) {
        int VALOR = jfs_read(fd);
        if (VALOR < 0) return Completades_COMPT ? (입출력결과형)Completades_COMPT : result(VALOR);
        if (VALOR == 256) break;
        dades_càrrec[Completades_COMPT++] = VALOR;
    }
    return Completades_COMPT;
}
입출력결과형 escriure_arxiu_dades(int fd, const void *dades, size_t byte_COMPT) {
    if (byte_COMPT > INTPTR_MAX) return result(-22);
    if (!dades && byte_COMPT) return result(-14);
    if (!byte_COMPT) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *dades_càrrec = dades;
    size_t Completades_COMPT = 0;
    while (Completades_COMPT < byte_COMPT) {
        int VALOR = jfs_write(fd, dades_càrrec[Completades_COMPT]);
        if (VALOR < 0) return Completades_COMPT ? (입출력결과형)Completades_COMPT : result(VALOR);
        Completades_COMPT++;
    }
    return Completades_COMPT;
}
int Tanca_arxiu(int fd) { return result(jfs_close(fd)); }
arxiu_DESPLAÇAMENT_TIPUS cercar_arxiu(int fd, arxiu_DESPLAÇAMENT_TIPUS DESPLAÇAMENT_VALOR, int origin) {
    if (DESPLAÇAMENT_VALOR < -16384 || DESPLAÇAMENT_VALOR > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)DESPLAÇAMENT_VALOR, origin));
}
int suprimir_arxiu_introducció_nom(const char *Camí) { return enviaRutaAlNucli(Camí) < 0 ? -1 : result(jfs_unlink()); }
int conjunt_arxiu_durada(int fd, arxiu_DESPLAÇAMENT_TIPUS Mida) {
    if (Mida < 0 || Mida > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Mida));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALS_VALOR 응답하지 않는다.
}
int arxiu_canviar_la_mida(int fd) { return result(jfs_size(fd)); }

/* Fitxer 함수도 독립된 Català FUNCIÓ_VALOR 심볼로 제공한다. */
int pk_open(const char *Camí,int 방식,...) { return crear_arxiu(Camí,방식); }
입출력결과형 pk_read(int Fitxer,void *dades,size_t element_COMPT) { return tancar_arxiu_dades(Fitxer,dades,element_COMPT); }
입출력결과형 pk_write(int Fitxer,const void *dades,size_t element_COMPT) { return escriure_arxiu_dades(Fitxer,dades,element_COMPT); }
int pk_close(int Fitxer) { return Tanca_arxiu(Fitxer); }
arxiu_DESPLAÇAMENT_TIPUS pk_lseek(int Fitxer,arxiu_DESPLAÇAMENT_TIPUS distància,int Project_rel) { return cercar_arxiu(Fitxer,distància,Project_rel); }
int pk_unlink(const char *Camí) { return suprimir_arxiu_introducció_nom(Camí); }
int pk_ftruncate(int Fitxer,arxiu_DESPLAÇAMENT_TIPUS Mida) { return conjunt_arxiu_durada(Fitxer,Mida); }
int pk_fsync(int Fitxer) { return 파일저장확정(Fitxer); }
int pk_size(int Fitxer) { return arxiu_canviar_la_mida(Fitxer); }
