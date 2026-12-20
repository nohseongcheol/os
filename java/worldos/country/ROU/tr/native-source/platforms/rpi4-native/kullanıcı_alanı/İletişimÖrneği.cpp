#include "ağ_ABI.h"
static bulut_yuva_ADRES ADRES(unsigned taşımak_değer) {
    bulut_yuva_ADRES değer = {}; değer.ADRES_Aile = bulut_Aile;
    değer.bağlantı_noktası_numarası = ağSıralıKısaTamsayı(taşımak_değer); değer.İnternet_adresi.ADRES_değer = ağ_bilgi(geri_döngü_adresi); return değer;
}
extern "C" int Start_kullanıcı_program(int) {
    int göndericiUçNokta = açmak_uç_nokta(bulut_Aile, veri_birimi_yuvası, 0);
    int alıcıUçNokta = açmak_uç_nokta(bulut_Aile, veri_birimi_yuvası, veri_birimi_protokol);
    if (göndericiUçNokta < 0 || alıcıUçNokta < 0) return 1;
    bulut_yuva_ADRES varışDeğeri = ADRES(7777), çıkışDeğeri = ADRES(7778), gönderilenAdres = {};
    yuva_ADRES_süre_TÜR ADRES_süre = sizeof(gönderilenAdres);
    if (BIND_ADRES(alıcıUçNokta, (yuva_ADRES *)&varışDeğeri, sizeof(varışDeğeri))) return 2;
    if (BIND_ADRES(göndericiUçNokta, (yuva_ADRES *)&varışDeğeri, sizeof(varışDeğeri)) != -1 || hata_numarası != 98) return 3;
    if (BIND_ADRES(göndericiUçNokta, (yuva_ADRES *)&çıkışDeğeri, sizeof(çıkışDeğeri))) return 4;
    static const char içerik_değer[] = "한글 UDP loopback 😀";
    char GETİRİ_değer[64] = {};
    if (göndermek_veri_birimi_veri(göndericiUçNokta, içerik_değer, sizeof(içerik_değer), 0, (yuva_ADRES *)&varışDeğeri, sizeof(varışDeğeri)) != sizeof(içerik_değer)) return 5;
    if (almak_veri_birimi_veri(alıcıUçNokta, (void *)içerik_değer, sizeof(içerik_değer), 0, 0, 0) != -1 || hata_numarası != 14) return 6;
    if (almak_veri_birimi_veri(alıcıUçNokta, GETİRİ_değer, sizeof(GETİRİ_değer), 0, (yuva_ADRES *)&gönderilenAdres, &ADRES_süre) != sizeof(içerik_değer)) return 7;
    if (ADRES_süre != sizeof(gönderilenAdres) || aygıtBaytSıralıKısaTamsayı(gönderilenAdres.bağlantı_noktası_numarası) != 7778 || cihaz_düzen_bilgi(gönderilenAdres.İnternet_adresi.ADRES_değer) != geri_döngü_adresi) return 8;
    for (unsigned sıraDizini = 0; sıraDizini < sizeof(içerik_değer); sıraDizini++) if (GETİRİ_değer[sıraDizini] != içerik_değer[sıraDizini]) return 9;
    if (almak_veri_birimi_veri(alıcıUçNokta, GETİRİ_değer, sizeof(GETİRİ_değer), 0, 0, 0) != -1 || hata_numarası != 11) return 10;
    if (göndermek_veri_birimi_veri(alıcıUçNokta, GETİRİ_değer, sizeof(içerik_değer), 0, (yuva_ADRES *)&gönderilenAdres, sizeof(gönderilenAdres)) != sizeof(içerik_değer)) return 11;
    if (almak_veri_birimi_veri(göndericiUçNokta, GETİRİ_değer, 4, 0, 0, 0) != 4) return 12;
    if (almak_veri_birimi_veri(göndericiUçNokta, GETİRİ_değer, 4, 0, 0, 0) != -1 || hata_numarası != 11) return 13;
    for (int sıraDizini = 0; sıraDizini < 4; sıraDizini++) if (göndermek_veri_birimi_veri(göndericiUçNokta, içerik_değer, sizeof(içerik_değer), 0, (yuva_ADRES *)&varışDeğeri, sizeof(varışDeğeri)) != sizeof(içerik_değer)) return 14;
    if (göndermek_veri_birimi_veri(göndericiUçNokta, içerik_değer, sizeof(içerik_değer), 0, (yuva_ADRES *)&varışDeğeri, sizeof(varışDeğeri)) != -1 || hata_numarası != 11) return 15;
    for (int sıraDizini = 0; sıraDizini < 4; sıraDizini++) if (almak_veri_birimi_veri(alıcıUçNokta, GETİRİ_değer, sizeof(GETİRİ_değer), 0, 0, 0) != sizeof(içerik_değer)) return 16;
    if (göndermek_veri_birimi_veri(göndericiUçNokta, 0, 0, 0, (yuva_ADRES *)&varışDeğeri, sizeof(varışDeğeri)) != 0 ||
        almak_veri_birimi_veri(alıcıUçNokta, 0, 0, 0, 0, 0) != 0) return 21;
    varışDeğeri.İnternet_adresi.ADRES_değer = ağ_bilgi(0x08080808);
    if (göndermek_veri_birimi_veri(göndericiUçNokta, içerik_değer, sizeof(içerik_değer), 0, (yuva_ADRES *)&varışDeğeri, sizeof(varışDeğeri)) != -1 || hata_numarası != 101) return 17;
    if (açmak_uç_nokta(bulut_Aile, akış_ağ, veri_birimi_protokol) != -1 || hata_numarası != 93) return 18;
    ADRES_süre = sizeof(gönderilenAdres);
    if (soketAdresiniOku(alıcıUçNokta, (yuva_ADRES *)&gönderilenAdres, &ADRES_süre) || aygıtBaytSıralıKısaTamsayı(gönderilenAdres.bağlantı_noktası_numarası) != 7777) return 19;
    if (Kapat_Dosya(alıcıUçNokta) || Kapat_Dosya(alıcıUçNokta) != -1 || hata_numarası != 9) return 20;
    // 보내는곳은 열어 둔다: Çıkış_program 시 프로세스별 socket 정리를 검사한다.
    static const char tamamMı[] = "EL0 UDP LOOPBACK PASS (external network unavailable)\n";
    yazma_Dosya_veri(1, tamamMı, sizeof(tamamMı) - 1);
    return 0;
}
