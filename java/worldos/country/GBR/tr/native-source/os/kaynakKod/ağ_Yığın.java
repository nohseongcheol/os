// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** statik_değer IPv4/ARP/UDP. enBüyükDeğer 네 통신접속번호와 접속번호마다 한 데이터그램을 보관한다. */
public final class ağ_Yığın {
    static final int kendiAdresi = 0xc0a80064; /* ip.conf:IP */
    static final int ağ_maskesi = 0xffffff00; /* ip.conf:NETMASK */
    static final int ağ_geçidi_değer = 0xc0a80001; /* ip.conf:GATEWAY */
    static int[] artış_kare = new int[1536], çıktı_kare = new int[1536];
    static int[] portlar = new int[4], GETİRİ_süre = new int[4], GETİRİ_ADRES = new int[4], GETİRİ_bağlantı_noktası_numarası = new int[4];
    static int[] GETİRİ_veri = new int[4096], bulunanAygıt = new int[6];
    static int aranacakAdres = 0, bulunanAdres = 0, tanımlayıcı_değer = 0, atılanlarınSayısı = 0;

    static int bilgi_16(int[] kare_Dizin, int konum) { return (kare_Dizin[konum] << 8) | kare_Dizin[konum + 1]; }
    static int bilgi_32(int[] kare_Dizin, int konum) { return (bilgi_16(kare_Dizin, konum) << 16) | bilgi_16(kare_Dizin, konum + 2); }
    static void onAltıBitYaz(int[] kare_Dizin, int konum, int değer) { kare_Dizin[konum] = (değer >>> 8) & 255; kare_Dizin[konum + 1] = değer & 255; }
    static void otuzİkiBitYaz(int[] kare_Dizin, int konum, int değer) { onAltıBitYaz(kare_Dizin, konum, değer >>> 16); onAltıBitYaz(kare_Dizin, konum + 2, değer); }
    static int SUM_değer(int[] kare_Dizin, int çalıştır, int süre_değer, int değer) {
        for (int Dizin = 0; Dizin < süre_değer; Dizin += 2)
            değer += (kare_Dizin[çalıştır + Dizin] << 8) | (Dizin + 1 < süre_değer ? kare_Dizin[çalıştır + Dizin + 1] : 0);
        while ((değer >>> 16) != 0) değer = (değer & 65535) + (değer >>> 16);
        return değer;
    }
    static int sözdeBaşlıkSağlaması(int çıkışDeğeri, int varışDeğeri, int süre_değer) {
        return (çıkışDeğeri >>> 16) + (çıkışDeğeri & 65535) + (varışDeğeri >>> 16) + (varışDeğeri & 65535) + 17 + süre_değer;
    }

    static void TEMİZ_işlem() {
        for (int Dizin = 0; Dizin < 4; Dizin++) {
            portlar[Dizin] = 0; GETİRİ_süre[Dizin] = -1; GETİRİ_ADRES[Dizin] = 0; GETİRİ_bağlantı_noktası_numarası[Dizin] = 0;
        }
        for (int Dizin = 0; Dizin < 64; Dizin++) if (ağ_sürücü.almak(artış_kare) == 0) break;
    }
    static int Dizin(int sap_değer) { return sap_değer >= 3 && sap_değer < 7 && portlar[sap_değer - 3] != 0 ? sap_değer - 3 : -1; }
    static int Aç(int bağlantı_noktası_numarası) {
        if (ağ_sürücü.girdiÇıktıTabanAdresi == 0) return -19;
        if (bağlantı_noktası_numarası < 0 || bağlantı_noktası_numarası > 65535) return -22;
        if (bağlantı_noktası_numarası != 0) for (int Dizin = 0; Dizin < 4; Dizin++) if (portlar[Dizin] == bağlantı_noktası_numarası) return -98;
        for (int Dizin = 0; Dizin < 4; Dizin++) if (portlar[Dizin] == 0) {
            if (bağlantı_noktası_numarası == 0) {
                bağlantı_noktası_numarası = 49152;
                boolean örtüşürMü = true;
                while (örtüşürMü) {
                    örtüşürMü = false;
                    for (int ön_kamera_değer = 0; ön_kamera_değer < 4; ön_kamera_değer++) if (portlar[ön_kamera_değer] == bağlantı_noktası_numarası) örtüşürMü = true;
                    if (örtüşürMü) bağlantı_noktası_numarası++;
                }
            }
            portlar[Dizin] = bağlantı_noktası_numarası; GETİRİ_süre[Dizin] = -1;
            return Dizin + 3;
        }
        return -24;
    }
    static int Kapat(int sap_değer) {
        int yuva_girdi = Dizin(sap_değer);
        if (yuva_girdi < 0) return -9;
        portlar[yuva_girdi] = 0; GETİRİ_süre[yuva_girdi] = -1;
        return 0;
    }
    static int eş_ADRES(int sap_değer) { int yuva_girdi = Dizin(sap_değer); return yuva_girdi < 0 ? -9 : GETİRİ_ADRES[yuva_girdi]; }
    static int eş_bağlantı_noktası_numarası(int sap_değer) { int yuva_girdi = Dizin(sap_değer); return yuva_girdi < 0 ? -9 : GETİRİ_bağlantı_noktası_numarası[yuva_girdi]; }

