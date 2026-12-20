// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** int 0x80 게이트가 호출한다. 모든 kullanıcı_alanı işaretçi/길이는 erişim_girdi 전에 검사한다. */
public final class sistem_çağrısı {
    static int[] geçiciArabellek = new int[1024];

    static int DİZİ_süre(int ADRES) {
        if (!yürütme_yönetici.klip(ADRES, 4)) return -14;
        int süre_değer = yürütme_yönetici.sayı(ADRES);
        if (süre_değer < 0 || süre_değer > (yürütme_yönetici.kullanıcı_Bitiş - ADRES - 4) / 4) return -14;
        return süre_değer;
    }

    public static int işlem_değer_girdi(int Dizin, int birinciİşlenen, int SANİYE_işlenen, int üçüncüİşlenen, int dördüncüİşlenen, int beşinciİşlenen) {
        if (Dizin == 30) return Dosya_tanımlayıcı_yönetici.açık_Dosya(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 31) return Dosya_tanımlayıcı_yönetici.dosyayıOku(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 32) return Dosya_tanımlayıcı_yönetici.yazma_Dosya(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 33) return Dosya_tanımlayıcı_yönetici.Kapat_Dosya(birinciİşlenen);
        if (Dizin == 34) return Dosya_tanımlayıcı_yönetici.arama_Dosya(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 35) return Dosya_tanımlayıcı_yönetici.kopya_tanımlayıcı(birinciİşlenen, 0, false, 0);
        if (Dizin == 36) return Dosya_tanımlayıcı_yönetici.kopya_tanımlayıcı(birinciİşlenen, SANİYE_işlenen, true, 0);
        if (Dizin == 37) return Dosya_tanımlayıcı_yönetici.dosyaDurumunuOku(birinciİşlenen, SANİYE_işlenen);
        if (Dizin == 38) return Dosya_tanımlayıcı_yönetici.kaldırmak_Dosya_girdi_ad(birinciİşlenen);
        if (Dizin == 39) return Dosya_tanımlayıcı_yönetici.küme_Dosya_süre(birinciİşlenen, SANİYE_işlenen);
        if (Dizin == 40) return Dosya_tanımlayıcı_yönetici.denetim_tanımlayıcı(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 41) return Dosya_tanımlayıcı_yönetici.açmak_uç_nokta(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 42) return Dosya_tanımlayıcı_yönetici.BIND_ADRES(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 43) return Dosya_tanımlayıcı_yönetici.göndermek_veri_birimi_veri(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen, dördüncüİşlenen, beşinciİşlenen);
        if (Dizin == 44) return Dosya_tanımlayıcı_yönetici.almak_veri_birimi_veri(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen, dördüncüİşlenen, beşinciİşlenen);
        if (Dizin == 45) return Dosya_tanımlayıcı_yönetici.soketAdresiniOku(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen);
        if (Dizin == 46) return Dosya_tanımlayıcı_yönetici.küme_almak_ZAMANAŞIMI(birinciİşlenen, SANİYE_işlenen);
        if (Dizin == 47) {
            int tanımlayıcı_değer_a78cee47 = Dosya_tanımlayıcı_yönetici.BUL_tanımlayıcı(birinciİşlenen);
            if (tanımlayıcı_değer_a78cee47 < 0) return -9;
            if (Dosya_tanımlayıcı_yönetici.Tip_değer[tanımlayıcı_değer_a78cee47] != 2) return -22;
            return dosyayıKoru.eşitlemek();
        }
        if (Dizin == 1) {
            int süre_değer = DİZİ_süre(birinciİşlenen);
            if (süre_değer < 0) return süre_değer;
            if (süre_değer > 4096) return -90;
            for (int karakter_değer = 0; karakter_değer < süre_değer; karakter_değer++) SMS_Terminal.Karakterler(yürütme_yönetici.sayı(birinciİşlenen + 4 + karakter_değer * 4) & 65535);
            return süre_değer;
        }
        if (Dizin == 2) return yürütme_yönetici.bağımsız_değişken_BAĞ_DEĞ_SAY;
        if (Dizin == 3) return birinciİşlenen >= 0 && birinciİşlenen < yürütme_yönetici.bağımsız_değişken_BAĞ_DEĞ_SAY ? yürütme_yönetici.bağımsız_değişken_ADRES[birinciİşlenen] : 0;
        if (Dizin == 10) return ağ_Yığın.Aç(birinciİşlenen);
        if (Dizin == 11) {
            int süre_değer = DİZİ_süre(dördüncüİşlenen);
            if (süre_değer < 0) return süre_değer;
            if (beşinciİşlenen < 0 || beşinciİşlenen > süre_değer || beşinciİşlenen > 1024) return -90;
            for (int konum = 0; konum < beşinciİşlenen; konum++) geçiciArabellek[konum] = yürütme_yönetici.sayı(dördüncüİşlenen + 4 + konum * 4) & 255;
            return ağ_Yığın.göndermek(birinciİşlenen, SANİYE_işlenen, üçüncüİşlenen, geçiciArabellek, beşinciİşlenen);
        }
        if (Dizin == 12) {
            int süre_değer = DİZİ_süre(SANİYE_işlenen);
            if (süre_değer < 0) return süre_değer;
            if (üçüncüİşlenen < 0 || üçüncüİşlenen > 2000) return -22;
            int sonuç = ağ_Yığın.almak(birinciİşlenen, geçiciArabellek, süre_değer < 1024 ? süre_değer : 1024, üçüncüİşlenen);
            if (sonuç >= 0) for (int konum = 0; konum < sonuç; konum++) yürütme_yönetici.sayıYaz(SANİYE_işlenen + 4 + konum * 4, geçiciArabellek[konum]);
            return sonuç;
        }
        if (Dizin == 13) return ağ_Yığın.Kapat(birinciİşlenen);
        if (Dizin == 14) return ağ_Yığın.kendiAdresi;
        if (Dizin == 15) return ağ_Yığın.eş_ADRES(birinciİşlenen);
        if (Dizin == 16) return ağ_Yığın.eş_bağlantı_noktası_numarası(birinciİşlenen);
        if (Dizin == 22) {
            if (birinciİşlenen < 0 || birinciİşlenen > 65535) return -22;
            SMS_Terminal.Karakterler(birinciİşlenen); return 1;
        }
        if (Dizin == 20 || Dizin == 21) {
            int ad_boyutlandırmak = DİZİ_süre(birinciİşlenen), veri_boyutlandırmak = DİZİ_süre(SANİYE_işlenen);
            if (ad_boyutlandırmak < 0 || veri_boyutlandırmak < 0) return -14;
            if (ad_boyutlandırmak < 1 || ad_boyutlandırmak > 64) return -22;
            int süre_değer = 0;
            while (süre_değer < ad_boyutlandırmak && yürütme_yönetici.sayı(birinciİşlenen + 4 + süre_değer * 4) != 0) {
                Bellek_dosya_sistemi.İsim[süre_değer] = yürütme_yönetici.sayı(birinciİşlenen + 4 + süre_değer * 4);
                süre_değer++;
            }
            if (!Bellek_dosya_sistemi.çek_ad(Bellek_dosya_sistemi.İsim, süre_değer)) return -22;
            if (Dizin == 20) {
                int dosya = Bellek_dosya_sistemi.BUL_girdi(Bellek_dosya_sistemi.İsim, süre_değer);
                if (dosya < 0) return dosya;
                int Boyut = Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya];
                if (Boyut > veri_boyutlandırmak) return -90;
                int ADRES = cihaz_değer.Dosya_Bellek() + dosya * Bellek_dosya_sistemi.enBüyükBoyut;
                for (int sayı = 0; sayı < Boyut; sayı++) yürütme_yönetici.sayıYaz(SANİYE_işlenen + 4 + sayı * 4, cihaz_değer.belleğiOku(ADRES + sayı));
                return Boyut;
            }
            if (üçüncüİşlenen < 0 || üçüncüİşlenen > veri_boyutlandırmak) return -22;
            if (üçüncüİşlenen > Bellek_dosya_sistemi.enBüyükBoyut) return -90;
            for (int sayı = 0; sayı < üçüncüİşlenen; sayı++) Bellek_dosya_sistemi.Düzenle_değer[sayı] = yürütme_yönetici.sayı(SANİYE_işlenen + 4 + sayı * 4) & 255;
            return Bellek_dosya_sistemi.depo_değer(Bellek_dosya_sistemi.İsim, süre_değer, Bellek_dosya_sistemi.Düzenle_değer, üçüncüİşlenen);
        }
        return -38;
    }
}
