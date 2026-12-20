#include "../adlandırma/makineBağlantıAdları.h"
// AOT 슬롯은 uintptr_t. Java 도구의 dosya/metinÇıktısı/인수는 tümünüDerle EL0 SVC를 거친다.
#include "çağrıYap.h"
#include "java-resources.h"
#include "paket_iş.h"
typedef uintptr_t makine_Word;
static int alan_değer;
static int jarEtkinMi, jarKaydır;
static makine_Word iletilenArgüman[8][257];
static unsigned bekleyenVekilKodBirimi;
extern int32_t javaGirdisi(void);
static intptr_t çağrıYap(unsigned öğe_BAĞ_DEĞ_SAY, makine_Word ilkDeğer, makine_Word SANİYE_değer, makine_Word kod_noktası) {
    return kullanıcıÇağrısı(öğe_BAĞ_DEĞ_SAY, ilkDeğer, SANİYE_değer, kod_noktası, 0, 0, 0);
}
static void baytDeğerleri(const char *veri_konum, size_t öğe_BAĞ_DEĞ_SAY) { çağrıYap(1, 1, (makine_Word)veri_konum, öğe_BAĞ_DEĞ_SAY); }
static void karakter(unsigned kod_noktası) {
    unsigned char veri[4]; unsigned öğe_BAĞ_DEĞ_SAY = 0;
    if (kod_noktası < 128) veri[öğe_BAĞ_DEĞ_SAY++] = kod_noktası;
    else if (kod_noktası < 2048) { veri[öğe_BAĞ_DEĞ_SAY++] = 0xc0 | (kod_noktası >> 6); veri[öğe_BAĞ_DEĞ_SAY++] = 0x80 | (kod_noktası & 63); }
    else if (kod_noktası < 65536) { veri[öğe_BAĞ_DEĞ_SAY++] = 0xe0 | (kod_noktası >> 12); veri[öğe_BAĞ_DEĞ_SAY++] = 0x80 | ((kod_noktası >> 6) & 63); veri[öğe_BAĞ_DEĞ_SAY++] = 0x80 | (kod_noktası & 63); }
    else { veri[öğe_BAĞ_DEĞ_SAY++] = 0xf0 | (kod_noktası >> 18); veri[öğe_BAĞ_DEĞ_SAY++] = 0x80 | ((kod_noktası >> 12) & 63); veri[öğe_BAĞ_DEĞ_SAY++] = 0x80 | ((kod_noktası >> 6) & 63); veri[öğe_BAĞ_DEĞ_SAY++] = 0x80 | (kod_noktası & 63); }
    baytDeğerleri((const char *)veri, öğe_BAĞ_DEĞ_SAY);
}
makine_Word araç_karakter(makine_Word değer) {
    unsigned kod_noktası = değer;
    if (bekleyenVekilKodBirimi) {
        unsigned üstKısım = bekleyenVekilKodBirimi; bekleyenVekilKodBirimi = 0;
        if (kod_noktası >= 0xdc00 && kod_noktası <= 0xdfff) { karakter(0x10000 + ((üstKısım - 0xd800) << 10) + kod_noktası - 0xdc00); return 1; }
        karakter(0xfffd);
    }
    if (kod_noktası >= 0xd800 && kod_noktası <= 0xdbff) bekleyenVekilKodBirimi = kod_noktası;
    else karakter(kod_noktası > 0x10ffff || (kod_noktası >= 0xdc00 && kod_noktası <= 0xdfff) ? 0xfffd : kod_noktası);
    return 1;
}
makine_Word araçYazdır(makine_Word değer) {
    const makine_Word *dize_veri = (const makine_Word *)değer;
    for (makine_Word sıraDizini = 0; sıraDizini < dize_veri[0]; sıraDizini++) araç_karakter(dize_veri[sıraDizini + 1]);
    return dize_veri[0];
}
static int yol(makine_Word nesne_Başvuru, char KR_veri[512]) {
    const makine_Word *ilkDeğer = (const makine_Word *)nesne_Başvuru;
    unsigned kullanılanKapasite = 0;
    for (makine_Word sıraDizini = 1; sıraDizini <= ilkDeğer[0] && ilkDeğer[sıraDizini]; sıraDizini++) {
        unsigned kod_noktası = ilkDeğer[sıraDizini];
        // UTF-16 -> UTF-8. 기존 도구의 char[] metot_mod 경로와 호환한다.
        if (kod_noktası >= 0xd800 && kod_noktası <= 0xdbff && sıraDizini < ilkDeğer[0] && ilkDeğer[sıraDizini + 1] >= 0xdc00 && ilkDeğer[sıraDizini + 1] <= 0xdfff)
            { unsigned düşükDeğer = ilkDeğer[++sıraDizini]; kod_noktası = 0x10000 + ((kod_noktası - 0xd800) << 10) + düşükDeğer - 0xdc00; }
        else if (kod_noktası >= 0xd800 && kod_noktası <= 0xdfff) return -22;
        unsigned öğe_BAĞ_DEĞ_SAY = kod_noktası < 128 ? 1 : kod_noktası < 2048 ? 2 : kod_noktası < 65536 ? 3 : 4;
        if (kullanılanKapasite + öğe_BAĞ_DEĞ_SAY > 511) return -36;
        if (öğe_BAĞ_DEĞ_SAY == 1) KR_veri[kullanılanKapasite++] = kod_noktası;
        else {
            KR_veri[kullanılanKapasite++] = (öğe_BAĞ_DEĞ_SAY == 2 ? 0xc0 : öğe_BAĞ_DEĞ_SAY == 3 ? 0xe0 : 0xf0) | (kod_noktası >> (6 * (öğe_BAĞ_DEĞ_SAY - 1)));
            for (unsigned içSıra = öğe_BAĞ_DEĞ_SAY - 1; içSıra; içSıra--) KR_veri[kullanılanKapasite++] = 0x80 | ((kod_noktası >> (6 * (içSıra - 1))) & 63);
        }
    }
    KR_veri[kullanılanKapasite] = 0; return kullanılanKapasite ? 0 : -22;
}
makine_Word araç_açık(makine_Word İsim, makine_Word Yapılandırma_BITS) {
    char veri_konum[512]; int hata = yol(İsim, veri_konum);
    return (uint32_t)(hata ? hata : çağrıYap(3, (makine_Word)veri_konum, Yapılandırma_BITS, 0));
}
makine_Word araç_Kapat(makine_Word dosya_tanıtıcısı) { return (uint32_t)çağrıYap(4, dosya_tanıtıcısı, 0, 0); }
makine_Word araçBaytOku(makine_Word dosya_tanıtıcısı) {
    unsigned char SANİYE_değer; intptr_t öğe_BAĞ_DEĞ_SAY = çağrıYap(2, dosya_tanıtıcısı, (makine_Word)&SANİYE_değer, 1);
    return (uint32_t)(öğe_BAĞ_DEĞ_SAY == 1 ? SANİYE_değer : öğe_BAĞ_DEĞ_SAY == 0 ? 256 : öğe_BAĞ_DEĞ_SAY);
}
makine_Word araç_yazma_bayt(makine_Word dosya_tanıtıcısı, makine_Word değer) {
    unsigned char SANİYE_değer = değer; return (uint32_t)çağrıYap(1, dosya_tanıtıcısı, (makine_Word)&SANİYE_değer, 1);
}
makine_Word araçOku(makine_Word İsim, makine_Word hedef_veri_ADRES) {
    if (jarEtkinMi) {
        char veri_konum[512]; int hata = yol(İsim, veri_konum); if (hata) return (uint32_t)hata;
        unsigned öğe_BAĞ_DEĞ_SAY = 0; while (veri_konum[öğe_BAĞ_DEĞ_SAY]) öğe_BAĞ_DEĞ_SAY++;
        if (öğe_BAĞ_DEĞ_SAY >= 6) for (unsigned sıraDizini = 0; sıraDizini < öğe_BAĞ_DEĞ_SAY - 6; sıraDizini++) if (veri_konum[sıraDizini] == '.') veri_konum[sıraDizini] = '/';
        unsigned char baytDeğerleri[16384]; makine_Word *hedef_değer_konum = (makine_Word *)hedef_veri_ADRES;
        int GETİRİ_BAĞ_DEĞ_SAY = jarOku(veri_konum, baytDeğerleri, hedef_değer_konum[0] < sizeof(baytDeğerleri) ? hedef_değer_konum[0] : sizeof(baytDeğerleri));
        if (GETİRİ_BAĞ_DEĞ_SAY >= 0) { for (int sıraDizini = 0; sıraDizini < GETİRİ_BAĞ_DEĞ_SAY; sıraDizini++) hedef_değer_konum[sıraDizini + 1] = baytDeğerleri[sıraDizini]; return GETİRİ_BAĞ_DEĞ_SAY; }
        if (GETİRİ_BAĞ_DEĞ_SAY != -2) return (uint32_t)GETİRİ_BAĞ_DEĞ_SAY;
    }
    int dosya_tanıtıcısı = jarEtkinMi ? -2 : (int32_t)araç_açık(İsim, 0);
    if (dosya_tanıtıcısı < 0) {
        char veri_konum[512]; int hata = yol(İsim, veri_konum); if (hata) return (uint32_t)hata;
        for (unsigned sıraDizini = 0; sıraDizini < sizeof(javaSınıfListesi) / sizeof(javaSınıfListesi[0]); sıraDizini++) {
            const char *Sonraki_Ofset = javaSınıfListesi[sıraDizini].İsim; unsigned içSıra = 0;
            while (veri_konum[içSıra] && veri_konum[içSıra] == Sonraki_Ofset[içSıra]) içSıra++;
            if (veri_konum[içSıra] || Sonraki_Ofset[içSıra]) continue;
            makine_Word *hedef_değer_konum = (makine_Word *)hedef_veri_ADRES;
            if (hedef_değer_konum[0] < javaSınıfListesi[sıraDizini].Boyut) return (uint32_t)-27;
            for (içSıra = 0; içSıra < javaSınıfListesi[sıraDizini].Boyut; içSıra++) hedef_değer_konum[içSıra + 1] = javaSınıfListesi[sıraDizini].veri[içSıra];
            return javaSınıfListesi[sıraDizini].Boyut;
        }
        return (uint32_t)dosya_tanıtıcısı;
    }
    makine_Word *ilkDeğer = (makine_Word *)hedef_veri_ADRES;
    intptr_t Boyut = çağrıYap(9, dosya_tanıtıcısı, 0, 0), Bitenler_tutar = 0;
    if (Boyut < 0 || (makine_Word)Boyut > ilkDeğer[0]) { araç_Kapat(dosya_tanıtıcısı); return (uint32_t)(Boyut < 0 ? Boyut : -27); }
    unsigned char veri_bloğu[256];
    while (Bitenler_tutar < Boyut) {
        intptr_t öğe_BAĞ_DEĞ_SAY = çağrıYap(2, dosya_tanıtıcısı, (makine_Word)veri_bloğu, Boyut - Bitenler_tutar < 256 ? Boyut - Bitenler_tutar : 256);
        if (öğe_BAĞ_DEĞ_SAY <= 0) { araç_Kapat(dosya_tanıtıcısı); return (uint32_t)(öğe_BAĞ_DEĞ_SAY ? öğe_BAĞ_DEĞ_SAY : -5); }
        for (intptr_t sıraDizini = 0; sıraDizini < öğe_BAĞ_DEĞ_SAY; sıraDizini++) ilkDeğer[1 + Bitenler_tutar + sıraDizini] = veri_bloğu[sıraDizini];
        Bitenler_tutar += öğe_BAĞ_DEĞ_SAY;
    }
    araç_Kapat(dosya_tanıtıcısı); return Bitenler_tutar;
}
makine_Word araç_yazma(makine_Word İsim, makine_Word özgünVeri, makine_Word girdi_BAĞ_DEĞ_SAY) {
    const makine_Word *ilkDeğer = (const makine_Word *)özgünVeri;
    if (girdi_BAĞ_DEĞ_SAY > ilkDeğer[0] || girdi_BAĞ_DEĞ_SAY > 16384) return (uint32_t)-27;
    int dosya_tanıtıcısı = (int32_t)araç_açık(İsim, 577); if (dosya_tanıtıcısı < 0) return (uint32_t)dosya_tanıtıcısı;
    unsigned char veri_bloğu[256]; makine_Word Bitenler_tutar = 0;
    while (Bitenler_tutar < girdi_BAĞ_DEĞ_SAY) {
        makine_Word öğe_BAĞ_DEĞ_SAY = girdi_BAĞ_DEĞ_SAY - Bitenler_tutar < 256 ? girdi_BAĞ_DEĞ_SAY - Bitenler_tutar : 256;
        for (makine_Word sıraDizini = 0; sıraDizini < öğe_BAĞ_DEĞ_SAY; sıraDizini++) veri_bloğu[sıraDizini] = ilkDeğer[1 + Bitenler_tutar + sıraDizini];
        intptr_t sonuç = çağrıYap(1, dosya_tanıtıcısı, (makine_Word)veri_bloğu, öğe_BAĞ_DEĞ_SAY);
        if (sonuç <= 0) { araç_Kapat(dosya_tanıtıcısı); return (uint32_t)(sonuç ? sonuç : -5); }
        Bitenler_tutar += sonuç;
    }
    araç_Kapat(dosya_tanıtıcısı); return girdi_BAĞ_DEĞ_SAY;
}
makine_Word araçArgümanSayısı(void) { return çağrıYap(15, UINTPTR_MAX, 0, 0) - (jarEtkinMi ? jarKaydır : 0); }
makine_Word araç_bağımsız_değişken(makine_Word ARA_Dizin) {
    static const makine_Word boş_değer[1] = {0};
    if (ARA_Dizin >= 8) return (makine_Word)boş_değer;
    unsigned char artış[256]; intptr_t öğe_BAĞ_DEĞ_SAY;
    if (jarEtkinMi && ARA_Dizin == 0) { const char *veri_konum = jarAna(); öğe_BAĞ_DEĞ_SAY = 0; while (veri_konum[öğe_BAĞ_DEĞ_SAY] && öğe_BAĞ_DEĞ_SAY < 255) { artış[öğe_BAĞ_DEĞ_SAY] = veri_konum[öğe_BAĞ_DEĞ_SAY]; öğe_BAĞ_DEĞ_SAY++; } }
    else öğe_BAĞ_DEĞ_SAY = çağrıYap(15, ARA_Dizin + (jarEtkinMi ? jarKaydır : 0), (makine_Word)artış, sizeof(artış));
    if (öğe_BAĞ_DEĞ_SAY < 0) return (makine_Word)boş_değer;
    makine_Word *KR_veri = iletilenArgüman[ARA_Dizin]; unsigned girdi_BAĞ_DEĞ_SAY = 0;
    for (intptr_t sıraDizini = 0; sıraDizini < öğe_BAĞ_DEĞ_SAY;) {
        unsigned kod_noktası = artış[sıraDizini++], devamıVarMı = kod_noktası < 128 ? 0 : kod_noktası >= 0xc2 && kod_noktası < 0xe0 ? 1 : kod_noktası < 0xf0 && kod_noktası >= 0xe0 ? 2 : kod_noktası >= 0xf0 && kod_noktası <= 0xf4 ? 3 : 4;
        if (devamıVarMı == 4 || sıraDizini + devamıVarMı > öğe_BAĞ_DEĞ_SAY) { KR_veri[++girdi_BAĞ_DEĞ_SAY] = 0xfffd; continue; }
        unsigned enKüçükVeri = devamıVarMı == 1 ? 128 : devamıVarMı == 2 ? 2048 : devamıVarMı == 3 ? 65536 : 0;
        if (devamıVarMı) kod_noktası &= (1u << (6 - devamıVarMı)) - 1;
        unsigned içSıra = 0;
        while (içSıra < devamıVarMı && (artış[sıraDizini] & 0xc0) == 0x80) { kod_noktası = (kod_noktası << 6) | (artış[sıraDizini++] & 63); içSıra++; }
        if (içSıra != devamıVarMı || kod_noktası < enKüçükVeri || kod_noktası > 0x10ffff || (kod_noktası >= 0xd800 && kod_noktası <= 0xdfff)) kod_noktası = 0xfffd;
        if (kod_noktası >= 65536) { kod_noktası -= 65536; KR_veri[++girdi_BAĞ_DEĞ_SAY] = 0xd800 | (kod_noktası >> 10); KR_veri[++girdi_BAĞ_DEĞ_SAY] = 0xdc00 | (kod_noktası & 1023); }
        else KR_veri[++girdi_BAĞ_DEĞ_SAY] = kod_noktası;
    }
    KR_veri[0] = girdi_BAĞ_DEĞ_SAY; return (makine_Word)KR_veri;
}
makine_Word araç_Tip(void) { return alan_değer; }
void çekirdekPaniği(const char *uyarı_SMS) {
    const char *veri_konum = uyarı_SMS; while (*veri_konum) veri_konum++;
    baytDeğerleri("Java tool runtime error: ", 25); baytDeğerleri(uyarı_SMS, veri_konum - uyarı_SMS); karakter(10);
    çağrıYap(6, 1, 0, 0); for (;;) {}
}
int Start_kullanıcı_program(int metot_mod) {
    alan_değer = metot_mod;
    unsigned char ilkGirdi[256]; intptr_t öğe_BAĞ_DEĞ_SAY = çağrıYap(15, 0, (makine_Word)ilkGirdi, sizeof(ilkGirdi));
    if (metot_mod == 2 || (metot_mod == 1 && öğe_BAĞ_DEĞ_SAY == 4 && ilkGirdi[0] == '-' && ilkGirdi[1] == 'j' && ilkGirdi[2] == 'a' && ilkGirdi[3] == 'r')) {
        jarKaydır = metot_mod == 2 ? 0 : 1;
        char Dosya_girdi_ad[256]; intptr_t süre_veri = çağrıYap(15, jarKaydır, (makine_Word)Dosya_girdi_ad, sizeof(Dosya_girdi_ad));
        if (süre_veri <= 0 || jarAç(Dosya_girdi_ad) < 0) {
            static const char hata[] = "JAR error: invalid/unsupported archive or Main-Class\n";
            baytDeğerleri(hata, sizeof(hata) - 1); return 1;
        }
        jarEtkinMi = 1;
    }
    int sonuç = javaGirdisi();
    if (bekleyenVekilKodBirimi) karakter(0xfffd);
    return sonuç;
}

