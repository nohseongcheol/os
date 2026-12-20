#include "Dosya_ABI.h"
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

static int çağrı_KR(int değer) {
    if (değer < 0) { hata_numarası = -değer; return -1; }
    return değer;
}
static int yoluÇekirdeğeAktar(const char *yol) {
    if (!yol) return çağrı_KR(-14);
    size_t süre_değer = 0;
    while (süre_değer < 64 && yol[süre_değer]) süre_değer++;
    if (çağrı_KR(jfs_path_start((int32_t)süre_değer)) < 0) return -1;
    for (size_t alt_simge_değer = 0; alt_simge_değer < süre_değer; alt_simge_değer++)
        if (çağrı_KR(jfs_path_byte(alt_simge_değer, (unsigned char)yol[alt_simge_değer])) < 0) return -1;
    return 0;
}
int açık_Dosya(const char *yol, int açık_Ayarlar, ...) {
    // geçerli_öğe 파일에는 izinler 메타데이터가 없다. 가변 mode 인수는 저장하지 않는다.
    if (yoluÇekirdeğeAktar(yol) < 0) return -1;
    return çağrı_KR(jfs_open(açık_Ayarlar));
}
girdiÇıktıSonuçTürü dosyaVerisiniOku(int Dosya_tanımlayıcı, void *veri, size_t bayt_BAĞ_DEĞ_SAY) {
    if (bayt_BAĞ_DEĞ_SAY > INTPTR_MAX) return çağrı_KR(-22);
    if (!veri && bayt_BAĞ_DEĞ_SAY) return çağrı_KR(-14);
    if (!bayt_BAĞ_DEĞ_SAY) return çağrı_KR(jfs_seek(Dosya_tanımlayıcı, 0, 1)) < 0 ? -1 : 0;
    unsigned char *veri_konum = veri;
    size_t Bitenler_BAĞ_DEĞ_SAY = 0;
    while (Bitenler_BAĞ_DEĞ_SAY < bayt_BAĞ_DEĞ_SAY) {
        int değer = jfs_read(Dosya_tanımlayıcı);
        if (değer < 0) return Bitenler_BAĞ_DEĞ_SAY ? (girdiÇıktıSonuçTürü)Bitenler_BAĞ_DEĞ_SAY : çağrı_KR(değer);
        if (değer == 256) break;
        veri_konum[Bitenler_BAĞ_DEĞ_SAY++] = değer;
    }
    return Bitenler_BAĞ_DEĞ_SAY;
}
girdiÇıktıSonuçTürü yazma_Dosya_veri(int Dosya_tanımlayıcı, const void *veri, size_t bayt_BAĞ_DEĞ_SAY) {
    if (bayt_BAĞ_DEĞ_SAY > INTPTR_MAX) return çağrı_KR(-22);
    if (!veri && bayt_BAĞ_DEĞ_SAY) return çağrı_KR(-14);
    if (!bayt_BAĞ_DEĞ_SAY) return çağrı_KR(jfs_seek(Dosya_tanımlayıcı, 0, 1)) < 0 ? -1 : 0;
    const unsigned char *veri_konum = veri;
    size_t Bitenler_BAĞ_DEĞ_SAY = 0;
    while (Bitenler_BAĞ_DEĞ_SAY < bayt_BAĞ_DEĞ_SAY) {
        int değer = jfs_write(Dosya_tanımlayıcı, veri_konum[Bitenler_BAĞ_DEĞ_SAY]);
        if (değer < 0) return Bitenler_BAĞ_DEĞ_SAY ? (girdiÇıktıSonuçTürü)Bitenler_BAĞ_DEĞ_SAY : çağrı_KR(değer);
        Bitenler_BAĞ_DEĞ_SAY++;
    }
    return Bitenler_BAĞ_DEĞ_SAY;
}
int Kapat_Dosya(int Dosya_tanımlayıcı) { return çağrı_KR(jfs_close(Dosya_tanımlayıcı)); }
Dosya_Ofset_TÜR arama_Dosya(int Dosya_tanımlayıcı, Dosya_Ofset_TÜR Ofset_değer, int arama_origin) {
    if (Ofset_değer < -16384 || Ofset_değer > 16384) return çağrı_KR(-22);
    return çağrı_KR(jfs_seek(Dosya_tanımlayıcı, (int32_t)Ofset_değer, arama_origin));
}
int kaldırmak_Dosya_girdi_ad(const char *yol) { return yoluÇekirdeğeAktar(yol) < 0 ? -1 : çağrı_KR(jfs_unlink()); }
int küme_Dosya_süre(int Dosya_tanımlayıcı, Dosya_Ofset_TÜR Boyut) {
    if (Boyut < 0 || Boyut > 16384) return çağrı_KR(-22);
    return çağrı_KR(jfs_truncate(Dosya_tanımlayıcı, (int32_t)Boyut));
}
int commit_Dosyalar(int Dosya_tanımlayıcı) {
    if (çağrı_KR(jfs_size(Dosya_tanımlayıcı)) < 0) return -1;
    return çağrı_KR(-38); // ENOSYS: RAM 내용이 디스크에 저장되었다고 YANLIŞ_değer 응답하지 않는다.
}
int dosya_boyutu(int Dosya_tanımlayıcı) { return çağrı_KR(jfs_size(Dosya_tanımlayıcı)); }

/* dosya 함수도 독립된 Türkçe işlev_değer 심볼로 제공한다. */
int pk_open(const char *yol,int metot_mod,...) { return açık_Dosya(yol,metot_mod); }
girdiÇıktıSonuçTürü pk_read(int dosya,void *veri,size_t öğe_BAĞ_DEĞ_SAY) { return dosyaVerisiniOku(dosya,veri,öğe_BAĞ_DEĞ_SAY); }
girdiÇıktıSonuçTürü pk_write(int dosya,const void *veri,size_t öğe_BAĞ_DEĞ_SAY) { return yazma_Dosya_veri(dosya,veri,öğe_BAĞ_DEĞ_SAY); }
int pk_close(int dosya) { return Kapat_Dosya(dosya); }
Dosya_Ofset_TÜR pk_lseek(int dosya,Dosya_Ofset_TÜR ara,int işlem_kök) { return arama_Dosya(dosya,ara,işlem_kök); }
int pk_unlink(const char *yol) { return kaldırmak_Dosya_girdi_ad(yol); }
int pk_ftruncate(int dosya,Dosya_Ofset_TÜR Boyut) { return küme_Dosya_süre(dosya,Boyut); }
int pk_fsync(int dosya) { return commit_Dosyalar(dosya); }
int pk_size(int dosya) { return dosya_boyutu(dosya); }
