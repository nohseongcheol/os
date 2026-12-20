// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 같은 RAM VFS와 표준 입출력을 쓰는 kabuk 내장 araçlar. */
public final class kabuk_Araçlar {
    static int[] veri = new int[16384];
    static int giriş_dosyası = -1;
    static int açık_Dosya(int bağımsız_değişken_Dizin, int işlem_mod) {
        int işlenenDeğer = KomutYorumlayıcı.yol(bağımsız_değişken_Dizin); return işlenenDeğer < 0 ? işlenenDeğer : BellekDosyaları.Aç(işlem_mod);
    }
    static boolean Hazırlan_artış(int bağımsız_değişken_Dizin) {
        giriş_dosyası = -1;
        if (bağımsız_değişken_Dizin < KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY) {
            giriş_dosyası = açık_Dosya(bağımsız_değişken_Dizin, 0);
            if (giriş_dosyası < 0) { KomutYorumlayıcı.hata(giriş_dosyası); return false; }
        }
        return true;
    }
    static int Okuma() {
        if (giriş_dosyası >= 3) return BellekDosyaları.Okuma(giriş_dosyası);
        while (true) {
            int bayt_veri = Pano.seriOku(); if (bayt_veri == -2 || bayt_veri == 4) return 256;
            if (bayt_veri == 3) { KomutYorumlayıcı.sonuç = 130; return 256; }
            if (bayt_veri >= 0) return bayt_veri; Pano.ÖDEME_CPU();
        }
    }
    static void Kapat() { if (giriş_dosyası >= 3) BellekDosyaları.Kapat(giriş_dosyası); giriş_dosyası = -1; }
    static void Görünüm_değer() {
        int sonKonum = KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY == 1 ? 2 : KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY;
        for (int bağımsız_değişken_Dizin = 1; bağımsız_değişken_Dizin < sonKonum; bağımsız_değişken_Dizin++) {
            if (!Hazırlan_artış(bağımsız_değişken_Dizin)) continue;
            int bayt_veri; while ((bayt_veri = Okuma()) != 256 && bayt_veri >= 0) Pano.seriYaz(bayt_veri);
            if (bayt_veri < 0) KomutYorumlayıcı.hata(bayt_veri); Kapat();
        }
    }
    static void Dosya_iş(String eylemNumarası) {
        if (KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY != 2) { KomutYorumlayıcı.sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: mkdir/rmdir/touch dosya\n"); return; }
        int işlenenDeğer = KomutYorumlayıcı.yol(1);
        if (işlenenDeğer >= 0) {
            if (eylemNumarası.charAt(0) == 'm') işlenenDeğer = BellekDosyaları.açmak_dizin();
            else if (eylemNumarası.charAt(0) == 'r') işlenenDeğer = BellekDosyaları.kaldırmak_dizin();
            else { işlenenDeğer = BellekDosyaları.Aç(65); if (işlenenDeğer >= 3) işlenenDeğer = BellekDosyaları.Kapat(işlenenDeğer); }
        }
        if (işlenenDeğer < 0) KomutYorumlayıcı.hata(işlenenDeğer);
    }
    static void örnek_değer(boolean hareketEttiMi) {
        if (KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY != 3) { KomutYorumlayıcı.sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: cp/mv asıl hedef_uç_nokta (dosya)\n"); return; }
        int işlenenDeğer = KomutYorumlayıcı.yol(1); if (işlenenDeğer >= 0) işlenenDeğer = BellekDosyaları.normalleştirmek_değer();
        if (işlenenDeğer < 0) { KomutYorumlayıcı.hata(işlenenDeğer); return; }
        int özgünNumara = BellekDosyaları.BUL_girdi(); if (özgünNumara < 0) { KomutYorumlayıcı.hata(-2); return; }
        int girdi_BAĞ_DEĞ_SAY = BellekDosyaları.süre_değer[özgünNumara]; for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) veri[Loop_Dizin] = BellekDosyaları.veriyiOku(özgünNumara, Loop_Dizin);
        işlenenDeğer = KomutYorumlayıcı.yol(2); if (işlenenDeğer >= 0) işlenenDeğer = BellekDosyaları.normalleştirmek_değer();
        if (işlenenDeğer < 0) { KomutYorumlayıcı.hata(işlenenDeğer); return; }
        if (BellekDosyaları.BUL_girdi() == özgünNumara) { if (!hareketEttiMi) KomutYorumlayıcı.hata(-22); return; }
        if (hareketEttiMi) { işlenenDeğer = BellekDosyaları.Yeniden_Adlandır_girdi(özgünNumara); if (işlenenDeğer < 0) KomutYorumlayıcı.hata(işlenenDeğer); return; }
        int açılanDosyaNumarası = BellekDosyaları.Aç(577); if (açılanDosyaNumarası < 0) { KomutYorumlayıcı.hata(açılanDosyaNumarası); return; }
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) { işlenenDeğer = BellekDosyaları.Yazma(açılanDosyaNumarası, veri[Loop_Dizin]); if (işlenenDeğer < 0) { KomutYorumlayıcı.hata(işlenenDeğer); break; } }
        BellekDosyaları.Kapat(açılanDosyaNumarası);
    }
    static int rakam_değer(int bağımsız_değişken_Dizin) {
        if (bağımsız_değişken_Dizin >= KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY) return -1;
        int girdi_BAĞ_DEĞ_SAY = 0; for (int Loop_Dizin = 0; Loop_Dizin < KomutYorumlayıcı.süre_değer[bağımsız_değişken_Dizin]; Loop_Dizin++) { int kod_noktası = KomutYorumlayıcı.belirteç_değer[KomutYorumlayıcı.başlangıçNoktası[bağımsız_değişken_Dizin] + Loop_Dizin]; if (kod_noktası < '0' || kod_noktası > '9' || girdi_BAĞ_DEĞ_SAY > 10000) return -1; girdi_BAĞ_DEĞ_SAY = girdi_BAĞ_DEĞ_SAY * 10 + kod_noktası - '0'; } return girdi_BAĞ_DEĞ_SAY;
    }
    static void sayımDeğeri() {
        int bağımsız_değişken_Dizin = 1, seçenek = 0;
        if (KomutYorumlayıcı.eşitMetin(1, "-c") || KomutYorumlayıcı.eşitMetin(1, "-l") || KomutYorumlayıcı.eşitMetin(1, "-w")) { seçenek = KomutYorumlayıcı.eşitMetin(1, "-c") ? 1 : KomutYorumlayıcı.eşitMetin(1, "-l") ? 2 : 3; bağımsız_değişken_Dizin++; }
        if (KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY > bağımsız_değişken_Dizin + 1) { KomutYorumlayıcı.sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: wc [-c|-l|-w] [dosya]\n"); return; }
        if (!Hazırlan_artış(bağımsız_değişken_Dizin)) return;
        int bayt_BAĞ_DEĞ_SAY = 0, satırlar = 0, sözBirimiSayısı = 0, bayt_veri; boolean sözBirimi = false;
        while ((bayt_veri = Okuma()) >= 0 && bayt_veri != 256) { bayt_BAĞ_DEĞ_SAY++; if (bayt_veri == 10) satırlar++; boolean yer = bayt_veri == 32 || bayt_veri >= 9 && bayt_veri <= 13; if (!yer && !sözBirimi) sözBirimiSayısı++; sözBirimi = !yer; }
        Kapat(); if (bayt_veri < 0) { KomutYorumlayıcı.hata(bayt_veri); return; }
        if (seçenek != 0) UçbirimGirdiÇıktısı.sayı(seçenek == 1 ? bayt_BAĞ_DEĞ_SAY : seçenek == 2 ? satırlar : sözBirimiSayısı);
        else { UçbirimGirdiÇıktısı.sayı(satırlar); UçbirimGirdiÇıktısı.Karakterler(' '); UçbirimGirdiÇıktısı.sayı(sözBirimiSayısı); UçbirimGirdiÇıktısı.Karakterler(' '); UçbirimGirdiÇıktısı.sayı(bayt_BAĞ_DEĞ_SAY); } UçbirimGirdiÇıktısı.Karakterler(10);
    }
    static void BUL_girdi() {
        if (KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY < 2 || KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY > 3) { KomutYorumlayıcı.sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: grep 찾을문구 [dosya]\n"); return; }
        if (!Hazırlan_artış(2)) return;
        int girdi_BAĞ_DEĞ_SAY = 0, bayt_veri, eşleşiyorMu = 0;
        while (true) {
            bayt_veri = Okuma();
            if (bayt_veri == 10 || bayt_veri == 256 || bayt_veri < 0) {
                boolean bulunduMu = false;
                for (int Loop_Dizin = 0; Loop_Dizin <= girdi_BAĞ_DEĞ_SAY - KomutYorumlayıcı.süre_değer[1]; Loop_Dizin++) {
                    boolean aynıMı = true; for (int iç_konum = 0; iç_konum < KomutYorumlayıcı.süre_değer[1]; iç_konum++) if (veri[Loop_Dizin + iç_konum] != KomutYorumlayıcı.belirteç_değer[KomutYorumlayıcı.başlangıçNoktası[1] + iç_konum]) aynıMı = false;
                    if (aynıMı) bulunduMu = true;
                }
                if (bulunduMu && (girdi_BAĞ_DEĞ_SAY > 0 || bayt_veri == 10)) { for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) Pano.seriYaz(veri[Loop_Dizin]); UçbirimGirdiÇıktısı.Karakterler(10); eşleşiyorMu++; }
                girdi_BAĞ_DEĞ_SAY = 0; if (bayt_veri != 10) break;
            } else if (girdi_BAĞ_DEĞ_SAY < veri.length) veri[girdi_BAĞ_DEĞ_SAY++] = bayt_veri;
            else { KomutYorumlayıcı.hata(-28); Kapat(); return; }
        }
        Kapat(); if (bayt_veri < 0) KomutYorumlayıcı.hata(bayt_veri); else if (KomutYorumlayıcı.sonuç == 0) KomutYorumlayıcı.sonuç = eşleşiyorMu == 0 ? 1 : 0;
    }
    static void başDeğeri(boolean arkaKonum) {
        int bağımsız_değişken_Dizin = 1, satırlar = 10;
        if (KomutYorumlayıcı.eşitMetin(1, "-n")) { satırlar = rakam_değer(2); bağımsız_değişken_Dizin = 3; }
        if (satırlar < 0 || KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY > bağımsız_değişken_Dizin + 1) { KomutYorumlayıcı.sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: head/tail [-n satırlar] [dosya]\n"); return; }
        if (!Hazırlan_artış(bağımsız_değişken_Dizin)) return;
        int girdi_BAĞ_DEĞ_SAY = 0, bayt_veri;
        while ((bayt_veri = Okuma()) != 256 && bayt_veri >= 0) { if (girdi_BAĞ_DEĞ_SAY == veri.length) { KomutYorumlayıcı.hata(-28); Kapat(); return; } veri[girdi_BAĞ_DEĞ_SAY++] = bayt_veri; }
        Kapat(); if (bayt_veri < 0) { KomutYorumlayıcı.hata(bayt_veri); return; }
        int yerel_Start = 0, Bitiş_konum = girdi_BAĞ_DEĞ_SAY;
        if (satırlar == 0) return;
        if (arkaKonum) { int toplam_BAĞ_DEĞ_SAY = 0; for (int Loop_Dizin = girdi_BAĞ_DEĞ_SAY - 2; Loop_Dizin >= 0; Loop_Dizin--) if (veri[Loop_Dizin] == 10 && ++toplam_BAĞ_DEĞ_SAY == satırlar) { yerel_Start = Loop_Dizin + 1; break; } }
        else { int toplam_BAĞ_DEĞ_SAY = 0; for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) if (veri[Loop_Dizin] == 10 && ++toplam_BAĞ_DEĞ_SAY == satırlar) { Bitiş_konum = Loop_Dizin + 1; break; } }
        for (int Loop_Dizin = yerel_Start; Loop_Dizin < Bitiş_konum; Loop_Dizin++) Pano.seriYaz(veri[Loop_Dizin]);
    }
    static void yazma_Birlikte() {
        boolean Ekleme = KomutYorumlayıcı.eşitMetin(1, "-a"); int bağımsız_değişken_Dizin = Ekleme ? 2 : 1;
        if (KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY != bağımsız_değişken_Dizin + 1) { KomutYorumlayıcı.sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: tee [-a] dosya\n"); return; }
        int açılanDosyaNumarası = açık_Dosya(bağımsız_değişken_Dizin, Ekleme ? 1089 : 577); if (açılanDosyaNumarası < 0) { KomutYorumlayıcı.hata(açılanDosyaNumarası); return; }
        giriş_dosyası = -1; int bayt_veri;
        while ((bayt_veri = Okuma()) != 256 && bayt_veri >= 0) { int işlenenDeğer = BellekDosyaları.Yazma(açılanDosyaNumarası, bayt_veri); if (işlenenDeğer < 0) { KomutYorumlayıcı.hata(işlenenDeğer); break; } Pano.seriYaz(bayt_veri); }
        BellekDosyaları.Kapat(açılanDosyaNumarası);
    }
}
