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

static int result(int ARVO) {
    if (ARVO < 0) { virhenumero = -ARVO; return -1; }
    return ARVO;
}
static int lähetäPolkuYtimelle(const char *polku_2) {
    if (!polku_2) return result(-14);
    size_t kesto_ARVO = 0;
    while (kesto_ARVO < 64 && polku_2[kesto_ARVO]) kesto_ARVO++;
    if (result(jfs_path_start((int32_t)kesto_ARVO)) < 0) return -1;
    for (size_t alaindeksi_ARVO = 0; alaindeksi_ARVO < kesto_ARVO; alaindeksi_ARVO++)
        if (result(jfs_path_byte(alaindeksi_ARVO, (unsigned char)polku_2[alaindeksi_ARVO])) < 0) return -1;
    return 0;
}
int avata_Tiedosto(const char *polku_2, int avata_Asetukset, ...) {
    // nykyinen_kohde 파일에는 oikeudet 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (lähetäPolkuYtimelle(polku_2) < 0) return -1;
    return result(jfs_open(avata_Asetukset));
}
입출력결과형 lukea_Tiedosto_data(int fd, void *data, size_t tavu_LASKE) {
    if (tavu_LASKE > INTPTR_MAX) return result(-22);
    if (!data && tavu_LASKE) return result(-14);
    if (!tavu_LASKE) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    unsigned char *data_toimi = data;
    size_t valmis_LASKE = 0;
    while (valmis_LASKE < tavu_LASKE) {
        int ARVO = jfs_read(fd);
        if (ARVO < 0) return valmis_LASKE ? (입출력결과형)valmis_LASKE : result(ARVO);
        if (ARVO == 256) break;
        data_toimi[valmis_LASKE++] = ARVO;
    }
    return valmis_LASKE;
}
입출력결과형 kirjoitus_Tiedosto_data(int fd, const void *data, size_t tavu_LASKE) {
    if (tavu_LASKE > INTPTR_MAX) return result(-22);
    if (!data && tavu_LASKE) return result(-14);
    if (!tavu_LASKE) return result(jfs_seek(fd, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *data_toimi = data;
    size_t valmis_LASKE = 0;
    while (valmis_LASKE < tavu_LASKE) {
        int ARVO = jfs_write(fd, data_toimi[valmis_LASKE]);
        if (ARVO < 0) return valmis_LASKE ? (입출력결과형)valmis_LASKE : result(ARVO);
        valmis_LASKE++;
    }
    return valmis_LASKE;
}
int Sulje_Tiedosto(int fd) { return result(jfs_close(fd)); }
Tiedosto_SIIRTYMÄ_TYYPPI hae_Tiedosto(int fd, Tiedosto_SIIRTYMÄ_TYYPPI SIIRTYMÄ_ARVO, int hae_origo) {
    if (SIIRTYMÄ_ARVO < -16384 || SIIRTYMÄ_ARVO > 16384) return result(-22);
    return result(jfs_seek(fd, (int32_t)SIIRTYMÄ_ARVO, hae_origo));
}
int poistaa_Tiedosto_merkintä_nimi(const char *polku_2) { return lähetäPolkuYtimelle(polku_2) < 0 ? -1 : result(jfs_unlink()); }
int ryhmä_Tiedosto_kesto(int fd, Tiedosto_SIIRTYMÄ_TYYPPI Koko) {
    if (Koko < 0 || Koko > 16384) return result(-22);
    return result(jfs_truncate(fd, (int32_t)Koko));
}
int vahvistaa_muutokset_Files(int fd) {
    if (result(jfs_size(fd)) < 0) return -1;
    return result(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 EPÄTOSI_ARVO 응답하지 않는다.
}
int tiedostokoko(int fd) { return result(jfs_size(fd)); }

/* tiedoston_nimi 함수도 독립된 suomi funktio_ARVO 심볼로 제공한다. */
int pk_open(const char *polku_2,int menetelmä_tila,...) { return avata_Tiedosto(polku_2,menetelmä_tila); }
입출력결과형 pk_read(int tiedoston_nimi,void *data,size_t kohde_LASKE) { return lukea_Tiedosto_data(tiedoston_nimi,data,kohde_LASKE); }
입출력결과형 pk_write(int tiedoston_nimi,const void *data,size_t kohde_LASKE) { return kirjoitus_Tiedosto_data(tiedoston_nimi,data,kohde_LASKE); }
int pk_close(int tiedoston_nimi) { return Sulje_Tiedosto(tiedoston_nimi); }
Tiedosto_SIIRTYMÄ_TYYPPI pk_lseek(int tiedoston_nimi,Tiedosto_SIIRTYMÄ_TYYPPI 거리,int aloite_juuri) { return hae_Tiedosto(tiedoston_nimi,거리,aloite_juuri); }
int pk_unlink(const char *polku_2) { return poistaa_Tiedosto_merkintä_nimi(polku_2); }
int pk_ftruncate(int tiedoston_nimi,Tiedosto_SIIRTYMÄ_TYYPPI Koko) { return ryhmä_Tiedosto_kesto(tiedoston_nimi,Koko); }
int pk_fsync(int tiedoston_nimi) { return vahvistaa_muutokset_Files(tiedoston_nimi); }
int pk_size(int tiedoston_nimi) { return tiedostokoko(tiedoston_nimi); }
