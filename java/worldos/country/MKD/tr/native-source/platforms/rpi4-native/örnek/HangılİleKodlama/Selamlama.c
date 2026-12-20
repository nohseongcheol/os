#include "Dosya_ABI.h"
int Start_kullanıcı_program(int bağımsız_değişkenler) {
    (void)bağımsız_değişkenler;
    const char selamlamaMetni[] = "C에서 한글 이름과 posix-kor çağrıYap\n";
    int Belgeler = açık_Dosya("C인사.txt", R_W | YoksaOluştur | kesmek_içindekiler, 0600);
    if (Belgeler < 0) return 1;
    girdiÇıktıSonuçTürü kayıtSayısı = yazma_Dosya_veri(Belgeler, selamlamaMetni, sizeof(selamlamaMetni) - 1);
    Kapat_Dosya(Belgeler);
    yazma_Dosya_veri(1, selamlamaMetni, sizeof(selamlamaMetni) - 1);
    return kayıtSayısı == sizeof(selamlamaMetni) - 1 ? 0 : 2;
}
