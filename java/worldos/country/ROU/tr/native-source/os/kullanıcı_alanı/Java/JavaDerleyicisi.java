// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 게스트에서 실행되는 제한형 Java kaynak_ağaç -> 표준 버전 49 class derleyici. */
public final class JavaDerleyicisi {
    static int[] kaynakKod = new int[16384], metinÇıktısı = new int[16384], KOD_değer = new int[4096];
    static int[] belirteç_Tip = new int[2048], belirteç_konum = new int[2048], belirteç_süre = new int[2048];
    static int[] sabit_değer = new int[4096], sabit_Ofset = new int[512];
    static int[] Karakterler = new int[512], dosya_adı_SMS = new int[64];
    static int[] eklenenKod = new int[16];
    static int kaynak_boyutlandırmak, belirteç_BAĞ_DEĞ_SAY, konum, KOD_boyutlandırmak, sabit_boyutlandırmak, sabit_BAĞ_DEĞ_SAY = 1, çıktı_boyutlandırmak, karakter_süre;
    static boolean hata;
    static int Sınıf_belirteç, Sınıf_sabit, ana_sabit, KOD_sabit;
    static int[] metot_girdi_ad = new int[32], metot_İade = new int[32], metot_bağımsız_değişken_BAĞ_DEĞ_SAY = new int[32];
    static int[] metot_bağımsız_değişken_ad = new int[512], metot_bağımsız_değişken_TÜR = new int[512];
    static int[] metot_gövdesi = new int[32], metot_Bitiş = new int[32], metot_KOD = new int[32];
    static int[] metot_süre = new int[32], yöntemYerelDeğişkenleri = new int[32], metot_ad_sabit = new int[32], metot_tanımlayıcı_sabit = new int[32];
    static int[] metot_erişim = new int[32];
    static int metot_BAĞ_DEĞ_SAY, geçerli_metot, yerel_BAĞ_DEĞ_SAY, derinlikDeğeri, ifadeDerinliği;
    static int[] yerel_ad = new int[128], yerel_TÜR = new int[128], yerelDerinlik = new int[128];