    static void dışBaşlık(int Tip_değer, boolean yayın_değer) {
        for (int Dizin = 0; Dizin < 6; Dizin++) {
            çıktı_kare[Dizin] = yayın_değer ? 255 : bulunanAygıt[Dizin];
            çıktı_kare[6 + Dizin] = ağ_sürücü.cihaz_ADRES[Dizin];
        }
        onAltıBitYaz(çıktı_kare, 12, Tip_değer);
    }
    static void istek_ADRES(int hedef_değer) {
        dışBaşlık(0x0806, true);
        onAltıBitYaz(çıktı_kare, 14, 1); onAltıBitYaz(çıktı_kare, 16, 0x0800);
        çıktı_kare[18] = 6; çıktı_kare[19] = 4; onAltıBitYaz(çıktı_kare, 20, 1);
        for (int Dizin = 0; Dizin < 6; Dizin++) {
            çıktı_kare[22 + Dizin] = ağ_sürücü.cihaz_ADRES[Dizin]; çıktı_kare[32 + Dizin] = 0;
        }
        otuzİkiBitYaz(çıktı_kare, 28, kendiAdresi); otuzİkiBitYaz(çıktı_kare, 38, hedef_değer);
        ağ_sürücü.göndermek(çıktı_kare, 42);
    }
    static void işlem_ADRES(int süre_değer) {
        if (süre_değer < 42 || bilgi_16(artış_kare, 14) != 1 || bilgi_16(artış_kare, 16) != 0x0800
            || artış_kare[18] != 6 || artış_kare[19] != 4 || bilgi_32(artış_kare, 38) != kendiAdresi) { atılanlarınSayısı++; return; }
        int Tip_değer = bilgi_16(artış_kare, 20), eş_değer = bilgi_32(artış_kare, 28);
        if (Tip_değer == 2 && eş_değer == aranacakAdres) {
            for (int Dizin = 0; Dizin < 6; Dizin++) {
                if (artış_kare[6 + Dizin] != artış_kare[22 + Dizin] || artış_kare[32 + Dizin] != ağ_sürücü.cihaz_ADRES[Dizin]) return;
            }
            for (int Dizin = 0; Dizin < 6; Dizin++) bulunanAygıt[Dizin] = artış_kare[22 + Dizin];
            bulunanAdres = eş_değer;
        } else if (Tip_değer == 1) {
            dışBaşlık(0x0806, false);
            onAltıBitYaz(çıktı_kare, 14, 1); onAltıBitYaz(çıktı_kare, 16, 0x0800);
            çıktı_kare[18] = 6; çıktı_kare[19] = 4; onAltıBitYaz(çıktı_kare, 20, 2);
            for (int Dizin = 0; Dizin < 6; Dizin++) {
                çıktı_kare[Dizin] = artış_kare[22 + Dizin]; çıktı_kare[32 + Dizin] = artış_kare[22 + Dizin];
                çıktı_kare[22 + Dizin] = ağ_sürücü.cihaz_ADRES[Dizin];
            }
            otuzİkiBitYaz(çıktı_kare, 28, kendiAdresi); otuzİkiBitYaz(çıktı_kare, 38, eş_değer);
            ağ_sürücü.göndermek(çıktı_kare, 42);
        }
    }

