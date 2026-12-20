#include "Dosya_ABI.h"
class belge_yönetici {
    int Dizin;
public:
    belge_yönetici(const char *İsim) : Dizin(açık_Dosya(İsim, R_W | YoksaOluştur | kesmek_içindekiler, 0600)) {}
    ~belge_yönetici() { if (Dizin >= 0) Kapat_Dosya(Dizin); }
    girdiÇıktıSonuçTürü Yazma(const char *veri, bayt_BAĞ_DEĞ_SAY_TÜR Boyut) { return yazma_Dosya_veri(Dizin, veri, Boyut); }
};
extern "C" int Start_kullanıcı_program(int bağımsız_değişkenler) {
    (void)bağımsız_değişkenler;
    const char selamlamaMetni[] = "C++에서 한글 클래스와 posix-kor çağrıYap\n";
    belge_yönetici Belgeler("C++Selamlama.txt");
    yazma_Dosya_veri(1, selamlamaMetni, sizeof(selamlamaMetni) - 1);
    return Belgeler.Yazma(selamlamaMetni, sizeof(selamlamaMetni) - 1) == sizeof(selamlamaMetni) - 1 ? 0 : 1;
}
