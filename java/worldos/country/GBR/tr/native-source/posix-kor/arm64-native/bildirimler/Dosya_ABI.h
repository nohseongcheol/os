#ifndef JKOROS_ARM64_NATIVE_FILE_H
#define JKOROS_ARM64_NATIVE_FILE_H
#include <stddef.h>
#include <stdint.h>
#ifdef __cplusplus
extern "C" {
#endif
// 독립된 bare-metal ABI. Linux/i386의 헤더나 libc와 혼합하지 않는다.
typedef intptr_t girdiÇıktıSonuçTürü;
typedef size_t bayt_BAĞ_DEĞ_SAY_TÜR;
typedef int64_t Dosya_Ofset_TÜR;
int *pk_errno_location(void);
int pk_open(const char *yol, int açık_Ayarlar, ...);
girdiÇıktıSonuçTürü pk_read(int Dosya_tanımlayıcı, void *veri, size_t bayt_BAĞ_DEĞ_SAY);
girdiÇıktıSonuçTürü pk_write(int Dosya_tanımlayıcı, const void *veri, size_t bayt_BAĞ_DEĞ_SAY);
int pk_close(int Dosya_tanımlayıcı);
Dosya_Ofset_TÜR pk_lseek(int Dosya_tanımlayıcı, Dosya_Ofset_TÜR Ofset_değer, int arama_origin);
int pk_unlink(const char *yol);
int pk_ftruncate(int Dosya_tanımlayıcı, Dosya_Ofset_TÜR Boyut);
int pk_fsync(int Dosya_tanımlayıcı);
int pk_size(int Dosya_tanımlayıcı);
int açık_Dosya(const char *yol, int metot_mod, ...);
girdiÇıktıSonuçTürü dosyaVerisiniOku(int dosya, void *veri, size_t öğe_BAĞ_DEĞ_SAY);
girdiÇıktıSonuçTürü yazma_Dosya_veri(int dosya, const void *veri, size_t öğe_BAĞ_DEĞ_SAY);
int Kapat_Dosya(int dosya);
Dosya_Ofset_TÜR arama_Dosya(int dosya, Dosya_Ofset_TÜR ara, int işlem_kök);
int kaldırmak_Dosya_girdi_ad(const char *yol);
int küme_Dosya_süre(int dosya, Dosya_Ofset_TÜR Boyut);
int commit_Dosyalar(int dosya);
int dosya_boyutu(int dosya);
#ifdef __cplusplus
}
#endif
#define hata_numarası (*pk_errno_location())
#define salt_okunur_değer 0
#define sadece_yazılabilir_değer 1
#define R_W 2
#define YoksaOluştur 0x40
#define yeniDosyaOluştur 0xc0
#define kesmek_içindekiler 0x200
#define sonaEkle 0x400
#define Baştan 0
#define geçerli_kök 1
#define Bitiş_origin 2
#endif
