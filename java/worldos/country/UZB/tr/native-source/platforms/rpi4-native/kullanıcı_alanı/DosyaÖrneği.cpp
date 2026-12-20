#include "Dosya_ABI.h"
#include "çağrıYap.h"
static int başlatıcı_değer;
static volatile int başlatıcı_çekirdek_değer = 72;
static volatile double kayan_nokta_çekirdek_değer = 1.25;
static int yokEdilmeSayısı;
struct test_başlatma { test_başlatma() { başlatıcı_değer = başlatıcı_çekirdek_değer + 1; } } statikAlanlarıBaşlat;
class Otomatik_Dosya {
    int Dizin;
public:
    explicit Otomatik_Dosya(const char *İsim) : Dizin(açık_Dosya(İsim, R_W | YoksaOluştur | kesmek_içindekiler, 0600)) {}
    ~Otomatik_Dosya() { if (Dizin >= 0) Kapat_Dosya(Dizin); yokEdilmeSayısı++; }
    int tanımlayıcı_girdi() const { return Dizin; }
};
extern "C" int Start_kullanıcı_program(int) {
    if (başlatıcı_değer != 73 || kullanıcıÇağrısı(0, 0, 0, 0, 0, 0, 0) != 1) return 1;
    double kayan_nokta_değer = kayan_nokta_çekirdek_değer * 2.0 + 0.5;
    if (kullanıcıÇağrısı(0, 0, 0, 0, 0, 0, 0) != 1 || kayan_nokta_değer != 3.0) return 16;
    static const char içerik_değer[] = "EL0 C++ → posix-kor → Java dosya · 안녕하세요 😀\n";
    char okunanDeğer[sizeof(içerik_değer)] = {};
    {
        Otomatik_Dosya dosya("kullanıcı_alanı.txt");
        int Dizin = dosya.tanımlayıcı_girdi();
        if (Dizin < 0 || yazma_Dosya_veri(Dizin, içerik_değer, sizeof(içerik_değer)) != sizeof(içerik_değer)) return 2;
        if (arama_Dosya(Dizin, 0, Baştan) || dosyaVerisiniOku(Dizin, okunanDeğer, sizeof(okunanDeğer)) != sizeof(okunanDeğer)) return 3;
        for (unsigned sıraDizini = 0; sıraDizini < sizeof(içerik_değer); sıraDizini++) if (okunanDeğer[sıraDizini] != içerik_değer[sıraDizini]) return 4;
    }
    if (yokEdilmeSayısı != 1) return 5;
    if (yazma_Dosya_veri(1, içerik_değer, sizeof(içerik_değer) - 1) != sizeof(içerik_değer) - 1) return 6;
    uintptr_t tabanGirdisi = kullanıcı_Bellek_Bitiş(0);
    if (tabanGirdisi != 0x02c00000 || kullanıcı_Bellek_Bitiş(tabanGirdisi + 8192) != (intptr_t)(tabanGirdisi + 8192)) return 7;
    volatile unsigned char *Bellek_değer = (volatile unsigned char *)tabanGirdisi;
    if (Bellek_değer[0] || Bellek_değer[8191]) return 8;
    Bellek_değer[8191] = 137;
    if (kullanıcı_Bellek_Bitiş(tabanGirdisi) != (intptr_t)tabanGirdisi || kullanıcı_Bellek_Bitiş(tabanGirdisi + 8192) != (intptr_t)(tabanGirdisi + 8192) || Bellek_değer[8191]) return 9;
    // 잘못된 kullanıcı_alanı işaretçi/번호는 오류이며 커널을 중단하지 않는다.
    if (yazma_Dosya_veri(1, (const void *)0x80000, 8) != -1 || hata_numarası != 14) return 10;
    if (dosyaVerisiniOku(0, (void *)içerik_değer, 1) != -1 || hata_numarası != 14) return 11;
    if (kullanıcıÇağrısı(999, 0, 0, 0, 0, 0, 0) != -38) return 12;
    intptr_t ekranAralığı = ekranGenişliğiniOku(), ekranUzunluğu = ekranYüksekliğiniOku();
    if (ekranAralığı <= 0 || ekranUzunluğu <= 0 || kullanıcıÇağrısı(13, ekranAralığı-1, ekranUzunluğu-1, 0, 2, 2, 0) != -22) return 13;
    if (ekranDikdörtgeni(470, 310, 80, 60, 0x40c050)) return 14;
    // 프로세스 Çıkış_program 시 열린 서술자가 자동 정리되어야 한다.
    if (açık_Dosya("kullanıcı_alanı.txt", salt_okunur_değer) < 0) return 15;
    return 0;
}
