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

static int result(int värde) {
    if (värde < 0) { felnummer = -värde; return -1; }
    return värde;
}
static int skickaSökvägTillKärnan(const char *sökväg_2) {
    if (!sökväg_2) return result(-14);
    size_t längd_värde = 0;
    while (längd_värde < 64 && sökväg_2[längd_värde]) längd_värde++;
    if (result(jfs_path_start((int32_t)längd_värde)) < 0) return -1;
    for (size_t nedsänkt_text_värde = 0; nedsänkt_text_värde < längd_värde; nedsänkt_text_värde++)
        if (result(jfs_path_byte(nedsänkt_text_värde, (unsigned char)sökväg_2[nedsänkt_text_värde])) < 0) return -1;
    return 0;
}
int skapa_fil(const char *sökväg_2, int skapa_Inställningar, ...) {
    // aktuellt_objekt 파일에는 behörigheter 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (skickaSökvägTillKärnan(sökväg_2) < 0) return -1;
    return result(jfs_open(skapa_Inställningar));
}
입출력결과형 läsa_fil_data(int fd, void *data, size_t byte_ANTAL) {
    if (byte_ANTAL > INTPTR_MAX) return result(-22);
    if (!data && byte_ANTAL) return result(-14);
    if (!byte_ANTAL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_placera = data;
    size_t Slutfört_ANTAL = 0;
    while (Slutfört_ANTAL < byte_ANTAL) {
        int värde = jfs_read(fd);
        if (värde < 0) return Slutfört_ANTAL ? (입출력결과형)Slutfört_ANTAL : result(värde);
        if (värde == 256) break;
        data_placera[Slutfört_ANTAL++] = värde;
    }
    return Slutfört_ANTAL;
}
입출력결과형 skriva_fil_data(int fd, const void *data, size_t byte_ANTAL) {
    if (byte_ANTAL > INTPTR_MAX) return result(-22);
    if (!data && byte_ANTAL) return result(-14);
    if (!byte_ANTAL) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_placera = data;
    size_t Slutfört_ANTAL = 0;
    while (Slutfört_ANTAL < byte_ANTAL) {
        int värde = jfs_write(fd, data_placera[Slutfört_ANTAL]);
        if (värde < 0) return Slutfört_ANTAL ? (입출력결과형)Slutfört_ANTAL : result(värde);
        Slutfört_ANTAL++;
    }
    return Slutfört_ANTAL;
}
int Stäng_fil(int fd) { return result(jfs_close(fd)); }
fil_FÖRSKJUTNING_Typ söka_fil(int fd, fil_FÖRSKJUTNING_Typ FÖRSKJUTNING_värde, int söka_origo) {
    if (FÖRSKJUTNING_värde < -16384 || FÖRSKJUTNING_värde > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)FÖRSKJUTNING_värde, söka_origo));
}
int ta_bort_fil_post_namn(const char *sökväg_2) { return skickaSökvägTillKärnan(sökväg_2) < 0 ? -1 : result(jfs_unlink()); }
int uppsättning_fil_längd(int fd, fil_FÖRSKJUTNING_Typ Storlek) {
    if (Storlek < 0 || Storlek > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Storlek));
}
int incheckning_Files(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 FALSKT_värde 응답하지 않는다.
}
int filstorlek(int fd) { return result(jfs_size(fd)); }

/* filnamn 함수도 독립된 Svenska FUNKTION_värde 심볼로 제공한다. */
int pk_open(const char *sökväg_2,int metod_läge,...) { return skapa_fil(sökväg_2,metod_läge); }
입출력결과형 pk_read(int filnamn,void *data,size_t objekt_ANTAL) { return läsa_fil_data(filnamn,data,objekt_ANTAL); }
입출력결과형 pk_write(int filnamn,const void *data,size_t objekt_ANTAL) { return skriva_fil_data(filnamn,data,objekt_ANTAL); }
int pk_close(int filnamn) { return Stäng_fil(filnamn); }
fil_FÖRSKJUTNING_Typ pk_lseek(int filnamn,fil_FÖRSKJUTNING_Typ distans,int åtgärd_rot) { return söka_fil(filnamn,distans,åtgärd_rot); }
int pk_unlink(const char *sökväg_2) { return ta_bort_fil_post_namn(sökväg_2); }
int pk_ftruncate(int filnamn,fil_FÖRSKJUTNING_Typ Storlek) { return uppsättning_fil_längd(filnamn,Storlek); }
int pk_fsync(int filnamn) { return incheckning_Files(filnamn); }
int pk_size(int filnamn) { return filstorlek(filnamn); }