    static void işlem_kare(int süre_değer) {
        if (süre_değer < 14 || süre_değer > artış_kare.length) { atılanlarınSayısı++; return; }
        boolean kendineBaşvuru = true, yayın_değer = true;
        for (int Dizin = 0; Dizin < 6; Dizin++) {
            if (artış_kare[Dizin] != ağ_sürücü.cihaz_ADRES[Dizin]) kendineBaşvuru = false;
            if (artış_kare[Dizin] != 255) yayın_değer = false;
        }
        if (!kendineBaşvuru && !yayın_değer) return;
        if (bilgi_16(artış_kare, 12) == 0x0806) { işlem_ADRES(süre_değer); return; }
        if (bilgi_16(artış_kare, 12) != 0x0800) return;
        if (süre_değer < 34 || (artış_kare[14] >>> 4) != 4) { atılanlarınSayısı++; return; }
        int Başlık_süre = (artış_kare[14] & 15) * 4, toplam_süre = bilgi_16(artış_kare, 16);
        if (Başlık_süre < 20 || Başlık_süre > 60 || toplam_süre < Başlık_süre + 8 || toplam_süre > süre_değer - 14
            || (bilgi_16(artış_kare, 20) & 0x3fff) != 0 || artış_kare[23] != 17
            || bilgi_32(artış_kare, 30) != kendiAdresi || SUM_değer(artış_kare, 14, Başlık_süre, 0) != 65535) { atılanlarınSayısı++; return; }
        int çalıştır = 14 + Başlık_süre, veri_süre = bilgi_16(artış_kare, çalıştır + 4);
        if (veri_süre < 8 || veri_süre != toplam_süre - Başlık_süre || veri_süre > 1032) { atılanlarınSayısı++; return; }
        int çıkışDeğeri = bilgi_32(artış_kare, 26);
        if (bilgi_16(artış_kare, çalıştır + 6) != 0 && SUM_değer(artış_kare, çalıştır, veri_süre, sözdeBaşlıkSağlaması(çıkışDeğeri, kendiAdresi, veri_süre)) != 65535) {
            atılanlarınSayısı++; return;
        }
        int hedef_değer = bilgi_16(artış_kare, çalıştır + 2);
        for (int yuva_girdi = 0; yuva_girdi < 4; yuva_girdi++) if (portlar[yuva_girdi] != 0 && portlar[yuva_girdi] == hedef_değer) {
            if (GETİRİ_süre[yuva_girdi] >= 0) { atılanlarınSayısı++; return; }
            GETİRİ_süre[yuva_girdi] = veri_süre - 8; GETİRİ_ADRES[yuva_girdi] = çıkışDeğeri; GETİRİ_bağlantı_noktası_numarası[yuva_girdi] = bilgi_16(artış_kare, çalıştır);
            for (int Dizin = 0; Dizin < veri_süre - 8; Dizin++) GETİRİ_veri[yuva_girdi * 1024 + Dizin] = artış_kare[çalıştır + 8 + Dizin];
            return;
        }
    }

