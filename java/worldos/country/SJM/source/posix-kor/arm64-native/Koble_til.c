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

static int result(int VERDI) {
    if (VERDI < 0) { feilnummer = -VERDI; return -1; }
    return VERDI;
}
static int sendStiTilKjernen(const char *Sti) {
    if (!Sti) return result(-14);
    size_t lengde_VERDI = 0;
    while (lengde_VERDI < 64 && Sti[lengde_VERDI]) lengde_VERDI++;
    if (result(jfs_path_start((int32_t)lengde_VERDI)) < 0) return -1;
    for (size_t senket_skrift_VERDI = 0; senket_skrift_VERDI < lengde_VERDI; senket_skrift_VERDI++)
        if (result(jfs_path_byte(senket_skrift_VERDI, (unsigned char)Sti[senket_skrift_VERDI])) < 0) return -1;
    return 0;
}
int åpen_Fil(const char *Sti, int åpen_Innstillinger, ...) {
    // betalt_vare 파일에는 tillatelse 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (sendStiTilKjernen(Sti) < 0) return -1;
    return result(jfs_open(åpen_Innstillinger));
}
입출력결과형 파일자료읽기(int fd, void *data, size_t byte_ANTALL) {
    if (byte_ANTALL > INTPTR_MAX) return result(-22);
    if (!data && byte_ANTALL) return result(-14);
    if (!byte_ANTALL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_plassere = data;
    size_t Fullført_ANTALL = 0;
    while (Fullført_ANTALL < byte_ANTALL) {
        int VERDI = jfs_read(fd);
        if (VERDI < 0) return Fullført_ANTALL ? (입출력결과형)Fullført_ANTALL : result(VERDI);
        if (VERDI == 256) break;
        data_plassere[Fullført_ANTALL++] = VERDI;
    }
    return Fullført_ANTALL;
}
입출력결과형 skrive_Fil_data(int fd, const void *data, size_t byte_ANTALL) {
    if (byte_ANTALL > INTPTR_MAX) return result(-22);
    if (!data && byte_ANTALL) return result(-14);
    if (!byte_ANTALL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_plassere = data;
    size_t Fullført_ANTALL = 0;
    while (Fullført_ANTALL < byte_ANTALL) {
        int VERDI = jfs_write(fd, data_plassere[Fullført_ANTALL]);
        if (VERDI < 0) return Fullført_ANTALL ? (입출력결과형)Fullført_ANTALL : result(VERDI);
        Fullført_ANTALL++;
    }
    return Fullført_ANTALL;
}
int Lukk_Fil(int fd) { return result(jfs_close(fd)); }
Fil_FORSKYVNING_Type søk_Fil(int fd, Fil_FORSKYVNING_Type FORSKYVNING_VERDI, int søk_origo) {
    if (FORSKYVNING_VERDI < -16384 || FORSKYVNING_VERDI > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)FORSKYVNING_VERDI, søk_origo));
}
int fjerne_Fil_oppføring_navn(const char *Sti) { return sendStiTilKjernen(Sti) < 0 ? -1 : result(jfs_unlink()); }
int sett_Fil_lengde(int fd, Fil_FORSKYVNING_Type Størrelse) {
    if (Størrelse < 0 || Størrelse > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Størrelse));
}
int 파일저장확정(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 USANN_VERDI 응답하지 않는다.
}
int filstørrelse(int fd) { return result(jfs_size(fd)); }

/* Fil 함수도 독립된 norsk FUNKSJON_VERDI 심볼로 제공한다. */
int pk_open(const char *Sti,int metode_MODUS,...) { return åpen_Fil(Sti,metode_MODUS); }
입출력결과형 pk_read(int Fil,void *data,size_t vare_ANTALL) { return 파일자료읽기(Fil,data,vare_ANTALL); }
입출력결과형 pk_write(int Fil,const void *data,size_t vare_ANTALL) { return skrive_Fil_data(Fil,data,vare_ANTALL); }
int pk_close(int Fil) { return Lukk_Fil(Fil); }
Fil_FORSKYVNING_Type pk_lseek(int Fil,Fil_FORSKYVNING_Type avstand,int speile_rot) { return søk_Fil(Fil,avstand,speile_rot); }
int pk_unlink(const char *Sti) { return fjerne_Fil_oppføring_navn(Sti); }
int pk_ftruncate(int Fil,Fil_FORSKYVNING_Type Størrelse) { return sett_Fil_lengde(Fil,Størrelse); }
int pk_fsync(int Fil) { return 파일저장확정(Fil); }
int pk_size(int Fil) { return filstørrelse(Fil); }
