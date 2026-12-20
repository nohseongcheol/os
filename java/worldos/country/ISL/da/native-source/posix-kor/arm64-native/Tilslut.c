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

static int result(int VÆRDI) {
    if (VÆRDI < 0) { fejlnummer = -VÆRDI; return -1; }
    return VÆRDI;
}
static int sendStiTilKernen(const char *Sti) {
    if (!Sti) return result(-14);
    size_t varighed_VÆRDI = 0;
    while (varighed_VÆRDI < 64 && Sti[varighed_VÆRDI]) varighed_VÆRDI++;
    if (result(jfs_path_start((int32_t)varighed_VÆRDI)) < 0) return -1;
    for (size_t sænket_skrift_VÆRDI = 0; sænket_skrift_VÆRDI < varighed_VÆRDI; sænket_skrift_VÆRDI++)
        if (result(jfs_path_byte(sænket_skrift_VÆRDI, (unsigned char)Sti[sænket_skrift_VÆRDI])) < 0) return -1;
    return 0;
}
int åben_fil(const char *Sti, int åben_Indstillinger, ...) {
    // aktuel_vare 파일에는 tilladelser 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (sendStiTilKernen(Sti) < 0) return -1;
    return result(jfs_open(åben_Indstillinger));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t byte_TÆL) {
    if (byte_TÆL > INTPTR_MAX) return result(-22);
    if (!data && byte_TÆL) return result(-14);
    if (!byte_TÆL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_placere = data;
    size_t fuldført_TÆL = 0;
    while (fuldført_TÆL < byte_TÆL) {
        int VÆRDI = jfs_read(fd);
        if (VÆRDI < 0) return fuldført_TÆL ? (입출력결과형)fuldført_TÆL : result(VÆRDI);
        if (VÆRDI == 256) break;
        data_placere[fuldført_TÆL++] = VÆRDI;
    }
    return fuldført_TÆL;
}
입출력결과형 skrive_fil_data(int fd, const void *data, size_t byte_TÆL) {
    if (byte_TÆL > INTPTR_MAX) return result(-22);
    if (!data && byte_TÆL) return result(-14);
    if (!byte_TÆL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_placere = data;
    size_t fuldført_TÆL = 0;
    while (fuldført_TÆL < byte_TÆL) {
        int VÆRDI = jfs_write(fd, data_placere[fuldført_TÆL]);
        if (VÆRDI < 0) return fuldført_TÆL ? (입출력결과형)fuldført_TÆL : result(VÆRDI);
        fuldført_TÆL++;
    }
    return fuldført_TÆL;
}
int Luk_fil(int fd) { return result(jfs_close(fd)); }
fil_FORSKYDNING_Type søge_fil(int fd, fil_FORSKYDNING_Type FORSKYDNING_VÆRDI, int søge_begyndelsespunkt) {
    if (FORSKYDNING_VÆRDI < -16384 || FORSKYDNING_VÆRDI > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)FORSKYDNING_VÆRDI, søge_begyndelsespunkt));
}
int fjerne_fil_post_navn(const char *Sti) { return sendStiTilKernen(Sti) < 0 ? -1 : result(jfs_unlink()); }
int sæt_fil_varighed(int fd, fil_FORSKYDNING_Type Størrelse) {
    if (Størrelse < 0 || Størrelse > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Størrelse));
}
int udføre_Files(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSK_VÆRDI 응답하지 않는다.
}
int filstørrelse(int fd) { return result(jfs_size(fd)); }

/* Fil 함수도 독립된 Dansk FUNKTION_VÆRDI 심볼로 제공한다. */
int pk_open(const char *Sti,int metode_HYPPIGST,...) { return åben_fil(Sti,metode_HYPPIGST); }
입출력결과형 pk_read(int Fil,void *data,size_t vare_TÆL) { return 파일자료읽기(Fil,data,vare_TÆL); }
입출력결과형 pk_write(int Fil,const void *data,size_t vare_TÆL) { return skrive_fil_data(Fil,data,vare_TÆL); }
int pk_close(int Fil) { return Luk_fil(Fil); }
fil_FORSKYDNING_Type pk_lseek(int Fil,fil_FORSKYDNING_Type afstand,int To_do_rod) { return søge_fil(Fil,afstand,To_do_rod); }
int pk_unlink(const char *Sti) { return fjerne_fil_post_navn(Sti); }
int pk_ftruncate(int Fil,fil_FORSKYDNING_Type Størrelse) { return sæt_fil_varighed(Fil,Størrelse); }
int pk_fsync(int Fil) { return udføre_Files(Fil); }
int pk_size(int Fil) { return filstørrelse(Fil); }