// UDP는 Öz 커널의 SVC를 통과하며 geçerli_öğe 127.0.0.1만 제공한다.
struct javaAdresi { uint16_t Aile, bağlantı_noktası_numarası; uint32_t ADRES; unsigned char sıfır_değer[8]; };
static struct javaAdresi UDP_ADRES(unsigned bağlantı_noktası_numarası) {
    struct javaAdresi ilkDeğer = {2, (uint16_t)((bağlantı_noktası_numarası << 8) | (bağlantı_noktası_numarası >> 8)), 0x0100007f, {0}}; return ilkDeğer;
}
makine_Word araç_UDP_açık(makine_Word bağlantı_noktası_numarası) {
    intptr_t dosya_tanıtıcısı = çağrıYap(32, 2, 2, 17); if (dosya_tanıtıcısı < 0) return (uint32_t)dosya_tanıtıcısı;
    struct javaAdresi ilkDeğer = UDP_ADRES(bağlantı_noktası_numarası);
    ilkDeğer.ADRES = 0;
    intptr_t Durum_değer = çağrıYap(33, dosya_tanıtıcısı, (makine_Word)&ilkDeğer, sizeof(ilkDeğer));
    if (Durum_değer < 0) { araç_Kapat(dosya_tanıtıcısı); return (uint32_t)Durum_değer; }
    return dosya_tanıtıcısı;
}
makine_Word araç_UDP_göndermek(makine_Word dosya_tanıtıcısı, makine_Word bağlantı_noktası_numarası, makine_Word DİZİ_değer, makine_Word süre_değer) {
    const makine_Word *özgünAdres = (const makine_Word *)DİZİ_değer; unsigned char veri[512];
    if (süre_değer > 512 || süre_değer > özgünAdres[0]) return (uint32_t)-90;
    for (makine_Word sıraDizini = 0; sıraDizini < süre_değer; sıraDizini++) veri[sıraDizini] = özgünAdres[sıraDizini + 1];
    struct javaAdresi ilkDeğer = UDP_ADRES(bağlantı_noktası_numarası);
    return (uint32_t)kullanıcıÇağrısı(34, dosya_tanıtıcısı, (makine_Word)veri, süre_değer, 0, (makine_Word)&ilkDeğer, sizeof(ilkDeğer));
}
static uint32_t baytSırasınıTersÇevir(uint32_t öğe_BAĞ_DEĞ_SAY) { return (öğe_BAĞ_DEĞ_SAY>>24)|((öğe_BAĞ_DEĞ_SAY>>8)&0xff00)|((öğe_BAĞ_DEĞ_SAY<<8)&0xff0000)|(öğe_BAĞ_DEĞ_SAY<<24); }
makine_Word araç_UDP_göndermek_ADRES(makine_Word dosya_tanıtıcısı, makine_Word ADRES, makine_Word bağlantı_noktası_numarası, makine_Word DİZİ_değer, makine_Word süre_değer) {
    const makine_Word *özgünAdres = (const makine_Word *)DİZİ_değer; unsigned char veri[512];
    if (süre_değer > 512 || süre_değer > özgünAdres[0]) return (uint32_t)-90;
    for (makine_Word sıraDizini = 0; sıraDizini < süre_değer; sıraDizini++) veri[sıraDizini] = özgünAdres[sıraDizini + 1];
    struct javaAdresi ilkDeğer = UDP_ADRES(bağlantı_noktası_numarası); ilkDeğer.ADRES = baytSırasınıTersÇevir(ADRES);
    return (uint32_t)kullanıcıÇağrısı(34, dosya_tanıtıcısı, (makine_Word)veri, süre_değer, 0, (makine_Word)&ilkDeğer, sizeof(ilkDeğer));
}
makine_Word araç_bağla(makine_Word dosya_tanıtıcısı, makine_Word ADRES, makine_Word bağlantı_noktası_numarası) {
    struct javaAdresi ilkDeğer = UDP_ADRES(bağlantı_noktası_numarası); ilkDeğer.ADRES = baytSırasınıTersÇevir(ADRES);
    uint32_t çalıştır = çağrıYap(7, 0, 0, 0);
    for (;;) {
        intptr_t sonuç = çağrıYap(37, dosya_tanıtıcısı, (makine_Word)&ilkDeğer, sizeof(ilkDeğer));
        if (sonuç != -115) return (uint32_t)sonuç;
        if ((uint32_t)(çağrıYap(7, 0, 0, 0) - çalıştır) >= 1000) return (uint32_t)-110;
    }
}
makine_Word araçUDPAl(makine_Word dosya_tanıtıcısı, makine_Word DİZİ_değer, makine_Word tampon_kapasite) {
    makine_Word *hedef_ADRES_08bbd577 = (makine_Word *)DİZİ_değer; unsigned char veri[512];
    if (tampon_kapasite > 512 || hedef_ADRES_08bbd577[0] < 514) return (uint32_t)-90;
    struct javaAdresi ilkDeğer; unsigned süre_veri = sizeof(ilkDeğer);
    intptr_t öğe_BAĞ_DEĞ_SAY = kullanıcıÇağrısı(35, dosya_tanıtıcısı, (makine_Word)veri, tampon_kapasite, 0, (makine_Word)&ilkDeğer, (makine_Word)&süre_veri);
    if (öğe_BAĞ_DEĞ_SAY >= 0) { for (intptr_t sıraDizini = 0; sıraDizini < öğe_BAĞ_DEĞ_SAY; sıraDizini++) hedef_ADRES_08bbd577[sıraDizini + 1] = veri[sıraDizini]; hedef_ADRES_08bbd577[513] = (ilkDeğer.bağlantı_noktası_numarası << 8 | ilkDeğer.bağlantı_noktası_numarası >> 8) & 65535; hedef_ADRES_08bbd577[514] = baytSırasınıTersÇevir(ilkDeğer.ADRES); }
    return (uint32_t)öğe_BAĞ_DEĞ_SAY;
}
makine_Word araç_UDP_taşımak(makine_Word dosya_tanıtıcısı) {
    struct javaAdresi ilkDeğer; unsigned süre_veri = sizeof(ilkDeğer);
    intptr_t dönenDeğer = çağrıYap(36, dosya_tanıtıcısı, (makine_Word)&ilkDeğer, (makine_Word)&süre_veri);
    return (uint32_t)(dönenDeğer < 0 ? dönenDeğer : (ilkDeğer.bağlantı_noktası_numarası << 8 | ilkDeğer.bağlantı_noktası_numarası >> 8) & 65535);
}
makine_Word araçMilisaniyesi(void) { return (uint32_t)çağrıYap(7, 0, 0, 0); }
makine_Word araçEkranGenişliği(void) { return (uint32_t)ekranGenişliğiniOku(); }
makine_Word araçEkranYüksekliği(void) { return (uint32_t)ekranYüksekliğiniOku(); }
makine_Word araç_grafik_bekle(void) { return (uint32_t)ekranTuşunuBekle(); }
makine_Word araç_dikdörtgen(makine_Word x_koordinatı, makine_Word Y_koordinat, makine_Word istenenGenişlikDeğeri, makine_Word istenenYükseklikDeğeri, makine_Word pikselRengi) {
    return (uint32_t)kullanıcıÇağrısı(13, x_koordinatı, Y_koordinat, pikselRengi, istenenGenişlikDeğeri, istenenYükseklikDeğeri, 0);
}

