#include <Dosya_ABI.h>
#include "Ara_sınır.h"

int hata_numarası;
int çağrı_KR(int sonuç) {
    if (sonuç < 0) { hata_numarası = -sonuç; return -1; }
    return sonuç;
}
int açık_Dosya(const char *Dosya_girdi_ad, int açık_Ayarlar, ...) {
    mode_t izin_verme_izin = 0;
    if (açık_Ayarlar & O_CREAT) {
        __builtin_va_list bağımsız_değişkenler;
        __builtin_va_start(bağımsız_değişkenler, açık_Ayarlar);
        izin_verme_izin = __builtin_va_arg(bağımsız_değişkenler, mode_t);
        __builtin_va_end(bağımsız_değişkenler);
    }
    return çağrı_KR(jkoros_syscall(30, (int)Dosya_girdi_ad, açık_Ayarlar, izin_verme_izin, 0, 0));
}
int açmak_Dosya(const char *Dosya_girdi_ad, mode_t izin_verme_izin) { return açık_Dosya(Dosya_girdi_ad, O_WRONLY | O_CREAT | O_TRUNC, izin_verme_izin); }
ssize_t dosyaVerisiniOku(int Dosya_tanımlayıcı, void *veri, size_t bayt_BAĞ_DEĞ_SAY) {
    return çağrı_KR(jkoros_syscall(31, Dosya_tanımlayıcı, (int)veri, bayt_BAĞ_DEĞ_SAY, 0, 0));
}
ssize_t yazma_Dosya_veri(int Dosya_tanımlayıcı, const void *veri, size_t bayt_BAĞ_DEĞ_SAY) {
    return çağrı_KR(jkoros_syscall(32, Dosya_tanımlayıcı, (int)veri, bayt_BAĞ_DEĞ_SAY, 0, 0));
}
int Kapat_Dosya(int Dosya_tanımlayıcı) { return çağrı_KR(jkoros_syscall(33, Dosya_tanımlayıcı, 0, 0, 0, 0)); }
off_t arama_Dosya(int Dosya_tanımlayıcı, off_t Ofset_değer, int işlem_kök) {
    return çağrı_KR(jkoros_syscall(34, Dosya_tanımlayıcı, Ofset_değer, işlem_kök, 0, 0));
}
int kopya_Dosya_tanımlayıcı(int Dosya_tanımlayıcı) { return çağrı_KR(jkoros_syscall(35, Dosya_tanımlayıcı, 0, 0, 0, 0)); }
int dosyaTanımlayıcısınıKonumaÇoğalt(int Dosya_tanımlayıcı, int yeniTanımlayıcı) { return çağrı_KR(jkoros_syscall(36, Dosya_tanımlayıcı, yeniTanımlayıcı, 0, 0, 0)); }
int dosyaDurumunuOku(int Dosya_tanımlayıcı, struct stat *Durum_değer) { return çağrı_KR(jkoros_syscall(37, Dosya_tanımlayıcı, (int)Durum_değer, 0, 0, 0)); }
int kaldırmak_Dosya_girdi_ad(const char *Dosya_girdi_ad) { return çağrı_KR(jkoros_syscall(38, (int)Dosya_girdi_ad, 0, 0, 0, 0)); }
int küme_Dosya_süre(int Dosya_tanımlayıcı, off_t bayt_BAĞ_DEĞ_SAY) { return çağrı_KR(jkoros_syscall(39, Dosya_tanımlayıcı, bayt_BAĞ_DEĞ_SAY, 0, 0, 0)); }
int commit_Dosyalar(int Dosya_tanımlayıcı) { return çağrı_KR(jkoros_syscall(47, Dosya_tanımlayıcı, 0, 0, 0, 0)); }
int denetim_Dosya_tanımlayıcı(int Dosya_tanımlayıcı, int komut, ...) {
    int değer = 0;
    if (komut == F_DUPFD || komut == F_DUPFD_CLOEXEC || komut == F_SETFD || komut == F_SETFL) {
        __builtin_va_list bağımsız_değişkenler;
        __builtin_va_start(bağımsız_değişkenler, komut); değer = __builtin_va_arg(bağımsız_değişkenler, int); __builtin_va_end(bağımsız_değişkenler);
    }
    return çağrı_KR(jkoros_syscall(40, Dosya_tanımlayıcı, komut, değer, 0, 0));
}

int open(const char *Dosya_girdi_ad, int açık_Ayarlar, ...) {
    mode_t izin_verme_izin = 0;
    if (açık_Ayarlar & O_CREAT) {
        __builtin_va_list bağımsız_değişkenler;
        __builtin_va_start(bağımsız_değişkenler, açık_Ayarlar);
        izin_verme_izin = __builtin_va_arg(bağımsız_değişkenler, mode_t);
        __builtin_va_end(bağımsız_değişkenler);
    }
    return açık_Dosya(Dosya_girdi_ad, açık_Ayarlar, izin_verme_izin);
}
int creat(const char *Dosya_girdi_ad, mode_t izin_verme_izin) {
    return açmak_Dosya(Dosya_girdi_ad, izin_verme_izin);
}
ssize_t read(int Dosya_tanımlayıcı, void *veri, size_t bayt_BAĞ_DEĞ_SAY) {
    return dosyaVerisiniOku(Dosya_tanımlayıcı, veri, bayt_BAĞ_DEĞ_SAY);
}
ssize_t write(int Dosya_tanımlayıcı, const void *veri, size_t bayt_BAĞ_DEĞ_SAY) {
    return yazma_Dosya_veri(Dosya_tanımlayıcı, veri, bayt_BAĞ_DEĞ_SAY);
}
int close(int Dosya_tanımlayıcı) {
    return Kapat_Dosya(Dosya_tanımlayıcı);
}
off_t lseek(int Dosya_tanımlayıcı, off_t Ofset_değer, int işlem_kök) {
    return arama_Dosya(Dosya_tanımlayıcı, Ofset_değer, işlem_kök);
}
int dup(int Dosya_tanımlayıcı) {
    return kopya_Dosya_tanımlayıcı(Dosya_tanımlayıcı);
}
int dup2(int Dosya_tanımlayıcı, int yeniTanımlayıcı) {
    return dosyaTanımlayıcısınıKonumaÇoğalt(Dosya_tanımlayıcı, yeniTanımlayıcı);
}
int unlink(const char *Dosya_girdi_ad) {
    return kaldırmak_Dosya_girdi_ad(Dosya_girdi_ad);
}
int ftruncate(int Dosya_tanımlayıcı, off_t bayt_BAĞ_DEĞ_SAY) {
    return küme_Dosya_süre(Dosya_tanımlayıcı, bayt_BAĞ_DEĞ_SAY);
}
int fsync(int Dosya_tanımlayıcı) {
    return commit_Dosyalar(Dosya_tanımlayıcı);
}
int fstat(int Dosya_tanımlayıcı, struct stat *Durum_değer) {
    return dosyaDurumunuOku(Dosya_tanımlayıcı, Durum_değer);
}
int fcntl(int Dosya_tanımlayıcı, int komut, ...) {
    int değer = 0;
    if (komut == F_DUPFD || komut == F_DUPFD_CLOEXEC || komut == F_SETFD || komut == F_SETFL) {
        __builtin_va_list bağımsız_değişkenler;
        __builtin_va_start(bağımsız_değişkenler, komut); değer = __builtin_va_arg(bağımsız_değişkenler, int); __builtin_va_end(bağımsız_değişkenler);
    }
    return denetim_Dosya_tanımlayıcı(Dosya_tanımlayıcı, komut, değer);
}