    static void hata_değer(String neden) {
        if (!hata) {
            kullanıcı_alanı.Yazma("javac error: "); kullanıcı_alanı.Yazma(neden);
            kullanıcı_alanı.Yazma(" at line ");
            int girdi_satırı = 1, sonlanış = konum < belirteç_BAĞ_DEĞ_SAY ? belirteç_konum[konum] : kaynak_boyutlandırmak;
            for (int sayı = 0; sayı < sonlanış; sayı++) if (kaynakKod[sayı] == 10) girdi_satırı++;
            JavaAraçları.sayıYaz(girdi_satırı); kullanıcı_alanı.yazma_karakter_değer(10);
        }
        hata = true;
    }
    static boolean karakter_değer(int değer) { return TanımlayıcıKuralları.ilkKarakter(değer); }
    static boolean rakam_değer(int değer) { return değer >= '0' && değer <= '9'; }
    static boolean adlarEşitMi(int birinciİşlenen, int SANİYE_işlenen) {
        if (birinciİşlenen < 0 || SANİYE_işlenen < 0 || birinciİşlenen >= belirteç_BAĞ_DEĞ_SAY || SANİYE_işlenen >= belirteç_BAĞ_DEĞ_SAY || belirteç_süre[birinciİşlenen] != belirteç_süre[SANİYE_işlenen]) return false;
        for (int sayı = 0; sayı < belirteç_süre[birinciİşlenen]; sayı++) if (kaynakKod[belirteç_konum[birinciİşlenen] + sayı] != kaynakKod[belirteç_konum[SANİYE_işlenen] + sayı]) return false;
        return true;
    }
    static boolean Word_değer(int belirteç_değer, String Word_SMS) {
        if (belirteç_değer < 0 || belirteç_değer >= belirteç_BAĞ_DEĞ_SAY || belirteç_süre[belirteç_değer] != Word_SMS.length()) return false;
        for (int sayı = 0; sayı < Word_SMS.length(); sayı++) if (kaynakKod[belirteç_konum[belirteç_değer] + sayı] != Word_SMS.charAt(sayı)) return false;
        return true;
    }
    static int Tip_değer() { return konum < belirteç_BAĞ_DEĞ_SAY ? belirteç_Tip[konum] : 0; }
    static boolean almak(int değer) { if (Tip_değer() != değer) return false; konum++; return true; }
    static void gereksinim_değer(int değer) { if (!almak(değer)) hata_değer("unexpected token"); }
    static boolean AL_Word(String Word_SMS) { if (!Word_değer(konum, Word_SMS)) return false; konum++; return true; }
    static void sözcüğüZorunluTut(String Word_SMS) { if (!AL_Word(Word_SMS)) hata_değer(Word_SMS); }
    static int tanımlayıcı_değer() {
        int sonuç = konum;
        if (Tip_değer() != 256) hata_değer("identifier required"); else konum++;
        String ayrılmışSözcükler = "abstract assert boolean break byte case catch char class const continue default do double else enum extends final finally float for goto if implements import instanceof int interface long native new package private protected public return short static strictfp super switch synchronized this throw throws transient try void volatile while true false null";
        int çalıştır = 0;
        for (int sayı = 0; sayı <= ayrılmışSözcükler.length(); sayı++) {
            if (sayı == ayrılmışSözcükler.length() || ayrılmışSözcükler.charAt(sayı) == ' ') {
                boolean eşitMetin = sayı - çalıştır == belirteç_süre[sonuç];
                for (int yuva_girdi = çalıştır; eşitMetin && yuva_girdi < sayı; yuva_girdi++) if (ayrılmışSözcükler.charAt(yuva_girdi) != kaynakKod[belirteç_konum[sonuç] + yuva_girdi - çalıştır]) eşitMetin = false;
                if (eşitMetin) hata_değer("reserved word cannot be an identifier");
                çalıştır = sayı + 1;
            }
        }
        return sonuç;
    }
    static void kesmek_değer() {
        int sayı = 0;
        while (sayı < kaynak_boyutlandırmak && !hata) {
            int değer = kaynakKod[sayı], çalıştır = sayı, Tip_değer = değer;
            if (değer == 32 || değer == 9 || değer == 10 || değer == 13) { sayı++; continue; }
            if (değer == '/' && sayı + 1 < kaynak_boyutlandırmak && kaynakKod[sayı + 1] == '/') {
                while (sayı < kaynak_boyutlandırmak && kaynakKod[sayı] != 10) sayı++;
                continue;
            }
            if (değer == '/' && sayı + 1 < kaynak_boyutlandırmak && kaynakKod[sayı + 1] == '*') {
                sayı += 2;
                while (sayı + 1 < kaynak_boyutlandırmak && !(kaynakKod[sayı] == '*' && kaynakKod[sayı + 1] == '/')) sayı++;
                if (sayı + 1 >= kaynak_boyutlandırmak) { hata_değer("unterminated comment"); break; }
                sayı += 2; continue;
            }
            if (karakter_değer(değer)) { Tip_değer = 256; while (sayı < kaynak_boyutlandırmak && TanımlayıcıKuralları.devamKarakteri(kaynakKod[sayı])) sayı++; }
            else if (rakam_değer(değer)) { Tip_değer = 257; while (sayı < kaynak_boyutlandırmak && rakam_değer(kaynakKod[sayı])) sayı++; }
            else if (değer == '"' || değer == '\'') {
                Tip_değer = değer == '"' ? 258 : 259; sayı++;
                while (sayı < kaynak_boyutlandırmak && kaynakKod[sayı] != değer && kaynakKod[sayı] != 10 && kaynakKod[sayı] != 13) {
                    if (kaynakKod[sayı] == '\\') sayı++;
                    sayı++;
                }
                if (sayı >= kaynak_boyutlandırmak || kaynakKod[sayı] != değer) { hata_değer("unterminated literal"); break; }
                sayı++;
            } else {
                sayı++;
                if (sayı < kaynak_boyutlandırmak) {
                    int Sonraki_öğe = kaynakKod[sayı];
                    if (değer == '=' && Sonraki_öğe == '=') Tip_değer = 300;
                    if (değer == '!' && Sonraki_öğe == '=') Tip_değer = 301;
                    if (değer == '<' && Sonraki_öğe == '=') Tip_değer = 302;
                    if (değer == '>' && Sonraki_öğe == '=') Tip_değer = 303;
                    if (değer == '&' && Sonraki_öğe == '&') Tip_değer = 304;
                    if (değer == '|' && Sonraki_öğe == '|') Tip_değer = 305;
                    if (değer == '+' && Sonraki_öğe == '+') Tip_değer = 306;
                    if (değer == '-' && Sonraki_öğe == '-') Tip_değer = 307;
                    if (değer == '+' && Sonraki_öğe == '=') Tip_değer = 308;
                    if (değer == '-' && Sonraki_öğe == '=') Tip_değer = 309;
                    if (değer == '*' && Sonraki_öğe == '=') Tip_değer = 310;
                    if (değer == '/' && Sonraki_öğe == '=') Tip_değer = 311;
                    if (değer == '%' && Sonraki_öğe == '=') Tip_değer = 312;
                    if (Tip_değer >= 300) sayı++;
                }
            }
            if (belirteç_BAĞ_DEĞ_SAY == belirteç_Tip.length - 1) { hata_değer("too many tokens (2047 maximum)"); break; }
            belirteç_Tip[belirteç_BAĞ_DEĞ_SAY] = Tip_değer; belirteç_konum[belirteç_BAĞ_DEĞ_SAY] = çalıştır; belirteç_süre[belirteç_BAĞ_DEĞ_SAY++] = sayı - çalıştır;
        }
    }
    static void yazma_sabit_bayt(int değer) {
        if (sabit_boyutlandırmak == sabit_değer.length) { hata_değer("constant pool too large"); return; }
        sabit_değer[sabit_boyutlandırmak++] = değer & 255;
    }
    static void kısaTamsayıSabitiYaz(int değer) { yazma_sabit_bayt(değer >> 8); yazma_sabit_bayt(değer); }
    static int yazmaç_sabit(int çalıştır) {
        for (int sayı = 1; sayı < sabit_BAĞ_DEĞ_SAY; sayı++) {
            int ön_kamera_değer = sabit_Ofset[sayı], süre_değer = (sayı + 1 < sabit_BAĞ_DEĞ_SAY ? sabit_Ofset[sayı + 1] : çalıştır) - ön_kamera_değer;
            if (süre_değer != sabit_boyutlandırmak - çalıştır) continue;
            boolean eşitMetin = true;
            for (int yuva_girdi = 0; yuva_girdi < süre_değer; yuva_girdi++) if (sabit_değer[ön_kamera_değer + yuva_girdi] != sabit_değer[çalıştır + yuva_girdi]) eşitMetin = false;
            if (eşitMetin) { sabit_boyutlandırmak = çalıştır; return sayı; }
        }
        if (sabit_BAĞ_DEĞ_SAY == sabit_Ofset.length) { hata_değer("too many constants"); return 0; }
        sabit_Ofset[sabit_BAĞ_DEĞ_SAY] = çalıştır;
        return sabit_BAĞ_DEĞ_SAY++;
    }
    static void Ekleme_SMS(int değer) {
        if (karakter_süre == Karakterler.length) { hata_değer("text too long"); return; }
        Karakterler[karakter_süre++] = değer;
    }
    static void Ekleme_Word(String Word_SMS) { for (int sayı = 0; sayı < Word_SMS.length(); sayı++) Ekleme_SMS(Word_SMS.charAt(sayı)); }
    static int karakter_sabit() {
        int çalıştır = sabit_boyutlandırmak; yazma_sabit_bayt(1); kısaTamsayıSabitiYaz(0);
        for (int sayı = 0; sayı < karakter_süre; sayı++) {
            int değer = Karakterler[sayı];
            if (değer > 0 && değer < 128) yazma_sabit_bayt(değer);
            else if (değer < 2048) { yazma_sabit_bayt(192 | değer >> 6); yazma_sabit_bayt(128 | değer & 63); }
            else { yazma_sabit_bayt(224 | değer >> 12); yazma_sabit_bayt(128 | değer >> 6 & 63); yazma_sabit_bayt(128 | değer & 63); }
        }
        if (hata) return 0;
        int süre_değer = sabit_boyutlandırmak - çalıştır - 3;
        sabit_değer[çalıştır + 1] = süre_değer >> 8; sabit_değer[çalıştır + 2] = süre_değer & 255;
        return yazmaç_sabit(çalıştır);
    }
    static int Word_sabit(String Word_SMS) { karakter_süre = 0; Ekleme_Word(Word_SMS); return karakter_sabit(); }
    static int belirteç_sabit(int belirteç_değer) {
        karakter_süre = 0;
        for (int sayı = 0; sayı < belirteç_süre[belirteç_değer]; sayı++) Ekleme_SMS(kaynakKod[belirteç_konum[belirteç_değer] + sayı]);
        return karakter_sabit();
    }
    static int Başvuru(int Tip_değer, int birinciİşlenen, int SANİYE_işlenen) {
        int çalıştır = sabit_boyutlandırmak; yazma_sabit_bayt(Tip_değer); kısaTamsayıSabitiYaz(birinciİşlenen);
        if (Tip_değer == 9 || Tip_değer == 10 || Tip_değer == 12) kısaTamsayıSabitiYaz(SANİYE_işlenen);
        return yazmaç_sabit(çalıştır);
    }
    static int dış_Başvuru(int Tip_değer, String sahip_değer, String İsim, String açıklamaDeğeri) {
        int sahip_tanımlayıcı = Başvuru(7, Word_sabit(sahip_değer), 0);
        int ad_BAĞ_DEĞ_SAY = Word_sabit(İsim), biçim_BAĞ_DEĞ_SAY = Word_sabit(açıklamaDeğeri);
        return Başvuru(Tip_değer, sahip_tanımlayıcı, Başvuru(12, ad_BAĞ_DEĞ_SAY, biçim_BAĞ_DEĞ_SAY));
    }
    static void değerÜret(int değer) {
        if (KOD_boyutlandırmak == KOD_değer.length) { hata_değer("bytecode too large"); return; }
        KOD_değer[KOD_boyutlandırmak++] = değer & 255;
    }
    static void komut(int değer, int bağımsız_değişkenler) { değerÜret(değer); değerÜret(bağımsız_değişkenler >> 8); değerÜret(bağımsız_değişkenler); }
    static void sayısalSabit(int değer) {
        if (değer >= -1 && değer <= 5) { değerÜret(değer + 3); return; }
        int çalıştır = sabit_boyutlandırmak; yazma_sabit_bayt(3); kısaTamsayıSabitiYaz(değer >>> 16); kısaTamsayıSabitiYaz(değer);
        komut(19, yazmaç_sabit(çalıştır));
    }
    static int dal(int komut) { int sonuç = KOD_boyutlandırmak; komut(komut, 0); return sonuç; }
    static void köprü_değer(int dal, int hedef_nesne) {
        if (hata) return;
        int ara = hedef_nesne - dal;
        if (ara < -32768 || ara > 32767 || dal < 0 || dal + 2 >= KOD_boyutlandırmak) { hata_değer("invalid branch"); return; }
        KOD_değer[dal + 1] = ara >> 8 & 255; KOD_değer[dal + 2] = ara & 255;
    }
    static void Karşılaştırma_değer(int komut) {
        int DOĞRU_değer = dal(komut); değerÜret(3); int sonlanış = dal(167);
        köprü_değer(DOĞRU_değer, KOD_boyutlandırmak); değerÜret(4); köprü_değer(sonlanış, KOD_boyutlandırmak);
    }
    static int biçim_değer() {
        if (AL_Word("void")) return 0;
        if (AL_Word("int")) return 1;
        if (AL_Word("boolean")) return 2;
        if (AL_Word("char")) return 5;
        if (AL_Word("FileInputStream")) return 6;
        if (AL_Word("FileOutputStream")) return 7;
        if (AL_Word("String")) { if (almak('[')) { gereksinim_değer(']'); return 4; } return 3; }
        hata_değer("supported types: int, boolean, String, String[] and void"); return 0;
    }
    static void Ekle_biçim(int TÜR_değer) {
        if (TÜR_değer == 0) Ekleme_SMS('V');
        if (TÜR_değer == 1) Ekleme_SMS('I');
        if (TÜR_değer == 2) Ekleme_SMS('Z');
        if (TÜR_değer == 3) Ekleme_Word("Ljava/lang/String;");
        if (TÜR_değer == 4) Ekleme_Word("[Ljava/lang/String;");
        if (TÜR_değer == 5) Ekleme_SMS('C');
        if (TÜR_değer == 6) Ekleme_Word("Ljava/io/FileInputStream;");
        if (TÜR_değer == 7) Ekleme_Word("Ljava/io/FileOutputStream;");
    }
    // 제한형 컴파일러의 throws bildirim. özel_durum işlem_değer_girdi 본문은 konak javac를 사용한다.
    static void istisnaAdınıOku() {
        boolean KorecePaket = AL_Word("Türkçe");
        if (KorecePaket) { gereksinim_değer('.'); sözcüğüZorunluTut("Öz"); gereksinim_değer('.'); }
        if (!KorecePaket && (AL_Word("Exception") || AL_Word("IOException"))) return;
        if (AL_Word("özel_durum") || AL_Word("yürütme_özel_durum") || AL_Word("G_Ç_özel_durum") || AL_Word("bekle_ZAMANAŞIMI_özel_durum") || AL_Word("ADRES_ARA_özel_durum") || AL_Word("DosyaBulunamadıİstisnası") || AL_Word("iletişim_özel_durum") || AL_Word("geçersiz_bağımsız_değişken_özel_durum") || AL_Word("SayıBiçimiHatası") || AL_Word("Sınırİstisnası") || AL_Word("DiziSınırıİstisnası") || AL_Word("DizgeSınırıİstisnası") || AL_Word("boş_referans_özel_durum") || AL_Word("AritmetikİşlemHatası") || AL_Word("Durum_özel_durum") || AL_Word("TÜR_Yayın_özel_durum") || AL_Word("Negatif_DİZİ_boyutlandırmak_hata") || AL_Word("DİZİ_depo_hata") || AL_Word("yazışma_Durum_özel_durum") || AL_Word("BeklemeKesildiİstisnası")) return;
        hata_değer("unsupported throws type");
    }
    static void bildirimiOku() {
        while (AL_Word("import")) {
            if (Word_değer(konum, "Türkçe")) istisnaAdınıOku();
            else {
                sözcüğüZorunluTut("java"); gereksinim_değer('.'); sözcüğüZorunluTut("io"); gereksinim_değer('.');
                if (!(AL_Word("FileInputStream") || AL_Word("FileOutputStream") || AL_Word("IOException"))) hata_değer("unsupported import");
            }
            gereksinim_değer(';');
        }
        AL_Word("public"); AL_Word("final"); sözcüğüZorunluTut("class"); Sınıf_belirteç = tanımlayıcı_değer();
        Sınıf_sabit = Başvuru(7, belirteç_sabit(Sınıf_belirteç), 0);
        ana_sabit = Başvuru(7, Word_sabit("java/lang/Object"), 0); KOD_sabit = Word_sabit("Code"); gereksinim_değer('{');
        while (!hata && Tip_değer() != '}') {
            if (metot_BAĞ_DEĞ_SAY == 32) { hata_değer("too many methods"); break; }
            int erişim_girdi = AL_Word("public") ? 1 : AL_Word("private") ? 2 : 0; sözcüğüZorunluTut("static");
            int işlev_değer = metot_BAĞ_DEĞ_SAY++;
            metot_erişim[işlev_değer] = erişim_girdi | 8;
            metot_İade[işlev_değer] = biçim_değer(); metot_girdi_ad[işlev_değer] = tanımlayıcı_değer(); gereksinim_değer('(');
            for (int ön_kamera_değer = 0; ön_kamera_değer < işlev_değer; ön_kamera_değer++) if (adlarEşitMi(metot_girdi_ad[ön_kamera_değer], metot_girdi_ad[işlev_değer])) hata_değer("duplicate method (overloading unsupported)");
            while (!hata && Tip_değer() != ')') {
                int sayı = metot_bağımsız_değişken_BAĞ_DEĞ_SAY[işlev_değer];
                if (sayı == 16) { hata_değer("too many parameters"); break; }
                int TÜR_değer = biçim_değer(); if (TÜR_değer == 0) hata_değer("void parameter");
                metot_bağımsız_değişken_TÜR[işlev_değer * 16 + sayı] = TÜR_değer; metot_bağımsız_değişken_ad[işlev_değer * 16 + sayı] = tanımlayıcı_değer();
                metot_bağımsız_değişken_BAĞ_DEĞ_SAY[işlev_değer]++;
                if (!almak(',')) break;
            }
            gereksinim_değer(')');
            if (AL_Word("throws")) {
                do { istisnaAdınıOku(); } while (!hata && almak(','));
            }
            metot_gövdesi[işlev_değer] = konum; gereksinim_değer('{');
            int iç_içe_yerleştirme_değer = 1;
            while (konum < belirteç_BAĞ_DEĞ_SAY && iç_içe_yerleştirme_değer > 0) {
                if (Tip_değer() == '{') iç_içe_yerleştirme_değer++;
                if (Tip_değer() == '}') iç_içe_yerleştirme_değer--;
                konum++;
            }
            if (iç_içe_yerleştirme_değer != 0) hata_değer("unclosed method body");
            metot_Bitiş[işlev_değer] = konum;
            metot_ad_sabit[işlev_değer] = belirteç_sabit(metot_girdi_ad[işlev_değer]);
            karakter_süre = 0; Ekleme_SMS('(');
            for (int sayı = 0; sayı < metot_bağımsız_değişken_BAĞ_DEĞ_SAY[işlev_değer]; sayı++) Ekle_biçim(metot_bağımsız_değişken_TÜR[işlev_değer * 16 + sayı]);
            Ekleme_SMS(')'); Ekle_biçim(metot_İade[işlev_değer]); metot_tanımlayıcı_sabit[işlev_değer] = karakter_sabit();
        }
        gereksinim_değer('}'); if (konum != belirteç_BAĞ_DEĞ_SAY) hata_değer("extra input after class");
    }
    static int BUL_yerel(int İsim) {
        for (int sayı = yerel_BAĞ_DEĞ_SAY - 1; sayı >= 0; sayı--) if (yerelDerinlik[sayı] >= 0 && adlarEşitMi(yerel_ad[sayı], İsim)) return sayı;
        hata_değer("unknown variable"); return 0;
    }
    static int Ekle_yerel(int İsim, int TÜR_değer) {
        for (int sayı = 0; sayı < yerel_BAĞ_DEĞ_SAY; sayı++) if (yerelDerinlik[sayı] >= 0 && adlarEşitMi(yerel_ad[sayı], İsim)) hata_değer("duplicate local variable");
        if (yerel_BAĞ_DEĞ_SAY == 128) { hata_değer("too many locals"); return 0; }
        yerel_ad[yerel_BAĞ_DEĞ_SAY] = İsim; yerel_TÜR[yerel_BAĞ_DEĞ_SAY] = TÜR_değer; yerelDerinlik[yerel_BAĞ_DEĞ_SAY] = derinlikDeğeri;
        return yerel_BAĞ_DEĞ_SAY++;
    }
    static boolean bilgi_TÜR(int TÜR_değer) { return TÜR_değer == 1 || TÜR_değer == 5; }
    static void yereliOku(int sayı) { değerÜret(yerel_TÜR[sayı] <= 2 || yerel_TÜR[sayı] == 5 ? 21 : 25); değerÜret(sayı); }
    static void yazma_yerel(int sayı) { değerÜret(yerel_TÜR[sayı] <= 2 || yerel_TÜR[sayı] == 5 ? 54 : 58); değerÜret(sayı); }
    static void doğrulamak_TÜR(int fiili_veri, int beklenti) { if (fiili_veri != beklenti && !(fiili_veri == 5 && beklenti == 1)) hata_değer("type mismatch"); }
    static void karakterDeğeriniOku(int belirteç_değer) {
        karakter_süre = 0; int çalıştır = belirteç_konum[belirteç_değer] + 1, sonlanış = belirteç_konum[belirteç_değer] + belirteç_süre[belirteç_değer] - 1;
        while (çalıştır < sonlanış && !hata) {
            int değer = kaynakKod[çalıştır++];
            if (değer == '\\') {
                if (çalıştır == sonlanış) { hata_değer("invalid escape"); break; }
                değer = kaynakKod[çalıştır++];
                if (değer == 'n') değer = 10;
                else if (değer == 'r') değer = 13;
                else if (değer == 't') değer = 9;
                else if (değer == 'b') değer = 8;
                else if (değer == 'f') değer = 12;
                else if (değer != '\\' && değer != '"' && değer != '\'') hata_değer("unsupported escape");
            }
            Ekleme_SMS(değer);
        }
    }
    static int ayrıştırmak_bilgi(int belirteç_değer, boolean Negatif_değer) {
        if (belirteç_süre[belirteç_değer] > 1 && kaynakKod[belirteç_konum[belirteç_değer]] == '0') hata_değer("octal literals unsupported");
        int değer = 0;
        for (int sayı = 0; sayı < belirteç_süre[belirteç_değer]; sayı++) {
            int rakam_öğe = kaynakKod[belirteç_konum[belirteç_değer] + sayı] - '0';
            if (değer < -214748364 || değer == -214748364 && rakam_öğe > (Negatif_değer ? 8 : 7)) hata_değer("integer literal out of range");
            değer = değer * 10 - rakam_öğe;
        }
        return Negatif_değer ? değer : -değer;
    }
    static int birincilİfade() {
        if (AL_Word("new")) {
            int TÜR_değer = biçim_değer();
            if (TÜR_değer != 6 && TÜR_değer != 7) { hata_değer("only file streams supported by new in source"); return 0; }
            String sahip_değer = TÜR_değer == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
            komut(187, Başvuru(7, Word_sabit(sahip_değer), 0)); değerÜret(89);
            gereksinim_değer('('); doğrulamak_TÜR(ifade_değer(), 3); boolean sonrakiBaytDeğeri = false;
            if (almak(',')) { if (TÜR_değer != 7) hata_değer("input stream constructor arguments"); doğrulamak_TÜR(ifade_değer(), 2); sonrakiBaytDeğeri = true; }
            gereksinim_değer(')');
            komut(183, dış_Başvuru(10, sahip_değer, "<init>", sonrakiBaytDeğeri ? "(Ljava/lang/String;Z)V" : "(Ljava/lang/String;)V"));
            return TÜR_değer;
        }
        if (almak('(')) { int TÜR_değer = ifade_değer(); gereksinim_değer(')'); return TÜR_değer; }
        if (Tip_değer() == 257) { sayısalSabit(ayrıştırmak_bilgi(konum++, false)); return 1; }
        if (Tip_değer() == 258) { karakterDeğeriniOku(konum++); komut(19, Başvuru(8, karakter_sabit(), 0)); return 3; }
        if (Tip_değer() == 259) { karakterDeğeriniOku(konum++); if (karakter_süre != 1) hata_değer("character literal length"); sayısalSabit(Karakterler[0]); return 5; }
        if (AL_Word("true")) { değerÜret(4); return 2; }
        if (AL_Word("false")) { değerÜret(3); return 2; }
        if (AL_Word("Türkçe")) {
            gereksinim_değer('.'); sözcüğüZorunluTut("Öz"); gereksinim_değer('.');
            String sahip_değer = "", metot_değer = "", açıklamaDeğeri = ""; int birinciİşlenen = 0, SANİYE_işlenen = 0, üçüncüİşlenen = 0, dördüncüİşlenen = 0, beşinciİşlenen = 0, sonuç = 0;
            if (AL_Word("metinÇıktısı")) {
                sahip_değer = "Türkçe/Öz/metinÇıktısı"; gereksinim_değer('.');
                if (AL_Word("yazma_hat")) { metot_değer = "yazma_hat"; açıklamaDeğeri = "(Ljava/lang/String;)V"; birinciİşlenen = 3; }
                else if (AL_Word("Yazma")) { metot_değer = "Yazma"; açıklamaDeğeri = "(Ljava/lang/String;)V"; birinciİşlenen = 3; }
                else if (AL_Word("sayıYaz")) { metot_değer = "sayıYaz"; açıklamaDeğeri = "(I)V"; birinciİşlenen = 1; }
                else hata_değer("unknown Korean output method");
            } else if (AL_Word("Karakterler")) {
                sahip_değer = "Türkçe/Öz/Karakterler"; gereksinim_değer('.'); birinciİşlenen = 3;
                if (AL_Word("süre_değer")) { metot_değer = "süre_değer"; açıklamaDeğeri = "(Ljava/lang/String;)I"; sonuç = 1; }
                else if (AL_Word("kod_öğesi_BAĞ_DEĞ_SAY")) { metot_değer = "kod_öğesi_BAĞ_DEĞ_SAY"; açıklamaDeğeri = "(Ljava/lang/String;)I"; sonuç = 1; }
                else if (AL_Word("ayrıştırmak_bilgi")) { metot_değer = "ayrıştırmak_bilgi"; açıklamaDeğeri = "(Ljava/lang/String;)I"; sonuç = 1; }
                else if (AL_Word("yazma_bilgi_değer")) { metot_değer = "yazma_bilgi_değer"; açıklamaDeğeri = "(I)Ljava/lang/String;"; birinciİşlenen = 1; sonuç = 3; }
                else if (AL_Word("eşitMetin")) { metot_değer = "eşitMetin"; açıklamaDeğeri = "(Ljava/lang/String;Ljava/lang/String;)Z"; SANİYE_işlenen = 3; sonuç = 2; }
                else if (AL_Word("yapıştırmak_SMS")) { metot_değer = "yapıştırmak_SMS"; açıklamaDeğeri = "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"; SANİYE_işlenen = 3; sonuç = 3; }
                else if (AL_Word("kesmek_değer")) { metot_değer = "kesmek_değer"; açıklamaDeğeri = "(Ljava/lang/String;II)Ljava/lang/String;"; SANİYE_işlenen = 1; üçüncüİşlenen = 1; sonuç = 3; }
                else hata_değer("unknown Korean text method");
            } else if (AL_Word("dosya")) {
                sahip_değer = "Türkçe/Öz/dosya"; gereksinim_değer('.'); birinciİşlenen = 3;
                if (AL_Word("Okuma")) { metot_değer = "Okuma"; açıklamaDeğeri = "(Ljava/lang/String;)Ljava/lang/String;"; sonuç = 3; }
                else if (AL_Word("Yazma")) { metot_değer = "Yazma"; açıklamaDeğeri = "(Ljava/lang/String;Ljava/lang/String;)V"; SANİYE_işlenen = 3; }
                else hata_değer("unknown Korean file method");
            } else if (AL_Word("ekran")) {
                sahip_değer = "Türkçe/Öz/ekran"; gereksinim_değer('.');
                if (AL_Word("genişliği")) { metot_değer = "genişliği"; açıklamaDeğeri = "()I"; sonuç = 1; }
                else if (AL_Word("boyu")) { metot_değer = "boyu"; açıklamaDeğeri = "()I"; sonuç = 1; }
                else if (AL_Word("dikdörtgen")) { metot_değer = "dikdörtgen"; açıklamaDeğeri = "(IIIII)V"; birinciİşlenen = 1; SANİYE_işlenen = 1; üçüncüİşlenen = 1; dördüncüİşlenen = 1; beşinciİşlenen = 1; }
                else if (AL_Word("silmek_girdi")) { metot_değer = "silmek_girdi"; açıklamaDeğeri = "(I)V"; birinciİşlenen = 1; }
                else if (AL_Word("beklemeyeGeç")) { metot_değer = "beklemeyeGeç"; açıklamaDeğeri = "()V"; }
                else hata_değer("unknown Korean framebuffer method");
            } else hata_değer("unsupported Korean library class");
            gereksinim_değer('('); if (birinciİşlenen != 0) doğrulamak_TÜR(ifade_değer(), birinciİşlenen);
            if (SANİYE_işlenen != 0) { gereksinim_değer(','); doğrulamak_TÜR(ifade_değer(), SANİYE_işlenen); }
            if (üçüncüİşlenen != 0) { gereksinim_değer(','); doğrulamak_TÜR(ifade_değer(), üçüncüİşlenen); }
            if (dördüncüİşlenen != 0) { gereksinim_değer(','); doğrulamak_TÜR(ifade_değer(), dördüncüİşlenen); }
            if (beşinciİşlenen != 0) { gereksinim_değer(','); doğrulamak_TÜR(ifade_değer(), beşinciİşlenen); }
            gereksinim_değer(')'); komut(184, dış_Başvuru(10, sahip_değer, metot_değer, açıklamaDeğeri)); return sonuç;
        }
        if (AL_Word("Integer")) {
            gereksinim_değer('.'); sözcüğüZorunluTut("parseInt"); gereksinim_değer('('); doğrulamak_TÜR(ifade_değer(), 3); gereksinim_değer(')');
            komut(184, dış_Başvuru(10, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I")); return 1;
        }
        int İsim = tanımlayıcı_değer();
        if (almak('(')) {
            int işlev_değer = -1;
            for (int sayı = 0; sayı < metot_BAĞ_DEĞ_SAY; sayı++) if (adlarEşitMi(İsim, metot_girdi_ad[sayı])) işlev_değer = sayı;
            if (işlev_değer < 0) { hata_değer("unknown static method"); return 0; }
            int sayı = 0;
            while (!hata && Tip_değer() != ')') {
                if (sayı >= metot_bağımsız_değişken_BAĞ_DEĞ_SAY[işlev_değer]) { hata_değer("too many arguments"); break; }
                doğrulamak_TÜR(ifade_değer(), metot_bağımsız_değişken_TÜR[işlev_değer * 16 + sayı++]); if (!almak(',')) break;
            }
            gereksinim_değer(')'); if (sayı != metot_bağımsız_değişken_BAĞ_DEĞ_SAY[işlev_değer]) hata_değer("argument count mismatch");
            komut(184, Başvuru(10, Sınıf_sabit, Başvuru(12, metot_ad_sabit[işlev_değer], metot_tanımlayıcı_sabit[işlev_değer])));
            return metot_İade[işlev_değer];
        }
        int yerel_Scope = BUL_yerel(İsim), TÜR_değer = yerel_TÜR[yerel_Scope]; yereliOku(yerel_Scope);
        while (!hata) {
            if (almak('[')) { doğrulamak_TÜR(TÜR_değer, 4); doğrulamak_TÜR(ifade_değer(), 1); gereksinim_değer(']'); değerÜret(50); TÜR_değer = 3; }
            else if (almak('.')) {
                if (TÜR_değer == 6 || TÜR_değer == 7) {
                    String sahip_değer = TÜR_değer == 6 ? "java/io/FileInputStream" : "java/io/FileOutputStream";
                    if (AL_Word("close")) { gereksinim_değer('('); gereksinim_değer(')'); komut(182, dış_Başvuru(10, sahip_değer, "close", "()V")); TÜR_değer = 0; }
                    else if (TÜR_değer == 6 && AL_Word("read")) { gereksinim_değer('('); gereksinim_değer(')'); komut(182, dış_Başvuru(10, sahip_değer, "read", "()I")); TÜR_değer = 1; }
                    else if (TÜR_değer == 7 && AL_Word("write")) { gereksinim_değer('('); doğrulamak_TÜR(ifade_değer(), 1); gereksinim_değer(')'); komut(182, dış_Başvuru(10, sahip_değer, "write", "(I)V")); TÜR_değer = 0; }
                    else { hata_değer("unsupported file stream method"); }
                    continue;
                }
                sözcüğüZorunluTut("length");
                if (TÜR_değer == 4) { değerÜret(190); TÜR_değer = 1; }
                else { doğrulamak_TÜR(TÜR_değer, 3); gereksinim_değer('('); gereksinim_değer(')'); komut(182, dış_Başvuru(10, "java/lang/String", "length", "()I")); TÜR_değer = 1; }
            } else break;
        }
        return TÜR_değer;
    }
    static int tekliİşlemDeğeri() {
        if (++ifadeDerinliği > 64) { hata_değer("expression nesting too deep"); ifadeDerinliği--; return 0; }
        int TÜR_değer;
        if (almak('!')) { doğrulamak_TÜR(tekliİşlemDeğeri(), 2); Karşılaştırma_değer(153); TÜR_değer = 2; }
        else if (almak('-')) {
            if (Tip_değer() == 257) sayısalSabit(ayrıştırmak_bilgi(konum++, true));
            else { doğrulamak_TÜR(tekliİşlemDeğeri(), 1); değerÜret(116); }
            TÜR_değer = 1;
        } else if (almak('+')) { doğrulamak_TÜR(tekliİşlemDeğeri(), 1); TÜR_değer = 1; }
        else TÜR_değer = birincilİfade();
        ifadeDerinliği--; return TÜR_değer;
    }
    static int çarpmaİfadesi() {
        int TÜR_değer = tekliİşlemDeğeri();
        while (!hata && (Tip_değer() == '*' || Tip_değer() == '/' || Tip_değer() == '%')) {
            int kodlama_değer = Tip_değer(); konum++; doğrulamak_TÜR(TÜR_değer, 1); doğrulamak_TÜR(tekliİşlemDeğeri(), 1);
            değerÜret(kodlama_değer == '*' ? 104 : kodlama_değer == '/' ? 108 : 112); TÜR_değer = 1;
        }
        return TÜR_değer;
    }
    static int toplamaİfadesi() {
        int TÜR_değer = çarpmaİfadesi();
        while (!hata && (Tip_değer() == '+' || Tip_değer() == '-')) {
            int kodlama_değer = Tip_değer(); konum++; int sınır_değer = KOD_boyutlandırmak, BACK_değer_türü = çarpmaİfadesi();
            if (kodlama_değer == '+' && (TÜR_değer == 3 || BACK_değer_türü == 3)) { değerleriBirleştir(sınır_değer, TÜR_değer, BACK_değer_türü); TÜR_değer = 3; }
            else { doğrulamak_TÜR(TÜR_değer, 1); doğrulamak_TÜR(BACK_değer_türü, 1); değerÜret(kodlama_değer == '+' ? 96 : 100); TÜR_değer = 1; }
        }
        return TÜR_değer;
    }
    static int takılı_Başvuru(int TÜR_değer) {
        if (TÜR_değer != 1 && TÜR_değer != 2 && TÜR_değer != 3 && TÜR_değer != 5) hata_değer("unsupported concatenation type");
        return dış_Başvuru(10, "java/lang/StringBuilder", "append", TÜR_değer == 1 ? "(I)Ljava/lang/StringBuilder;"
            : TÜR_değer == 2 ? "(Z)Ljava/lang/StringBuilder;" : TÜR_değer == 5 ? "(C)Ljava/lang/StringBuilder;" : "(Ljava/lang/String;)Ljava/lang/StringBuilder;");
    }
    static void değerleriBirleştir(int sınır_değer, int ön_kamera_değer_türü, int BACK_değer_türü) {
        // 이미 계산한 sol 값을 먼저 append하도록 hak KOD_değer 앞에 oluşturmak 코드를 삽입한다.
        // hak ifade_değer 내부의 eş_değer dal 거리는 전체 구간을 함께 옮기므로 유지된다.
        int sonlanış = KOD_boyutlandırmak;
        komut(187, Başvuru(7, Word_sabit("java/lang/StringBuilder"), 0)); değerÜret(89);
        komut(183, dış_Başvuru(10, "java/lang/StringBuilder", "<init>", "()V")); değerÜret(95); komut(182, takılı_Başvuru(ön_kamera_değer_türü));
        if (hata) return;
        int süre_değer = KOD_boyutlandırmak - sonlanış;
        for (int sayı = 0; sayı < süre_değer; sayı++) eklenenKod[sayı] = KOD_değer[sonlanış + sayı];
        for (int sayı = sonlanış - 1; sayı >= sınır_değer; sayı--) KOD_değer[sayı + süre_değer] = KOD_değer[sayı];
        for (int sayı = 0; sayı < süre_değer; sayı++) KOD_değer[sınır_değer + sayı] = eklenenKod[sayı];
        komut(182, takılı_Başvuru(BACK_değer_türü)); komut(182, dış_Başvuru(10, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;"));
    }
    static int Karşılaştırma_ifade() {
        int TÜR_değer = toplamaİfadesi();
        while (!hata && (Tip_değer() == '<' || Tip_değer() == '>' || Tip_değer() == 302 || Tip_değer() == 303)) {
            int kodlama_değer = Tip_değer(); konum++; doğrulamak_TÜR(TÜR_değer, 1); doğrulamak_TÜR(toplamaİfadesi(), 1);
            Karşılaştırma_değer(kodlama_değer == '<' ? 161 : kodlama_değer == '>' ? 163 : kodlama_değer == 302 ? 164 : 162); TÜR_değer = 2;
        }
        return TÜR_değer;
    }
    static int eşitlikİfadesi() {
        int TÜR_değer = Karşılaştırma_ifade();
        while (!hata && (Tip_değer() == 300 || Tip_değer() == 301)) {
            int kodlama_değer = Tip_değer(); konum++; int BACK_değer_türü = Karşılaştırma_ifade();
            if (TÜR_değer == 0 || BACK_değer_türü == 0) hata_değer("void expression");
            if (!(bilgi_TÜR(TÜR_değer) && bilgi_TÜR(BACK_değer_türü))) doğrulamak_TÜR(BACK_değer_türü, TÜR_değer);
            Karşılaştırma_değer((TÜR_değer <= 2 || TÜR_değer == 5 ? 159 : 165) + (kodlama_değer == 301 ? 1 : 0)); TÜR_değer = 2;
        }
        return TÜR_değer;
    }
    static int VE() {
        int TÜR_değer = eşitlikİfadesi();
        while (!hata && almak(304)) {
            doğrulamak_TÜR(TÜR_değer, 2); int birinciİşlenen = dal(153); doğrulamak_TÜR(eşitlikİfadesi(), 2); int SANİYE_işlenen = dal(153);
            değerÜret(4); int sonlanış = dal(167); köprü_değer(birinciİşlenen, KOD_boyutlandırmak); köprü_değer(SANİYE_işlenen, KOD_boyutlandırmak); değerÜret(3); köprü_değer(sonlanış, KOD_boyutlandırmak); TÜR_değer = 2;
        }
        return TÜR_değer;
    }
    static int ifade_değer() {
        int TÜR_değer = VE();
        while (!hata && almak(305)) {
            doğrulamak_TÜR(TÜR_değer, 2); int birinciİşlenen = dal(154); doğrulamak_TÜR(VE(), 2); int SANİYE_işlenen = dal(154);
            değerÜret(3); int sonlanış = dal(167); köprü_değer(birinciİşlenen, KOD_boyutlandırmak); köprü_değer(SANİYE_işlenen, KOD_boyutlandırmak); değerÜret(4); köprü_değer(sonlanış, KOD_boyutlandırmak); TÜR_değer = 2;
        }
        return TÜR_değer;
    }
    static void ödev_değer(boolean İzin_Ver_bildirim) {
        if (Word_değer(konum, "int") || Word_değer(konum, "boolean") || Word_değer(konum, "String") || Word_değer(konum, "char")
            || Word_değer(konum, "FileInputStream") || Word_değer(konum, "FileOutputStream")) {
            if (!İzin_Ver_bildirim) hata_değer("declaration not allowed here");
            int TÜR_değer = biçim_değer(), İsim = tanımlayıcı_değer(); gereksinim_değer('='); doğrulamak_TÜR(ifade_değer(), TÜR_değer);
            yazma_yerel(Ekle_yerel(İsim, TÜR_değer)); return;
        }
        int İsim = tanımlayıcı_değer(), yerel_Scope = BUL_yerel(İsim);
        if (almak('=')) { doğrulamak_TÜR(ifade_değer(), yerel_TÜR[yerel_Scope]); yazma_yerel(yerel_Scope); }
        else if (Tip_değer() >= 308 && Tip_değer() <= 312) {
            int kodlama_değer = Tip_değer(); konum++; yereliOku(yerel_Scope); int sınır_değer = KOD_boyutlandırmak, BACK_değer_türü = ifade_değer();
            if (kodlama_değer == 308 && yerel_TÜR[yerel_Scope] == 3) değerleriBirleştir(sınır_değer, 3, BACK_değer_türü);
            else {
                doğrulamak_TÜR(yerel_TÜR[yerel_Scope], 1); doğrulamak_TÜR(BACK_değer_türü, 1);
                değerÜret(kodlama_değer == 308 ? 96 : kodlama_değer == 309 ? 100 : kodlama_değer == 310 ? 104 : kodlama_değer == 311 ? 108 : 112);
                if (yerel_TÜR[yerel_Scope] == 5) değerÜret(146);
            }
            yazma_yerel(yerel_Scope);
        }
        else if (Tip_değer() == 306 || Tip_değer() == 307) {
            doğrulamak_TÜR(yerel_TÜR[yerel_Scope], 1); değerÜret(132); değerÜret(yerel_Scope); değerÜret(Tip_değer() == 306 ? 1 : 255); konum++;
            if (yerel_TÜR[yerel_Scope] == 5) { yereliOku(yerel_Scope); değerÜret(146); yazma_yerel(yerel_Scope); }
        } else hata_değer("assignment or postfix increment required");
    }
    static void ekranÇıktısı() {
        sözcüğüZorunluTut("System"); gereksinim_değer('.'); sözcüğüZorunluTut("out"); gereksinim_değer('.');
        boolean satırSonu = AL_Word("println"); if (!satırSonu) sözcüğüZorunluTut("print"); gereksinim_değer('(');
        komut(178, dış_Başvuru(9, "java/lang/System", "out", "Ljava/io/PrintStream;"));
        boolean boş_bağımsız_değişken = Tip_değer() == ')';
        int TÜR_değer = boş_bağımsız_değişken ? 0 : ifade_değer(); gereksinim_değer(')'); gereksinim_değer(';');
        String açıklamaDeğeri = TÜR_değer == 0 ? "()V" : TÜR_değer == 1 ? "(I)V" : TÜR_değer == 2 ? "(Z)V" : TÜR_değer == 5 ? "(C)V" : "(Ljava/lang/String;)V";
        if (TÜR_değer == 4 || TÜR_değer >= 6 || TÜR_değer == 0 && (!satırSonu || !boş_bağımsız_değişken)) hata_değer("unsupported print argument");
        komut(182, dış_Başvuru(10, "java/io/PrintStream", satırSonu ? "println" : "print", açıklamaDeğeri));
    }
    static boolean deyim_değer() {
        if (hata) return false;
        if (derinlikDeğeri > 32) { hata_değer("statement nesting too deep"); return false; }
        if (almak('{')) {
            derinlikDeğeri++; boolean İade_KR = false;
            while (!hata && Tip_değer() != '}') { if (İade_KR) hata_değer("unreachable statement"); İade_KR = deyim_değer(); }
            gereksinim_değer('}'); for (int sayı = 0; sayı < yerel_BAĞ_DEĞ_SAY; sayı++) if (yerelDerinlik[sayı] == derinlikDeğeri) yerelDerinlik[sayı] = -1;
            derinlikDeğeri--; return İade_KR;
        }
        if (almak(';')) return false;
        if (AL_Word("return")) {
            int TÜR_değer = Tip_değer() == ';' ? 0 : ifade_değer(); doğrulamak_TÜR(TÜR_değer, metot_İade[geçerli_metot]); gereksinim_değer(';');
            değerÜret(TÜR_değer == 0 ? 177 : TÜR_değer <= 2 || TÜR_değer == 5 ? 172 : 176); return true;
        }
        if (AL_Word("if")) {
            gereksinim_değer('('); doğrulamak_TÜR(ifade_değer(), 2); gereksinim_değer(')'); int YANLIŞ_değer = dal(153);
            derinlikDeğeri++; boolean birinciİşlenen = denetim_deyim(); derinlikDeğeri--;
            if (AL_Word("else")) { int sonlanış = dal(167); köprü_değer(YANLIŞ_değer, KOD_boyutlandırmak); derinlikDeğeri++; boolean SANİYE_işlenen = denetim_deyim(); derinlikDeğeri--; köprü_değer(sonlanış, KOD_boyutlandırmak); return birinciİşlenen && SANİYE_işlenen; }
            köprü_değer(YANLIŞ_değer, KOD_boyutlandırmak); return false;
        }
        if (AL_Word("while")) {
            int çalıştır = KOD_boyutlandırmak; gereksinim_değer('('); doğrulamak_TÜR(ifade_değer(), 2); gereksinim_değer(')'); int sonlanış = dal(153);
            derinlikDeğeri++; denetim_deyim(); derinlikDeğeri--; köprü_değer(dal(167), çalıştır); köprü_değer(sonlanış, KOD_boyutlandırmak); return false;
        }
        if (AL_Word("for")) {
            derinlikDeğeri++; gereksinim_değer('('); if (Tip_değer() != ';') ödev_değer(true); gereksinim_değer(';');
            int koşul = KOD_boyutlandırmak; if (Tip_değer() == ';') değerÜret(4); else doğrulamak_TÜR(ifade_değer(), 2); gereksinim_değer(';');
            int sonlanış = dal(153), gövde_metni = dal(167), yenilemek = KOD_boyutlandırmak;
            if (Tip_değer() != ')') ödev_değer(false); gereksinim_değer(')'); köprü_değer(dal(167), koşul); köprü_değer(gövde_metni, KOD_boyutlandırmak);
            denetim_deyim(); köprü_değer(dal(167), yenilemek); köprü_değer(sonlanış, KOD_boyutlandırmak);
            for (int sayı = 0; sayı < yerel_BAĞ_DEĞ_SAY; sayı++) if (yerelDerinlik[sayı] == derinlikDeğeri) yerelDerinlik[sayı] = -1;
            derinlikDeğeri--; return false;
        }
        if (Word_değer(konum, "System")) { ekranÇıktısı(); return false; }
        if (Tip_değer() == 256 && konum + 1 < belirteç_BAĞ_DEĞ_SAY && (belirteç_Tip[konum + 1] == '(' || belirteç_Tip[konum + 1] == '.')) {
            int TÜR_değer = ifade_değer(); if (TÜR_değer != 0) değerÜret(87); gereksinim_değer(';'); return false;
        }
        ödev_değer(true); gereksinim_değer(';'); return false;
    }
    static boolean denetim_deyim() {
        if (Word_değer(konum, "int") || Word_değer(konum, "boolean") || Word_değer(konum, "char") || Word_değer(konum, "String")
            || Word_değer(konum, "FileInputStream") || Word_değer(konum, "FileOutputStream")) hata_değer("local declaration requires braces");
        return deyim_değer();
    }
    static void sınıfBaytıÜret(int değer) { if (çıktı_boyutlandırmak == metinÇıktısı.length) hata_değer("class file too large"); else metinÇıktısı[çıktı_boyutlandırmak++] = değer & 255; }
    static void sınıfKısaTamsayısıÜret(int değer) { sınıfBaytıÜret(değer >> 8); sınıfBaytıÜret(değer); }
    static void sınıfTamsayısıÜret(int değer) { sınıfKısaTamsayısıÜret(değer >>> 16); sınıfKısaTamsayısıÜret(değer); }
    static void yazma_Sınıf() {
        sınıfTamsayısıÜret(0xcafebabe); sınıfKısaTamsayısıÜret(0); sınıfKısaTamsayısıÜret(49); sınıfKısaTamsayısıÜret(sabit_BAĞ_DEĞ_SAY);
        for (int sayı = 0; sayı < sabit_boyutlandırmak; sayı++) sınıfBaytıÜret(sabit_değer[sayı]);
        sınıfKısaTamsayısıÜret(0x21); sınıfKısaTamsayısıÜret(Sınıf_sabit); sınıfKısaTamsayısıÜret(ana_sabit); sınıfKısaTamsayısıÜret(0); sınıfKısaTamsayısıÜret(0); sınıfKısaTamsayısıÜret(metot_BAĞ_DEĞ_SAY);
        for (int sayı = 0; sayı < metot_BAĞ_DEĞ_SAY; sayı++) {
            sınıfKısaTamsayısıÜret(metot_erişim[sayı]); sınıfKısaTamsayısıÜret(metot_ad_sabit[sayı]); sınıfKısaTamsayısıÜret(metot_tanımlayıcı_sabit[sayı]); sınıfKısaTamsayısıÜret(1); sınıfKısaTamsayısıÜret(KOD_sabit);
            sınıfTamsayısıÜret(12 + metot_süre[sayı]); sınıfKısaTamsayısıÜret(128); sınıfKısaTamsayısıÜret(yöntemYerelDeğişkenleri[sayı]); sınıfTamsayısıÜret(metot_süre[sayı]);
            for (int yuva_girdi = 0; yuva_girdi < metot_süre[sayı]; yuva_girdi++) sınıfBaytıÜret(KOD_değer[metot_KOD[sayı] + yuva_girdi]);
            sınıfKısaTamsayısıÜret(0); sınıfKısaTamsayısıÜret(0);
        }
        sınıfKısaTamsayısıÜret(0);
    }
    public static int çalıştır() {
        if (kullanıcı_alanı.argümanAdedi() == 1 && JavaAraçları.eşitMetin(kullanıcı_alanı.bağımsız_değişkenler(0), "-version")) {
            kullanıcı_alanı.Yazma("jkoros javac 0.1 (subset compiler; not OpenJDK)\n"); return 0;
        }
        if (kullanıcı_alanı.argümanAdedi() != 1) { kullanıcı_alanı.Yazma("Usage: javac FILE.java\n"); return 2; }
        int ad_boyutlandırmak = JavaAraçları.İsim(dosya_adı_SMS, kullanıcı_alanı.bağımsız_değişkenler(0));
        if (ad_boyutlandırmak < 6 || ad_boyutlandırmak > 62 || dosya_adı_SMS[ad_boyutlandırmak - 5] != '.' || dosya_adı_SMS[ad_boyutlandırmak - 4] != 'j'
            || dosya_adı_SMS[ad_boyutlandırmak - 3] != 'a' || dosya_adı_SMS[ad_boyutlandırmak - 2] != 'v' || dosya_adı_SMS[ad_boyutlandırmak - 1] != 'a') {
            kullanıcı_alanı.Yazma("javac error: expected FILE.java (name up to 62 characters)\n"); return 2;
        }
        kaynak_boyutlandırmak = kullanıcı_alanı.dosyayıOku(dosya_adı_SMS, kaynakKod);
        if (kaynak_boyutlandırmak < 0) { kullanıcı_alanı.Yazma("javac: cannot read source: "); JavaAraçları.sayıYaz(kaynak_boyutlandırmak); kullanıcı_alanı.yazma_karakter_değer(10); return 1; }
        kaynak_boyutlandırmak = JavaAraçları.kaynağıÇöz(kaynakKod, kaynak_boyutlandırmak);
        if (kaynak_boyutlandırmak < 0) { kullanıcı_alanı.Yazma("javac error: invalid UTF-8 source\n"); return 1; }
        kesmek_değer(); if (!hata) bildirimiOku();
        if (!hata) {
            if (belirteç_süre[Sınıf_belirteç] != ad_boyutlandırmak - 5) hata_değer("class name must match file name");
            for (int sayı = 0; sayı < ad_boyutlandırmak - 5; sayı++) if (kaynakKod[belirteç_konum[Sınıf_belirteç] + sayı] != dosya_adı_SMS[sayı]) hata_değer("class name must match file name");
        }
        for (geçerli_metot = 0; geçerli_metot < metot_BAĞ_DEĞ_SAY && !hata; geçerli_metot++) {
            konum = metot_gövdesi[geçerli_metot]; metot_KOD[geçerli_metot] = KOD_boyutlandırmak; yerel_BAĞ_DEĞ_SAY = 0; derinlikDeğeri = 0;
            for (int sayı = 0; sayı < metot_bağımsız_değişken_BAĞ_DEĞ_SAY[geçerli_metot]; sayı++) Ekle_yerel(metot_bağımsız_değişken_ad[geçerli_metot * 16 + sayı], metot_bağımsız_değişken_TÜR[geçerli_metot * 16 + sayı]);
            boolean İade_KR = deyim_değer();
            if (!İade_KR && metot_İade[geçerli_metot] != 0) hata_değer("missing return");
            // dal 뒤의 합류 지점은 반드시 fiili_veri 명령이어야 한다 (버전 49 검증기).
            if (metot_İade[geçerli_metot] == 0) değerÜret(177);
            else { boolean bilgi = metot_İade[geçerli_metot] <= 2 || metot_İade[geçerli_metot] == 5; değerÜret(bilgi ? 3 : 1); değerÜret(bilgi ? 172 : 176); }
            if (konum != metot_Bitiş[geçerli_metot]) hata_değer("invalid method body");
            yöntemYerelDeğişkenleri[geçerli_metot] = yerel_BAĞ_DEĞ_SAY; metot_süre[geçerli_metot] = KOD_boyutlandırmak - metot_KOD[geçerli_metot];
        }
        if (hata) return 1;
        yazma_Sınıf(); if (hata) return 1;
        dosya_adı_SMS[ad_boyutlandırmak - 4] = 'c'; dosya_adı_SMS[ad_boyutlandırmak - 3] = 'l'; dosya_adı_SMS[ad_boyutlandırmak - 2] = 'a';
        dosya_adı_SMS[ad_boyutlandırmak - 1] = 's'; dosya_adı_SMS[ad_boyutlandırmak] = 's'; dosya_adı_SMS[ad_boyutlandırmak + 1] = 0;
        int sonuç = kullanıcı_alanı.yazma_Dosya(dosya_adı_SMS, metinÇıktısı, çıktı_boyutlandırmak);
        if (sonuç < 0) { kullanıcı_alanı.Yazma("javac: cannot save class: "); JavaAraçları.sayıYaz(sonuç); kullanıcı_alanı.yazma_karakter_değer(10); return 1; }
        kullanıcı_alanı.Yazma("Compiled: "); for (int sayı = 0; dosya_adı_SMS[sayı] != 0; sayı++) kullanıcı_alanı.yazma_karakter_değer(dosya_adı_SMS[sayı]);
        kullanıcı_alanı.Yazma(" (JVM class version 49)\n"); return 0;
    }
}
