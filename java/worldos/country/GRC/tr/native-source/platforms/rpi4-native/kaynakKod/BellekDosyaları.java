// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** RAM dosya 64개, 파일당 16384바이트, tanımlayıcı_girdi 16개. 모든 veri/정책은 Java에 있다.
 * çağrıYap 도중 양보하지 않으므로 현재의 단일 코어 협력식 göreviYap 사이에서 원자적이다.
 * 디스크 저장이나 POSIX 전체 구현을 뜻하지 않는다. Negatif_değer 반환은 hata 번호다.
 */
public final class BellekDosyaları {
    static final int Dosya_BAĞ_DEĞ_SAY = 64;
    static int[] İsim = new int[Dosya_BAĞ_DEĞ_SAY * 64];
    static int[] adUzunluğu = new int[Dosya_BAĞ_DEĞ_SAY];
    // Pack four bytes in each Java int, preserving the old content heap budget.
    static int[] içerik_değer = new int[Dosya_BAĞ_DEĞ_SAY * 4096];
    static int[] süre_değer = new int[Dosya_BAĞ_DEĞ_SAY];
    static int[] Başvuru_BAĞ_DEĞ_SAY = new int[Dosya_BAĞ_DEĞ_SAY];
    static int[] kullanmak_değer = new int[16];
    static int[] hedef = new int[16];
    static int[] konum = new int[16];
    static int[] metot_mod = new int[16];
    static int[] yol = new int[64];
    static int yol_süre;

    public static int dosyaSınırı() { return Dosya_BAĞ_DEĞ_SAY; }
    static int veriyiOku(int dosya, int konum_dizini) { return (içerik_değer[dosya * 4096 + konum_dizini / 4] >>> ((konum_dizini & 3) * 8)) & 255; }
    static void yazma_veri(int dosya, int konum_dizini, int değer) {
        int yuva_girdi = dosya * 4096 + konum_dizini / 4, taşımak_değer_83b651b8 = (konum_dizini & 3) * 8;
        içerik_değer[yuva_girdi] = (içerik_değer[yuva_girdi] & ~(255 << taşımak_değer_83b651b8)) | ((değer & 255) << taşımak_değer_83b651b8);
    }