makine_Word araç_akış(makine_Word Eylem,makine_Word dosya_tanıtıcısı,makine_Word değer){
    if(Eylem==0)return (uint32_t)çağrıYap(32,2,1,6);
    struct javaAdresi ilkDeğer=UDP_ADRES(değer);
    if(Eylem==1){ilkDeğer.ADRES=0;intptr_t dönenDeğer=çağrıYap(33,dosya_tanıtıcısı,(makine_Word)&ilkDeğer,sizeof(ilkDeğer));return (uint32_t)(dönenDeğer<0?dönenDeğer:çağrıYap(38,dosya_tanıtıcısı,4,0));}
    if(Eylem==2)return (uint32_t)çağrıYap(37,dosya_tanıtıcısı,(makine_Word)&ilkDeğer,sizeof(ilkDeğer));
    if(Eylem==3)return (uint32_t)çağrıYap(39,dosya_tanıtıcısı,0,0);
    if(Eylem==4)return araç_UDP_taşımak(dosya_tanıtıcısı);
    if(Eylem==5)return (uint32_t)çağrıYap(40,dosya_tanıtıcısı,0,0);
    return (uint32_t)-22;
}
makine_Word araç_GUI(makine_Word Eylem,makine_Word tanımlayıcı_değer,makine_Word ilkDeğer,makine_Word SANİYE_değer,makine_Word kod_noktası,makine_Word hedef_veri){return (uint32_t)kullanıcıÇağrısı(20,Eylem,tanımlayıcı_değer,ilkDeğer,SANİYE_değer,kod_noktası,hedef_veri);}
makine_Word araç_GUI_SMS(makine_Word tanımlayıcı_değer,makine_Word DİZİ_değer,makine_Word öğe_BAĞ_DEĞ_SAY){
    const makine_Word *özgünAdres=(const makine_Word *)DİZİ_değer;uint32_t veri[127];unsigned girdi_BAĞ_DEĞ_SAY=0;
    if(öğe_BAĞ_DEĞ_SAY>özgünAdres[0])return (uint32_t)-22;
    for(makine_Word sıraDizini=0;sıraDizini<öğe_BAĞ_DEĞ_SAY;sıraDizini++){unsigned karakter_kodlaması=özgünAdres[sıraDizini+1];if(karakter_kodlaması>=0xd800&&karakter_kodlaması<=0xdbff&&sıraDizini+1<öğe_BAĞ_DEĞ_SAY){unsigned düşükDeğer=özgünAdres[++sıraDizini+1];if(düşükDeğer<0xdc00||düşükDeğer>0xdfff)return (uint32_t)-22;karakter_kodlaması=0x10000+((karakter_kodlaması-0xd800)<<10)+düşükDeğer-0xdc00;}if(girdi_BAĞ_DEĞ_SAY==127)return (uint32_t)-22;veri[girdi_BAĞ_DEĞ_SAY++]=karakter_kodlaması;}
    return (uint32_t)kullanıcıÇağrısı(21,tanımlayıcı_değer,(makine_Word)veri,girdi_BAĞ_DEĞ_SAY,0,0,0);
}

