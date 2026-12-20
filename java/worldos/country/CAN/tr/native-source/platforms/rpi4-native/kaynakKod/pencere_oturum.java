// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 네 터미널의 kabuk Durum_değer. dosya 저장소는 공유하고 yol/değişken_değer/LOG_KAYIT/입력은 분리한다. */
public final class pencere_oturum {
    static int[] değeriKoru = new int[4 * 30000], Hazırlan = new int[4];
    static int geçerli_öğe, konum;
    static boolean devamBaytınıOku;
    static void DİZİ_değer(int[] veri, boolean depo_değer) {
        for (int Loop_Dizin = 0; Loop_Dizin < veri.length; Loop_Dizin++) { if (depo_değer) değeriKoru[konum++] = veri[Loop_Dizin]; else veri[Loop_Dizin] = değeriKoru[konum++]; }
    }
    static int değer(int veri_değer, boolean saklandıMı) { if (saklandıMı) { değeriKoru[konum++] = veri_değer; return veri_değer; } return değeriKoru[konum++]; }
    static void arama_konum(int korunanYuva, boolean saklandıMı) {
        konum = korunanYuva * 30000;
        DİZİ_değer(BellekDosyaları.geçerli_öğe, saklandıMı); BellekDosyaları.geçerli_süre_6ac7278b = değer(BellekDosyaları.geçerli_süre_6ac7278b, saklandıMı);
        DİZİ_değer(kabuk_söz_dizimi.değişken_ad, saklandıMı); DİZİ_değer(kabuk_söz_dizimi.değişken_veri, saklandıMı); DİZİ_değer(kabuk_söz_dizimi.adUzunluğu, saklandıMı); DİZİ_değer(kabuk_söz_dizimi.değer_süre, saklandıMı);
        kabuk_söz_dizimi.Durum_değer = değer(kabuk_söz_dizimi.Durum_değer, saklandıMı);
        DİZİ_değer(satır_düzenleyicisi.LOG_KAYIT, saklandıMı); DİZİ_değer(satır_düzenleyicisi.LOG_süre, saklandıMı); DİZİ_değer(satır_düzenleyicisi.depo_değer, saklandıMı); DİZİ_değer(KomutYorumlayıcı.girdi_satırı, saklandıMı);
        satır_düzenleyicisi.LOG_BAĞ_DEĞ_SAY = değer(satır_düzenleyicisi.LOG_BAĞ_DEĞ_SAY, saklandıMı); satır_düzenleyicisi.LOG_KAYIT_Bitiş = değer(satır_düzenleyicisi.LOG_KAYIT_Bitiş, saklandıMı);
        satır_düzenleyicisi.Ara_değer = değer(satır_düzenleyicisi.Ara_değer, saklandıMı); satır_düzenleyicisi.saklananUzunluk = değer(satır_düzenleyicisi.saklananUzunluk, saklandıMı);
        satır_düzenleyicisi.Boyut = değer(satır_düzenleyicisi.Boyut, saklandıMı); satır_düzenleyicisi.imleç_değer = değer(satır_düzenleyicisi.imleç_değer, saklandıMı); satır_düzenleyicisi.Start_pencere = değer(satır_düzenleyicisi.Start_pencere, saklandıMı);
        Hazırlan[korunanYuva] = 1;
    }
    static void işlem_değer_girdi() {
        int olayNumarası = Pano.uçbirim(12); if (olayNumarası == 0) return;
        arama_konum(geçerli_öğe, true);
        for (int Loop_Dizin = 0; Loop_Dizin < 4; Loop_Dizin++) {
            if ((olayNumarası & (1 << (8 + Loop_Dizin))) != 0) { Pano.denetim_kullanıcı_program(32 + Loop_Dizin); Hazırlan[Loop_Dizin] = 0; }
            if ((olayNumarası & (1 << (4 + Loop_Dizin))) != 0 && Loop_Dizin != geçerli_öğe) Hazırlan[Loop_Dizin] = 0;
        }
        int Sonraki_konum = (olayNumarası & 15) - 1; if (Sonraki_konum < 0) Sonraki_konum = 0;
        if (Hazırlan[Sonraki_konum] == 0) for (int Loop_Dizin = 0; Loop_Dizin < 30000; Loop_Dizin++) değeriKoru[Sonraki_konum * 30000 + Loop_Dizin] = 0;
        geçerli_öğe = Sonraki_konum; arama_konum(geçerli_öğe, false); Pano.uçbirim(100 + geçerli_öğe); devamBaytınıOku = true;
        UçbirimGirdiÇıktısı.Yazma("\nTERMINAL FOCUS "); UçbirimGirdiÇıktısı.sayı(geçerli_öğe + 1); UçbirimGirdiÇıktısı.Karakterler(10);
    }
    static boolean özgeçmiş_yürütme() {
        if (Pano.denetim_kullanıcı_program(16 + geçerli_öğe) == 0) return false;
        KabukGirdiÇıktısı.İzin_Ver_devralmak = true; KabukGirdiÇıktısı.çalıştır(false, false); Pano.girdiÇıktıyıDeğiştir(1);
        int işlenenDeğer = Pano.denetim_kullanıcı_program(geçerli_öğe); KabukGirdiÇıktısı.sonlanış();
        if (işlenenDeğer != -1005) { devamBaytınıOku = false; kabuk_söz_dizimi.Durum_değer = işlenenDeğer < 0 ? 126 : işlenenDeğer; UçbirimGirdiÇıktısı.Yazma("exit "); UçbirimGirdiÇıktısı.sayı(işlenenDeğer); UçbirimGirdiÇıktısı.Karakterler(10); Pano.uçbirim(3); }
        return true;
    }
}
