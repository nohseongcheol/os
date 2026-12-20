#ifndef yerel_kullanıcı_Ara_Başlık
#define yerel_kullanıcı_Ara_Başlık
#include <stdint.h>
#include <stddef.h>
// JKOROS ABI v1: x8=çağrıYap Dizin, x0..x5=bağımsız_değişkenler, x0=sonuç/Negatif_değer hata. Linux ABI 아님.
static inline intptr_t kullanıcıÇağrısı(uintptr_t Dizin, uintptr_t birinciİşlenen, uintptr_t SANİYE_işlenen, uintptr_t üçüncüİşlenen,
                                uintptr_t dördüncüİşlenen, uintptr_t beşinciİşlenen, uintptr_t altıncıİşlenen) {
    register uintptr_t yazmaç_sıfır __asm__("x0") = birinciİşlenen;
    register uintptr_t birinciYazmaç __asm__("x1") = SANİYE_işlenen;
    register uintptr_t ikinciYazmaç __asm__("x2") = üçüncüİşlenen;
    register uintptr_t üçüncüYazmaç __asm__("x3") = dördüncüİşlenen;
    register uintptr_t dördüncüYazmaç __asm__("x4") = beşinciİşlenen;
    register uintptr_t beşinciYazmaç __asm__("x5") = altıncıİşlenen;
    register uintptr_t sekizinciYazmaç __asm__("x8") = Dizin;
    __asm__ volatile("svc #0" : "+r"(yazmaç_sıfır) : "r"(birinciYazmaç), "r"(ikinciYazmaç), "r"(üçüncüYazmaç), "r"(dördüncüYazmaç), "r"(beşinciYazmaç), "r"(sekizinciYazmaç) : "memory", "cc");
    return (intptr_t)yazmaç_sıfır;
}
static inline intptr_t ekranDikdörtgeni(unsigned x_koordinatı, unsigned Y_koordinat, unsigned istenenGenişlikDeğeri, unsigned istenenYükseklikDeğeri, unsigned kırmızıYeşilMaviRenk) {
    return kullanıcıÇağrısı(13, x_koordinatı, Y_koordinat, kırmızıYeşilMaviRenk, istenenGenişlikDeğeri, istenenYükseklikDeğeri, 0);
}
static inline intptr_t kullanıcı_Bellek_Bitiş(uintptr_t sonlanış) { return kullanıcıÇağrısı(8, sonlanış, 0, 0, 0, 0, 0); }
static inline intptr_t ekranGenişliğiniOku(void) { return kullanıcıÇağrısı(22, 0, 0, 0, 0, 0, 0); }
static inline intptr_t ekranYüksekliğiniOku(void) { return kullanıcıÇağrısı(22, 1, 0, 0, 0, 0, 0); }
static inline intptr_t ekranTuşunuBekle(void) {
    intptr_t sonuç = kullanıcıÇağrısı(16, 0, 0, 0, 0, 0, 0);
    if (sonuç < 0) return sonuç;
    do { sonuç = kullanıcıÇağrısı(16, 1, 0, 0, 0, 0, 0); } while (sonuç == -11);
    kullanıcıÇağrısı(16, 2, 0, 0, 0, 0, 0);
    return sonuç;
}
static inline intptr_t kullanıcı_bağımsız_değişken_BAĞ_DEĞ_SAY(void) { return kullanıcıÇağrısı(15, UINTPTR_MAX, 0, 0, 0, 0, 0); }
static inline intptr_t kullanıcı_bağımsız_değişken(unsigned Dizin, char *içerik_değer, size_t Boyut) {
    return kullanıcıÇağrısı(15, Dizin, (uintptr_t)içerik_değer, Boyut, 0, 0, 0);
}
#endif
