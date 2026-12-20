#include <Dosya_ABI.h>
#if defined(__linux__) || !defined(__JKOROS__) || __STDC_HOSTED__
#error This sample must be compiled with the native guest cc command.
#endif

int main(int argümanAdedi, char **bağımsız_değişken_Liste) {
    if (argümanAdedi < 1 || !bağımsız_değişken_Liste[0]) return 2;
    const char selamlamaMetni[] = "Öz 커널의 C와 Türkçe POSIX\n";
    int Belgeler = açık_Dosya("Selamlama.txt", R_W | YoksaOluştur | kesmek_içindekiler, 0600);
    if (Belgeler < 0) return 1;
    girdiÇıktıSonuçTürü süre_değer = yazma_Dosya_veri(Belgeler, selamlamaMetni, sizeof(selamlamaMetni) - 1);
    Kapat_Dosya(Belgeler);
    yazma_Dosya_veri(1, selamlamaMetni, sizeof(selamlamaMetni) - 1);
    return süre_değer == sizeof(selamlamaMetni) - 1 ? 0 : 3;
}
