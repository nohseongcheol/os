#ifndef JKOROS_KOREAN_FILE_H
#define JKOROS_KOREAN_FILE_H
#include <errno.h>
#include <fcntl.h>
#include <unistd.h>
#include <sys/stat.h>
#ifdef __cplusplus
extern "C" {
#endif
int açık_Dosya(const char *Dosya_girdi_ad, int açık_Ayarlar, ...);
int açmak_Dosya(const char *Dosya_girdi_ad, mode_t izin_verme_izin);
ssize_t dosyaVerisiniOku(int Dosya_tanımlayıcı, void *veri, size_t bayt_BAĞ_DEĞ_SAY);
ssize_t yazma_Dosya_veri(int Dosya_tanımlayıcı, const void *veri, size_t bayt_BAĞ_DEĞ_SAY);
int Kapat_Dosya(int Dosya_tanımlayıcı);
off_t arama_Dosya(int Dosya_tanımlayıcı, off_t Ofset_değer, int işlem_kök);
int kopya_Dosya_tanımlayıcı(int Dosya_tanımlayıcı);
int dosyaTanımlayıcısınıKonumaÇoğalt(int Dosya_tanımlayıcı, int yeniTanımlayıcı);
int kaldırmak_Dosya_girdi_ad(const char *Dosya_girdi_ad);
int küme_Dosya_süre(int Dosya_tanımlayıcı, off_t bayt_BAĞ_DEĞ_SAY);
int commit_Dosyalar(int Dosya_tanımlayıcı);
int dosyaDurumunuOku(int Dosya_tanımlayıcı, struct stat *Durum_değer);
int denetim_Dosya_tanımlayıcı(int Dosya_tanımlayıcı, int komut, ...);
#ifdef __cplusplus
}
#endif
#define salt_okunur_değer O_RDONLY
#define sadece_yazılabilir_değer O_WRONLY
#define R_W O_RDWR
#define YoksaOluştur O_CREAT
#define yeniDosyaOluştur (O_CREAT | O_EXCL)
#define kesmek_içindekiler O_TRUNC
#define sonaEkle O_APPEND
#define beklemedenGeç O_NONBLOCK
#define Baştan SEEK_SET
#define geçerli_kök SEEK_CUR
#define Bitiş_origin SEEK_END
#define dosya_durumu stat
typedef size_t bayt_BAĞ_DEĞ_SAY_TÜR;
typedef ssize_t girdiÇıktıSonuçTürü;
typedef off_t Dosya_Ofset_TÜR;
#endif