    public static int yol_Start(int Boyut) {
        yol_süre = 0;
        if (Boyut < 1 || Boyut > 63) return -36;
        yol_süre = Boyut;
        for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) yol[Loop_Dizin] = 0;
        return 0;
    }
    public static int yol_bayt(int Dizin, int değer) {
        if (Dizin < 0 || Dizin >= yol_süre || değer < 1 || değer > 255) return -22;
        yol[Dizin] = değer; return 0;
    }
    static int BUL_girdi() {
        for (int Dosya_Dizin = 0; Dosya_Dizin < Dosya_BAĞ_DEĞ_SAY; Dosya_Dizin++) if (adUzunluğu[Dosya_Dizin] > 0 && adUzunluğu[Dosya_Dizin] == Canonical_süre && Önek(İsim, Dosya_Dizin * 64, adUzunluğu[Dosya_Dizin], Canonical_değer, Canonical_süre)) return Dosya_Dizin;
        return -1;
    }
    public static int Aç(int Bayraklar) {
        if (yol_süre == 0 || (Bayraklar & ~0x6c3) != 0 || (Bayraklar & 3) == 3) return -22;
        for (int Loop_Dizin = 0; Loop_Dizin < yol_süre; Loop_Dizin++) if (yol[Loop_Dizin] == 0) return -22;
        if ((Bayraklar & 0x200) != 0 && (Bayraklar & 3) == 0) return -22;
        int sonuç = normalleştirmek_değer(); if (sonuç < 0) return sonuç;
        if (BUL_dizin(Canonical_süre) >= 0) return -21;
        sonuç = çek_ana(); if (sonuç < 0) return sonuç;
        int dosya = BUL_girdi();
        if (dosya >= 0 && (Bayraklar & 0xc0) == 0xc0) return -17;
        if (dosya < 0 && (Bayraklar & 0x40) == 0) return -2;
        int tanımlayıcı_girdi = -1;
        for (int Loop_Dizin = 0; Loop_Dizin < 16; Loop_Dizin++) if (kullanmak_değer[Loop_Dizin] == 0) { tanımlayıcı_girdi = Loop_Dizin; break; }
        if (tanımlayıcı_girdi < 0) return -24;
        if (dosya < 0) {
            for (int Loop_Dizin = 0; Loop_Dizin < Dosya_BAĞ_DEĞ_SAY; Loop_Dizin++) if (adUzunluğu[Loop_Dizin] == 0 && Başvuru_BAĞ_DEĞ_SAY[Loop_Dizin] == 0) { dosya = Loop_Dizin; break; }
            if (dosya < 0) return -28;
            adUzunluğu[dosya] = Canonical_süre;
            for (int Loop_Dizin = 0; Loop_Dizin < Canonical_süre; Loop_Dizin++) İsim[dosya * 64 + Loop_Dizin] = Canonical_değer[Loop_Dizin];
            süre_değer[dosya] = 0;
        }
        if ((Bayraklar & 0x200) != 0) süre_değer[dosya] = 0;
        kullanmak_değer[tanımlayıcı_girdi] = 1; hedef[tanımlayıcı_girdi] = dosya; konum[tanımlayıcı_girdi] = 0; metot_mod[tanımlayıcı_girdi] = Bayraklar;
        Başvuru_BAĞ_DEĞ_SAY[dosya]++;
        return tanımlayıcı_girdi + 3;
    }
    static int doğrulamak(int tanımlayıcı_girdi) {
        return tanımlayıcı_girdi >= 3 && tanımlayıcı_girdi < 19 && kullanmak_değer[tanımlayıcı_girdi - 3] != 0 ? tanımlayıcı_girdi - 3 : -1;
    }
    public static int Okuma(int tanımlayıcı_girdi) {
        int yuva_girdi = doğrulamak(tanımlayıcı_girdi);
        if (yuva_girdi < 0 || (metot_mod[yuva_girdi] & 3) == 1) return -9;
        int dosya = hedef[yuva_girdi];
        if (konum[yuva_girdi] >= süre_değer[dosya]) return 256; // EOF와 fiili_veri 0x00..0xff 구별
        return veriyiOku(dosya, konum[yuva_girdi]++);
    }
    public static int Yazma(int tanımlayıcı_girdi, int değer) {
        int yuva_girdi = doğrulamak(tanımlayıcı_girdi);
        if (yuva_girdi < 0 || (metot_mod[yuva_girdi] & 3) == 0) return -9;
        int dosya = hedef[yuva_girdi];
        if ((metot_mod[yuva_girdi] & 0x400) != 0) konum[yuva_girdi] = süre_değer[dosya];
        if (konum[yuva_girdi] >= 16384) return -28;
        while (süre_değer[dosya] < konum[yuva_girdi]) yazma_veri(dosya, süre_değer[dosya]++, 0);
        yazma_veri(dosya, konum[yuva_girdi]++, değer);
        if (süre_değer[dosya] < konum[yuva_girdi]) süre_değer[dosya] = konum[yuva_girdi];
        return 1;
    }
    public static int arama_konum(int tanımlayıcı_girdi, int ara, int işlem_kök) {
        int yuva_girdi = doğrulamak(tanımlayıcı_girdi);
        if (yuva_girdi < 0) return -9;
        if (işlem_kök < 0 || işlem_kök > 2 || ara < -16384 || ara > 16384) return -22;
        int yeniKonum = ara + (işlem_kök == 0 ? 0 : işlem_kök == 1 ? konum[yuva_girdi] : süre_değer[hedef[yuva_girdi]]);
        if (yeniKonum < 0 || yeniKonum > 16384) return -22;
        konum[yuva_girdi] = yeniKonum; return yeniKonum;
    }
    public static int Kapat(int tanımlayıcı_girdi) {
        int yuva_girdi = doğrulamak(tanımlayıcı_girdi);
        if (yuva_girdi < 0) return -9;
        Başvuru_BAĞ_DEĞ_SAY[hedef[yuva_girdi]]--; kullanmak_değer[yuva_girdi] = 0; return 0;
    }
    public static int Boyut(int tanımlayıcı_girdi) {
        int yuva_girdi = doğrulamak(tanımlayıcı_girdi); return yuva_girdi < 0 ? -9 : süre_değer[hedef[yuva_girdi]];
    }
    public static int küme_süre(int tanımlayıcı_girdi, int Boyut) {
        int yuva_girdi = doğrulamak(tanımlayıcı_girdi);
        if (yuva_girdi < 0 || (metot_mod[yuva_girdi] & 3) == 0) return -9;
        if (Boyut < 0 || Boyut > 16384) return -22;
        int dosya = hedef[yuva_girdi];
        while (süre_değer[dosya] < Boyut) yazma_veri(dosya, süre_değer[dosya]++, 0);
        süre_değer[dosya] = Boyut; return 0;
    }
    public static int silmek_girdi() {
        if (yol_süre == 0) return -22;
        int sonuç = normalleştirmek_değer(); if (sonuç < 0) return sonuç;
        if (BUL_dizin(Canonical_süre) >= 0) return -21;
        sonuç = çek_ana(); if (sonuç < 0) return sonuç;
        int dosya = BUL_girdi();
        if (dosya < 0) return -2;
        adUzunluğu[dosya] = 0; return 0; // 열려 있는 파일은 sonÖge close까지 değeriSakla
    }
    static void girdi_Liste() {
        yol_Start(1); yol_bayt(0, '.'); yolGirdileri();
    }
    public static int dışaAktarılanAdUzunluğu(int Dizin) {
        if (Dizin < 0 || Dizin >= Dosya_BAĞ_DEĞ_SAY || adUzunluğu[Dizin] == 0) return 0;
        for (int Loop_Dizin = 0; Loop_Dizin < adUzunluğu[Dizin]; Loop_Dizin++) if (İsim[Dizin * 64 + Loop_Dizin] == '/') return 0;
        return adUzunluğu[Dizin];
    }
    public static int dışaAktarılanAdBaytı(int Dizin, int konum_dizini) {
        return Dizin >= 0 && Dizin < Dosya_BAĞ_DEĞ_SAY && konum_dizini >= 0 && konum_dizini < adUzunluğu[Dizin] ? İsim[Dizin * 64 + konum_dizini] : -22;
    }
    public static int dışaAktarılanDosyaBoyutu(int Dizin) { return Dizin >= 0 && Dizin < Dosya_BAĞ_DEĞ_SAY ? süre_değer[Dizin] : -22; }
    static int[] Canonical_değer = new int[64], geçerli_öğe = new int[64], dizin_ad = new int[16 * 64], dizin_süre = new int[16];
    static int Canonical_süre, geçerli_süre_6ac7278b;
    static boolean Önek(int[] adListesi, int çalıştır, int yol_değer, int[] ön_kamera_değer, int satır_aralığı_yol) {
        if (yol_değer < satır_aralığı_yol) return false;
        for (int Loop_Dizin = 0; Loop_Dizin < satır_aralığı_yol; Loop_Dizin++) if (adListesi[çalıştır + Loop_Dizin] != ön_kamera_değer[Loop_Dizin]) return false;
        return true;
    }
    static int normalleştirmek_değer() {
        if (yol_süre == 0) return -22;
        Canonical_süre = yol[0] == '/' ? 0 : geçerli_süre_6ac7278b;
        for (int Loop_Dizin = 0; Loop_Dizin < Canonical_süre; Loop_Dizin++) Canonical_değer[Loop_Dizin] = geçerli_öğe[Loop_Dizin];
        int okumaİmleci = 0;
        while (okumaİmleci < yol_süre) {
            while (okumaİmleci < yol_süre && yol[okumaİmleci] == '/') okumaİmleci++;
            int Start_konum = okumaİmleci; while (okumaİmleci < yol_süre && yol[okumaİmleci] != '/') { if (yol[okumaİmleci] == 0) return -22; okumaİmleci++; }
            int girdi_BAĞ_DEĞ_SAY = okumaİmleci - Start_konum; if (girdi_BAĞ_DEĞ_SAY == 0 || girdi_BAĞ_DEĞ_SAY == 1 && yol[Start_konum] == '.') continue;
            if (girdi_BAĞ_DEĞ_SAY == 2 && yol[Start_konum] == '.' && yol[Start_konum + 1] == '.') {
                while (Canonical_süre > 0 && Canonical_değer[Canonical_süre - 1] != '/') Canonical_süre--;
                if (Canonical_süre > 0) Canonical_süre--;
                continue;
            }
            if (Canonical_süre + girdi_BAĞ_DEĞ_SAY + (Canonical_süre == 0 ? 0 : 1) > 63) return -36;
            if (Canonical_süre > 0) Canonical_değer[Canonical_süre++] = '/';
            for (int Loop_Dizin = Start_konum; Loop_Dizin < okumaİmleci; Loop_Dizin++) Canonical_değer[Canonical_süre++] = yol[Loop_Dizin];
        }
        return 0;
    }
    static int BUL_dizin(int girdi_BAĞ_DEĞ_SAY) {
        if (girdi_BAĞ_DEĞ_SAY == 0) return 0;
        for (int Loop_Dizin = 1; Loop_Dizin < 16; Loop_Dizin++) if (dizin_süre[Loop_Dizin] == girdi_BAĞ_DEĞ_SAY && Önek(dizin_ad, Loop_Dizin * 64, girdi_BAĞ_DEĞ_SAY, Canonical_değer, girdi_BAĞ_DEĞ_SAY)) return Loop_Dizin;
        return -1;
    }
    static int çek_ana() {
        int girdi_BAĞ_DEĞ_SAY = Canonical_süre; while (girdi_BAĞ_DEĞ_SAY > 0 && Canonical_değer[girdi_BAĞ_DEĞ_SAY - 1] != '/') girdi_BAĞ_DEĞ_SAY--;
        return BUL_dizin(girdi_BAĞ_DEĞ_SAY == 0 ? 0 : girdi_BAĞ_DEĞ_SAY - 1) < 0 ? -2 : 0;
    }
    public static int açmak_dizin() {
        int işlenenDeğer = normalleştirmek_değer(); if (işlenenDeğer < 0) return işlenenDeğer;
        if (BUL_dizin(Canonical_süre) >= 0 || BUL_girdi() >= 0) return -17;
        işlenenDeğer = çek_ana(); if (işlenenDeğer < 0) return işlenenDeğer;
        for (int Loop_Dizin = 1; Loop_Dizin < 16; Loop_Dizin++) if (dizin_süre[Loop_Dizin] == 0) {
            dizin_süre[Loop_Dizin] = Canonical_süre; for (int iç_konum = 0; iç_konum < Canonical_süre; iç_konum++) dizin_ad[Loop_Dizin * 64 + iç_konum] = Canonical_değer[iç_konum]; return 0;
        }
        return -28;
    }
    public static int girdi_Tip() {
        int işlenenDeğer = normalleştirmek_değer(); if (işlenenDeğer < 0) return işlenenDeğer;
        if (BUL_dizin(Canonical_süre) >= 0) return 2;
        return BUL_girdi() >= 0 ? 1 : 0;
    }
    public static int değiştirmek_dizin() {
        int işlenenDeğer = normalleştirmek_değer(); if (işlenenDeğer < 0) return işlenenDeğer;
        if (BUL_dizin(Canonical_süre) < 0) return -2;
        geçerli_süre_6ac7278b = Canonical_süre; for (int Loop_Dizin = 0; Loop_Dizin < geçerli_süre_6ac7278b; Loop_Dizin++) geçerli_öğe[Loop_Dizin] = Canonical_değer[Loop_Dizin]; return 0;
    }
    public static int kaldırmak_dizin() {
        int işlenenDeğer = normalleştirmek_değer(); if (işlenenDeğer < 0) return işlenenDeğer;
        int dizinNumarası = BUL_dizin(Canonical_süre); if (dizinNumarası < 0) return -2; if (dizinNumarası == 0) return -16;
        if (geçerli_süre_6ac7278b == Canonical_süre && Önek(geçerli_öğe, 0, geçerli_süre_6ac7278b, Canonical_değer, Canonical_süre)) return -16;
        for (int Loop_Dizin = 0; Loop_Dizin < Dosya_BAĞ_DEĞ_SAY; Loop_Dizin++) {
            if (adUzunluğu[Loop_Dizin] > Canonical_süre && Önek(İsim, Loop_Dizin * 64, adUzunluğu[Loop_Dizin], Canonical_değer, Canonical_süre) && İsim[Loop_Dizin * 64 + Canonical_süre] == '/') return -39;
        }
        for (int Loop_Dizin = 0; Loop_Dizin < 16; Loop_Dizin++) {
            if (dizin_süre[Loop_Dizin] > Canonical_süre && Önek(dizin_ad, Loop_Dizin * 64, dizin_süre[Loop_Dizin], Canonical_değer, Canonical_süre) && dizin_ad[Loop_Dizin * 64 + Canonical_süre] == '/') return -39;
        }
        dizin_süre[dizinNumarası] = 0; return 0;
    }
    public static int Yeniden_Adlandır_girdi(int özgünNumara) {
        if (özgünNumara < 0 || özgünNumara >= Dosya_BAĞ_DEĞ_SAY || adUzunluğu[özgünNumara] == 0) return -2;
        int işlenenDeğer = normalleştirmek_değer(); if (işlenenDeğer < 0) return işlenenDeğer;
        if (BUL_dizin(Canonical_süre) >= 0) return -21;
        işlenenDeğer = çek_ana(); if (işlenenDeğer < 0) return işlenenDeğer;
        int Önceki_değer = BUL_girdi(); if (Önceki_değer == özgünNumara) return 0;
        if (Önceki_değer >= 0) adUzunluğu[Önceki_değer] = 0;
        adUzunluğu[özgünNumara] = Canonical_süre; for (int Loop_Dizin = 0; Loop_Dizin < Canonical_süre; Loop_Dizin++) İsim[özgünNumara * 64 + Loop_Dizin] = Canonical_değer[Loop_Dizin]; return 0;
    }
    static int girdi_Start(int[] veri_DİZİ, int başlangıçNoktası, int girdi_BAĞ_DEĞ_SAY) {
        if (!Önek(veri_DİZİ, başlangıçNoktası, girdi_BAĞ_DEĞ_SAY, Canonical_değer, Canonical_süre)) return -1;
        int Start_konum = Canonical_süre;
        if (Start_konum > 0) { if (girdi_BAĞ_DEĞ_SAY <= Start_konum || veri_DİZİ[başlangıçNoktası + Start_konum] != '/') return -1; Start_konum++; }
        if (girdi_BAĞ_DEĞ_SAY <= Start_konum) return -1;
        for (int Loop_Dizin = Start_konum; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) if (veri_DİZİ[başlangıçNoktası + Loop_Dizin] == '/') return -1;
        return Start_konum;
    }
    static void geçerli_yazma() { UçbirimGirdiÇıktısı.Karakterler('/'); for (int Loop_Dizin = 0; Loop_Dizin < geçerli_süre_6ac7278b; Loop_Dizin++) Pano.seriYaz(geçerli_öğe[Loop_Dizin]); }
    static int yolGirdileri() {
        int işlenenDeğer = normalleştirmek_değer(); if (işlenenDeğer < 0) return işlenenDeğer;
        int Dosya_hedef = BUL_girdi();
        if (Dosya_hedef >= 0) { for (int Loop_Dizin = 0; Loop_Dizin < Canonical_süre; Loop_Dizin++) Pano.seriYaz(Canonical_değer[Loop_Dizin]); UçbirimGirdiÇıktısı.Yazma("  "); UçbirimGirdiÇıktısı.sayı(süre_değer[Dosya_hedef]); UçbirimGirdiÇıktısı.Yazma("bayt_değer(주기억 dosya)\n"); return 0; }
        if (BUL_dizin(Canonical_süre) < 0) return -2;
        for (int sondakiDeğer = 1; sondakiDeğer < 16; sondakiDeğer++) if (dizin_süre[sondakiDeğer] > 0) {
            int Start_konum = girdi_Start(dizin_ad, sondakiDeğer * 64, dizin_süre[sondakiDeğer]); if (Start_konum < 0) continue;
            for (int Loop_Dizin = Start_konum; Loop_Dizin < dizin_süre[sondakiDeğer]; Loop_Dizin++) Pano.seriYaz(dizin_ad[sondakiDeğer * 64 + Loop_Dizin]); UçbirimGirdiÇıktısı.Yazma("/\n");
        }
        for (int Dosya_Dizin = 0; Dosya_Dizin < Dosya_BAĞ_DEĞ_SAY; Dosya_Dizin++) if (adUzunluğu[Dosya_Dizin] > 0) {
            int Start_konum = girdi_Start(İsim, Dosya_Dizin * 64, adUzunluğu[Dosya_Dizin]); if (Start_konum < 0) continue;
            for (int Loop_Dizin = Start_konum; Loop_Dizin < adUzunluğu[Dosya_Dizin]; Loop_Dizin++) Pano.seriYaz(İsim[Dosya_Dizin * 64 + Loop_Dizin]);
            UçbirimGirdiÇıktısı.Yazma("  "); UçbirimGirdiÇıktısı.sayı(süre_değer[Dosya_Dizin]); UçbirimGirdiÇıktısı.Yazma("bayt_değer(주기억 dosya)\n");
        }
        return 0;
    }
}