    static void doğrulamak() {
        for (int Dizin = 0; Dizin < 16; Dizin++) {
            int süre_değer = ağ_sürücü.almak(artış_kare);
            if (süre_değer == 0) return;
            işlem_kare(süre_değer);
        }
    }
    static int BUL_ADRES(int ADRES) {
        if (ADRES == 0 || ADRES == -1 || (ADRES >>> 28) >= 14 || (ADRES >>> 24) == 127 || ADRES == kendiAdresi) return -101;
        int Sonraki_öğe = (ADRES & ağ_maskesi) == (kendiAdresi & ağ_maskesi) ? ADRES : ağ_geçidi_değer;
        if (Sonraki_öğe == bulunanAdres) return 0;
        aranacakAdres = Sonraki_öğe;
        int çalıştır = cihaz_değer.milisaniye(), Sonraki_istek = çalıştır;
        while (cihaz_değer.milisaniye() - çalıştır < 1000) {
            if (cihaz_değer.milisaniye() - Sonraki_istek >= 0) { istek_ADRES(Sonraki_öğe); Sonraki_istek += 300; }
            doğrulamak();
            if (bulunanAdres == Sonraki_öğe) return 0;
            cihaz_değer.kısaSüreİşlemciyiBırak();
        }
        return -110;
    }
    static int göndermek(int sap_değer, int ADRES, int bağlantı_noktası_numarası, int[] veri, int süre_değer) {
        int yuva_girdi = Dizin(sap_değer);
        if (yuva_girdi < 0) return -9;
        if (ağ_sürücü.girdiÇıktıTabanAdresi == 0) return -19;
        if (bağlantı_noktası_numarası < 1 || bağlantı_noktası_numarası > 65535 || süre_değer < 0 || süre_değer > 1024) return -22;
        int sonuç = BUL_ADRES(ADRES);
        if (sonuç < 0) return sonuç;
        dışBaşlık(0x0800, false);
        çıktı_kare[14] = 0x45; çıktı_kare[15] = 0; onAltıBitYaz(çıktı_kare, 16, 28 + süre_değer);
        onAltıBitYaz(çıktı_kare, 18, tanımlayıcı_değer++); onAltıBitYaz(çıktı_kare, 20, 0x4000);
        çıktı_kare[22] = 64; çıktı_kare[23] = 17; onAltıBitYaz(çıktı_kare, 24, 0);
        otuzİkiBitYaz(çıktı_kare, 26, kendiAdresi); otuzİkiBitYaz(çıktı_kare, 30, ADRES);
        onAltıBitYaz(çıktı_kare, 24, ~SUM_değer(çıktı_kare, 14, 20, 0));
        onAltıBitYaz(çıktı_kare, 34, portlar[yuva_girdi]); onAltıBitYaz(çıktı_kare, 36, bağlantı_noktası_numarası);
        onAltıBitYaz(çıktı_kare, 38, süre_değer + 8); onAltıBitYaz(çıktı_kare, 40, 0);
        for (int Dizin = 0; Dizin < süre_değer; Dizin++) çıktı_kare[42 + Dizin] = veri[Dizin] & 255;
        int sağlama_toplamı = (~SUM_değer(çıktı_kare, 34, süre_değer + 8, sözdeBaşlıkSağlaması(kendiAdresi, ADRES, süre_değer + 8))) & 65535;
        onAltıBitYaz(çıktı_kare, 40, sağlama_toplamı == 0 ? 65535 : sağlama_toplamı);
        sonuç = ağ_sürücü.göndermek(çıktı_kare, süre_değer + 42);
        return sonuç < 0 ? sonuç : süre_değer;
    }
    static int almak(int sap_değer, int[] veri, int kapasite_değer, int sınırDeğeri) {
        int yuva_girdi = Dizin(sap_değer);
        if (yuva_girdi < 0) return -9;
        int çalıştır = cihaz_değer.milisaniye();
        while (true) {
            doğrulamak();
            int süre_değer = GETİRİ_süre[yuva_girdi];
            if (süre_değer >= 0) {
                GETİRİ_süre[yuva_girdi] = -1;
                if (süre_değer > kapasite_değer) return -90;
                for (int Dizin = 0; Dizin < süre_değer; Dizin++) veri[Dizin] = GETİRİ_veri[yuva_girdi * 1024 + Dizin];
                return süre_değer;
            }
            if (sınırDeğeri == 0) return -11;
            if (cihaz_değer.milisaniye() - çalıştır >= sınırDeğeri) return -110;
            cihaz_değer.kısaSüreİşlemciyiBırak();
        }
    }
    static void Durum_değer() {
        SMS_Terminal.Yazma(ağ_sürücü.girdiÇıktıTabanAdresi == 0 ? "NET unavailable (RTL8139 required)\n" : "NET RTL8139 192.168.0.100/24 gateway 192.168.0.1 UDP\n");
        SMS_Terminal.Yazma("TX: "); SMS_Terminal.sayıYaz(ağ_sürücü.iletimSayısı);
        SMS_Terminal.Yazma(" RX: "); SMS_Terminal.sayıYaz(ağ_sürücü.almak_BAĞ_DEĞ_SAY);
        SMS_Terminal.Yazma(" DROP: "); SMS_Terminal.sayıYaz(atılanlarınSayısı);
        SMS_Terminal.Yazma("\n");
    }
}
