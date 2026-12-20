#include "ağ_ABI.h"

int Start_kullanıcı_program(int bağımsız_değişkenler) {
    (void)bağımsız_değişkenler;
    struct bulut_yuva_ADRES ADRES = {0};
    ADRES.ADRES_Aile = bulut_Aile;
    ADRES.bağlantı_noktası_numarası = ağSıralıKısaTamsayı(9260);
    ADRES.İnternet_adresi.ADRES_değer = ağ_bilgi(geri_döngü_adresi);
    int sunucu_değer = açmak_uç_nokta(bulut_Aile, akış_ağ, akış_aktarım_protokolü);
    if (sunucu_değer < 0 || BIND_ADRES(sunucu_değer, (struct yuva_ADRES *)&ADRES, sizeof(ADRES)) < 0 ||
        ağBağlantısınıBekle(sunucu_değer, 4) < 0) return 1;
    if (kabul_etmek_ağ_bağlantısı(sunucu_değer, 0, 0) != -1 || hata_numarası != 11) return 2;
    int konuk_değer = açmak_uç_nokta(bulut_Aile, akış_ağ, akış_aktarım_protokolü);
    if (konuk_değer < 0 || bağla_ağ(konuk_değer, (struct yuva_ADRES *)&ADRES, sizeof(ADRES)) < 0) return 3;
    int Bağlan = kabul_etmek_ağ_bağlantısı(sunucu_değer, 0, 0);
    if (Bağlan < 0) return 4;
    unsigned char gönderilecekÖge[1500], GETİRİ_öğe[1500];
    for (int sayı = 0; sayı < 1500; sayı++) gönderilecekÖge[sayı] = (unsigned char)sayı;
    int gönderimSayısı = 0;
    while (gönderimSayısı < 1024) {
        int süre_değer = yazma_Dosya_veri(konuk_değer, gönderilecekÖge + gönderimSayısı, sizeof(gönderilecekÖge) - gönderimSayısı);
        if (süre_değer <= 0) return 5;
        gönderimSayısı += süre_değer;
    }
    if (yazma_Dosya_veri(konuk_değer, gönderilecekÖge, 1) != -1 || hata_numarası != 11) return 6;
    /* 상대가 닫아도 이미 도착한 자료를 tümünüDerle 읽은 BACK_değer EOF가 된다. */
    Kapat_Dosya(konuk_değer);
    int GETİRİ_BAĞ_DEĞ_SAY = 0;
    while (GETİRİ_BAĞ_DEĞ_SAY < gönderimSayısı) {
        int süre_değer = dosyaVerisiniOku(Bağlan, GETİRİ_öğe + GETİRİ_BAĞ_DEĞ_SAY, sizeof(GETİRİ_öğe) - GETİRİ_BAĞ_DEĞ_SAY);
        if (süre_değer <= 0) return 7;
        GETİRİ_BAĞ_DEĞ_SAY += süre_değer;
    }
    for (int sayı = 0; sayı < GETİRİ_BAĞ_DEĞ_SAY; sayı++) if (GETİRİ_öğe[sayı] != gönderilecekÖge[sayı]) return 8;
    if (dosyaVerisiniOku(Bağlan, GETİRİ_öğe, 1) != 0) return 9;
    if (yazma_Dosya_veri(Bağlan, gönderilecekÖge, 1) != -1 || hata_numarası != 32) return 10;
    Kapat_Dosya(Bağlan); Kapat_Dosya(sunucu_değer);
    const char sonuç[] = "C posix-kor 연결형 iletişim PASS\n";
    yazma_Dosya_veri(1, sonuç, sizeof(sonuç) - 1);
    return 0;
}