extern __typeof__(araç_GUI) tool_gui __attribute__((alias("araç_GUI")));
extern __typeof__(araç_GUI_SMS) tool_gui_text __attribute__((alias("araç_GUI_SMS")));
extern __typeof__(araç_Kapat) tool_close __attribute__((alias("araç_Kapat")));
extern __typeof__(araç_Tip) tool_kind __attribute__((alias("araç_Tip")));
extern __typeof__(araç_UDP_açık) tool_udp_open __attribute__((alias("araç_UDP_açık")));
extern __typeof__(araç_UDP_göndermek) tool_udp_send __attribute__((alias("araç_UDP_göndermek")));
extern __typeof__(araç_UDP_göndermek_ADRES) tool_udp_send_address __attribute__((alias("araç_UDP_göndermek_ADRES")));
extern __typeof__(araç_UDP_taşımak) tool_udp_port __attribute__((alias("araç_UDP_taşımak")));
extern __typeof__(araç_akış) tool_stream __attribute__((alias("araç_akış")));
extern __typeof__(araç_açık) tool_open __attribute__((alias("araç_açık")));
extern __typeof__(araç_bağla) tool_connect __attribute__((alias("araç_bağla")));
extern __typeof__(araç_bağımsız_değişken) tool_argument __attribute__((alias("araç_bağımsız_değişken")));
extern __typeof__(araç_dikdörtgen) tool_rectangle __attribute__((alias("araç_dikdörtgen")));
extern __typeof__(araç_grafik_bekle) tool_graphics_wait __attribute__((alias("araç_grafik_bekle")));
extern __typeof__(araç_karakter) tool_character __attribute__((alias("araç_karakter")));
extern __typeof__(araç_yazma) tool_write __attribute__((alias("araç_yazma")));
extern __typeof__(araç_yazma_bayt) tool_write_byte __attribute__((alias("araç_yazma_bayt")));
extern __typeof__(araçMilisaniyesi) tool_millis __attribute__((alias("araçMilisaniyesi")));
extern __typeof__(araçBaytOku) tool_read_byte __attribute__((alias("araçBaytOku")));
extern __typeof__(araçArgümanSayısı) tool_argc __attribute__((alias("araçArgümanSayısı")));
extern __typeof__(araçOku) tool_read __attribute__((alias("araçOku")));
extern __typeof__(araçUDPAl) tool_udp_recv __attribute__((alias("araçUDPAl")));
extern __typeof__(araçYazdır) tool_print __attribute__((alias("araçYazdır")));
extern __typeof__(çekirdekPaniği) kernel_panic __attribute__((alias("çekirdekPaniği")));
