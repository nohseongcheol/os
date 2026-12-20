#include "../adlandırma/makineBağlantıAdları.h"
#include "Dosya_ABI.h"
// 표준 C++ kitaplık 없는 freestanding C++11 program_f5044b9b. 커널에 statik_değer 링크한다.
extern "C" uintptr_t cppProgramlarınıSına(void) {
    const char içerik_değer[] = "C++ → Java çekirdek_değer · 한글 😀";
    unsigned char okunanDeğer[sizeof(içerik_değer)] = {};
    int dosya = açık_Dosya("sınamalar.txt", R_W | YoksaOluştur | kesmek_içindekiler, 0600);
    if (dosya < 0) return 1;
    if (yazma_Dosya_veri(dosya, içerik_değer, sizeof(içerik_değer)) != sizeof(içerik_değer)) return 2;
    if (arama_Dosya(dosya, 0, Baştan) != 0) return 3;
    if (dosyaVerisiniOku(dosya, okunanDeğer, sizeof(okunanDeğer)) != sizeof(okunanDeğer)) return 4;
    for (size_t sıraDizini = 0; sıraDizini < sizeof(içerik_değer); sıraDizini++) if (okunanDeğer[sıraDizini] != (unsigned char)içerik_değer[sıraDizini]) return 5;
    if (dosyaVerisiniOku(dosya, okunanDeğer, 1) != 0) return 6;
    if (commit_Dosyalar(dosya) != -1 || hata_numarası != 38) return 7;
    if (Kapat_Dosya(dosya) || Kapat_Dosya(dosya) != -1 || hata_numarası != 9) return 8;
    dosya = açık_Dosya("sınamalar.txt", salt_okunur_değer);
    if (dosya < 0 || yazma_Dosya_veri(dosya, içerik_değer, 1) != -1 || hata_numarası != 9) return 9;
    if (Kapat_Dosya(dosya)) return 10;
    dosya = açık_Dosya("sınamalar.txt", R_W | sonaEkle);
    if (dosya < 0 || arama_Dosya(dosya, 0, Baştan) != 0 || yazma_Dosya_veri(dosya, "!", 1) != 1 || dosya_boyutu(dosya) != sizeof(içerik_değer) + 1) return 11;
    if (küme_Dosya_süre(dosya, 2) || arama_Dosya(dosya, 4, Baştan) != 4) return 12;
    // append는 매 write 때 EOF를 사용한다.
    if (yazma_Dosya_veri(dosya, "x", 1) != 1 || dosya_boyutu(dosya) != 3 || Kapat_Dosya(dosya)) return 13;
    dosya = açık_Dosya("구멍.bin", R_W | YoksaOluştur | kesmek_içindekiler, 0600);
    if (dosya < 0 || arama_Dosya(dosya, 3, Baştan) != 3 || yazma_Dosya_veri(dosya, "z", 1) != 1) return 14;
    if (arama_Dosya(dosya, 0, Baştan) != 0 || dosyaVerisiniOku(dosya, okunanDeğer, 4) != 4 || okunanDeğer[0] || okunanDeğer[1] || okunanDeğer[2] || okunanDeğer[3] != 'z') return 15;
    if (kaldırmak_Dosya_girdi_ad("구멍.bin") || dosya_boyutu(dosya) != 4 || Kapat_Dosya(dosya)) return 16;
    if (açık_Dosya("구멍.bin", salt_okunur_değer) != -1 || hata_numarası != 2) return 17;
    if (açık_Dosya("sınamalar.txt", R_W | yeniDosyaOluştur, 0600) != -1 || hata_numarası != 17) return 18;
    if (açık_Dosya("../yasakDeğer", salt_okunur_değer) != -1) return 19;
    return 0;
}

extern "C" {
extern __typeof__(cppProgramlarınıSına) cpp_test __attribute__((alias("cppProgramlarınıSına")));
}
