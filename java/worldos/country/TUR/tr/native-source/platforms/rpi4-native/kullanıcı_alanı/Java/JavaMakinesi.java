// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 EL0에서 동작하는 제한형 JVM. dosya/işlenen_Yığın/Başvuru/dal 경계를 yürütmek_komut 중 검사한다. */
public final class JavaMakinesi {
    static int[] dosya = new int[16 * 16384], geçici_dosya = new int[16384], dosya_adı_SMS = new int[512];
    static int[] sabit_etiket = new int[8192], sabitinİlkDeğeri = new int[8192], sabit_SANİYE_değer = new int[8192], dize_Başvuru = new int[8192];
    static int[] metot_ad_SMS = new int[512], metot_TÜR = new int[512], metot_erişim = new int[512], metot_sahip = new int[512];
    static int[] metot_Start = new int[512], metot_Bitiş = new int[512], yöntemBaşınaEnBüyükYığınDerinliği = new int[512], yöntemYerelDeğişkenleri = new int[512];
    static int[] metot_bağımsız_değişken_BAĞ_DEĞ_SAY = new int[512], metot_bağımsız_değişken_TÜR = new int[8192], metot_İade = new int[512];
    static int[] sınır_değer = new int[16 * 16384];
    static int[] yerel_değer = new int[16384], yerel_TÜR = new int[16384], işlenenYığınındakiDeğerler = new int[16384], işlenenYığınındakiTürler = new int[16384];
    static int[] kare_metot = new int[128], kare_konum = new int[128], kare_Yığın = new int[128], çerçeveKomutu = new int[128], çerçeveyiBaşlat = new int[128];
    static int[] Sınıf_Tanım_ad = new int[16], Sınıf_Tanım_boyutlandırmak = new int[16], Sınıf_Tanım_ana = new int[16], Sınıf_Tanım_Durum = new int[16], Sınıf_yuva_BAĞ_DEĞ_SAY = new int[16], sınıfTanımınıBaşlat = new int[16];
    static int[] Sınıf_arabirim = new int[16 * 16], Sınıf_arabirim_BAĞ_DEĞ_SAY = new int[16];
    static int[] yuva_ad = new int[512], yuva_TÜR = new int[512], yuva_sahip = new int[512], yuva_izinler = new int[512], yuva_konum = new int[512], yuva_veri = new int[512];
    static int[] yakalamaBaşlangıcı = new int[1024], yakalamaSonu = new int[1024], yakalamaKonumu = new int[1024], yakalamaSınıfı = new int[1024], yakalamaYöntemi = new int[1024];
    static int[] yığın_değer = new int[32768], öbekGenişliği = new int[32768], öbekİşareti = new int[32768], yığın_Başvuru = new int[32768], ekranınGösterilmesiniBekle = new int[32768];
    static int[] geçiciBaşvuru = new int[256], dizi_öğesi = new int[32768], depo_bilgi = new int[256];
    static int Boyut, okumaKonumu, metot_BAĞ_DEĞ_SAY, sınıf_adı, kare_Dizin = -1, yığın_Bitiş_konum = 1, dönüş_türü;
    static int Sınıf_Tanım_BAĞ_DEĞ_SAY, yuva_BAĞ_DEĞ_SAY, yakalamaSayısı, ayrıştırılanGüncelSınıf, fırlatılanNesne, geçiciSayı, monitör_BAĞ_DEĞ_SAY, tahsilat_BAĞ_DEĞ_SAY;
    static int geçerli_yazışma, yazışma_BAĞ_DEĞ_SAY = 1, girdi_Sınıf_Tanım;
    static int[] yazışma_kare = new int[4], yazışma_Durum = new int[4], yazışma_nesne = new int[4], yazışma_hedef = new int[4], işParçacığınıBekle = new int[4];
    static boolean hata, değişiklik_isteği;
    static int[] kilit_sahip = new int[32768], kilitDerinliği = new int[32768], kare_kilit = new int[128], Sınıf_kilit = new int[16], Sınıf_yazışma = new int[16];

    static void hata_değer(String Word_SMS) {
        if (hata) return;
        int alan_KOD = 0;
        if (JavaAraçları.eşitMetin(Word_SMS, "ArithmeticException: / by zero")) alan_KOD = 4;
        if (JavaAraçları.eşitMetin(Word_SMS, "NullPointerException") || JavaAraçları.eşitMetin(Word_SMS, "null or invalid array")) alan_KOD = 5;
        if (JavaAraçları.eşitMetin(Word_SMS, "ArrayIndexOutOfBoundsException")) alan_KOD = 7;
        if (JavaAraçları.eşitMetin(Word_SMS, "StringIndexOutOfBoundsException")) alan_KOD = 8;
        if (JavaAraçları.eşitMetin(Word_SMS, "NumberFormatException")) alan_KOD = 10;
        if (JavaAraçları.eşitMetin(Word_SMS, "FileNotFoundException: file open failed")) alan_KOD = 12;
        if (JavaAraçları.eşitMetin(Word_SMS, "IOException: stream closed") || JavaAraçları.eşitMetin(Word_SMS, "IOException: read failed") || JavaAraçları.eşitMetin(Word_SMS, "IOException: write failed")) alan_KOD = 11;
        if (JavaAraçları.eşitMetin(Word_SMS, "ClassCastException")) alan_KOD = 14;
        if (JavaAraçları.eşitMetin(Word_SMS, "NegativeArraySizeException")) alan_KOD = 15;
        if (alan_KOD != 0 && kare_Dizin >= 0) { istisnaFırlat(alan_KOD, Word_SMS); return; }
        kullanıcı_alanı.Yazma("JVM error: "); kullanıcı_alanı.Yazma(Word_SMS); kullanıcı_alanı.yazma_karakter_değer(10); hata = true;
    }
    static boolean klip(int çalıştır, int süre_değer) {
        if (çalıştır < 0 || çalıştır >= dosya.length || süre_değer < 0) return false;
        int Sınıf_Tanım = çalıştır / 16384;
        return çalıştır % 16384 <= Sınıf_Tanım_boyutlandırmak[Sınıf_Tanım] && süre_değer <= Sınıf_Tanım_boyutlandırmak[Sınıf_Tanım] - çalıştır % 16384;
    }
    static int bayt_değer() {
        if (!klip(okumaKonumu, 1)) { hata_değer("truncated class file"); return 0; }
        return dosya[okumaKonumu++];
    }
    static int kısaTamsayıDeğeri() { return bayt_değer() << 8 | bayt_değer(); }
    static int bilgi() { return kısaTamsayıDeğeri() << 16 | kısaTamsayıDeğeri(); }
    static void baytlarıAtla(int süre_değer) { if (!klip(okumaKonumu, süre_değer)) hata_değer("invalid attribute size"); else okumaKonumu += süre_değer; }
    static boolean çek_sabit(int sayı, int Tip_değer) {
        if (sayı <= 0 || sayı >= sabit_etiket.length || sabit_etiket[sayı] != Tip_değer) { hata_değer("invalid constant pool reference"); return false; }
        return true;
    }
    static boolean SMS_aralık(int çalıştır, int süre_değer, String Word_SMS) {
        if (!klip(çalıştır, süre_değer)) return false;
        int okumaİmleci = çalıştır, sonlanış = çalıştır + süre_değer;
        for (int Loop_Dizin = 0; Loop_Dizin < Word_SMS.length(); Loop_Dizin++) {
            int kod_noktası = Word_SMS.charAt(Loop_Dizin);
            if (kod_noktası > 0 && kod_noktası < 128) { if (okumaİmleci >= sonlanış || dosya[okumaİmleci++] != kod_noktası) return false; }
            else if (kod_noktası < 2048) {
                if (okumaİmleci + 2 > sonlanış || dosya[okumaİmleci++] != (192 | (kod_noktası >> 6)) || dosya[okumaİmleci++] != (128 | (kod_noktası & 63))) return false;
            } else if (okumaİmleci + 3 > sonlanış || dosya[okumaİmleci++] != (224 | (kod_noktası >> 12)) || dosya[okumaİmleci++] != (128 | ((kod_noktası >> 6) & 63)) || dosya[okumaİmleci++] != (128 | (kod_noktası & 63))) return false;
        }
        return okumaİmleci == sonlanış;
    }
    static boolean Word_SMS(int sabit_değer, String Word_SMS) { return çek_sabit(sabit_değer, 1) && SMS_aralık(sabitinİlkDeğeri[sabit_değer], sabit_SANİYE_değer[sabit_değer], Word_SMS); }
    static boolean eşleşenSözcük(int birinciİşlenen, int SANİYE_işlenen) {
        if (!çek_sabit(birinciİşlenen, 1) || !çek_sabit(SANİYE_işlenen, 1) || sabit_SANİYE_değer[birinciİşlenen] != sabit_SANİYE_değer[SANİYE_işlenen]) return false;
        for (int sayı = 0; sayı < sabit_SANİYE_değer[birinciİşlenen]; sayı++) if (dosya[sabitinİlkDeğeri[birinciİşlenen] + sayı] != dosya[sabitinİlkDeğeri[SANİYE_işlenen] + sayı]) return false;
        return true;
    }
    static int sınıf_adı_SMS(int sayı) { return çek_sabit(sayı, 7) && çek_sabit(sabitinİlkDeğeri[sayı], 1) ? sabitinİlkDeğeri[sayı] : 0; }
    static int Başvuru_ad(int sayı) { return çek_sabit(sayı, 12) && çek_sabit(sabitinİlkDeğeri[sayı], 1) ? sabitinİlkDeğeri[sayı] : 0; }
    static int başvuru_türü(int sayı) { return çek_sabit(sayı, 12) && çek_sabit(sabit_SANİYE_değer[sayı], 1) ? sabit_SANİYE_değer[sayı] : 0; }
    static int tanımlayıcı_TÜR(int sonlanış, boolean boş_TÜR) {
        if (okumaKonumu >= sonlanış) { hata_değer("invalid descriptor"); return 0; }
        int değer = bayt_değer();
        if (değer == 'V' && boş_TÜR) return 0;
        if (değer == 'I' || değer == 'B' || değer == 'C' || değer == 'S' || değer == 'Z') return 1;
        if (değer == '[') { tanımlayıcı_TÜR(sonlanış, false); return 2; }
        if (değer == 'L') {
            int çalıştır = okumaKonumu;
            while (okumaKonumu < sonlanış && dosya[okumaKonumu] != ';') okumaKonumu++;
            if (okumaKonumu == sonlanış || okumaKonumu == çalıştır) hata_değer("invalid reference descriptor");
            else okumaKonumu++;
            return 2;
        }
        hata_değer("unsupported descriptor type"); return 0;
    }
    static void tanımlayıcıyıOku(int işlev_değer) {
        int Önceki_öğe = okumaKonumu, sayı = metot_TÜR[işlev_değer];
        if (!çek_sabit(sayı, 1)) return;
        okumaKonumu = sabitinİlkDeğeri[sayı]; int sonlanış = okumaKonumu + sabit_SANİYE_değer[sayı];
        if (bayt_değer() != '(') hata_değer("invalid method descriptor");
        int öğe_BAĞ_DEĞ_SAY = 0;
        while (!hata && okumaKonumu < sonlanış && dosya[okumaKonumu] != ')') {
            if (öğe_BAĞ_DEĞ_SAY == 16) { hata_değer("too many method arguments"); break; }
            metot_bağımsız_değişken_TÜR[işlev_değer * 16 + öğe_BAĞ_DEĞ_SAY++] = tanımlayıcı_TÜR(sonlanış, false);
        }
        if (okumaKonumu >= sonlanış || bayt_değer() != ')') hata_değer("invalid method descriptor");
        metot_İade[işlev_değer] = tanımlayıcı_TÜR(sonlanış, true); metot_bağımsız_değişken_BAĞ_DEĞ_SAY[işlev_değer] = öğe_BAĞ_DEĞ_SAY;
        if (okumaKonumu != sonlanış) hata_değer("invalid method descriptor");
        okumaKonumu = Önceki_öğe;
    }
    static int sabitDizininiOku() { int değer = kısaTamsayıDeğeri(); return değer == 0 ? 0 : ayrıştırılanGüncelSınıf * 512 + değer; }
    static int işlemKoduSabitiniOku() { return metot_sahip[kare_metot[kare_Dizin]] * 512 + işlemKoduKısaTamsayısınıOku(); }
    static void atlamak_öznitelik() {
        int öğe_BAĞ_DEĞ_SAY = kısaTamsayıDeğeri();
        for (int sayı = 0; sayı < öğe_BAĞ_DEĞ_SAY && !hata; sayı++) { çek_sabit(sabitDizininiOku(), 1); baytlarıAtla(bilgi()); }
    }
    static int komut_süre(int değer) {
        if (değer == 16 || değer == 18 || değer == 21 || değer == 25 || değer == 54 || değer == 58 || değer == 188) return 2;
        if (değer == 17 || değer == 19 || değer == 132 || değer >= 153 && değer <= 167
            || değer >= 178 && değer <= 184 || değer == 187 || değer == 189 || değer == 192 || değer == 193 || değer == 198 || değer == 199) return 3;
        if (değer == 185 || değer == 200) return 5;
        if (değer >= 0 && değer <= 8 || değer >= 26 && değer <= 29 || değer >= 42 && değer <= 46 || değer >= 50 && değer <= 53
            || değer >= 59 && değer <= 62 || değer >= 75 && değer <= 79 || değer >= 83 && değer <= 95
            || değer == 96 || değer == 100 || değer == 104 || değer == 108 || değer == 112 || değer == 116
            || değer == 120 || değer == 122 || değer == 124 || değer == 126 || değer == 128 || değer == 130
            || değer >= 145 && değer <= 147 || değer == 172 || değer == 176 || değer == 177 || değer == 190 || değer == 191
            || değer == 194 || değer == 195) return 1;
        return 0;
    }
    static int konum_bilgi(int okumaİmleci) {
        if (!klip(okumaİmleci, 4)) { hata_değer("truncated bytecode operand"); return 0; }
        return dosya[okumaİmleci] << 24 | dosya[okumaİmleci + 1] << 16 | dosya[okumaİmleci + 2] << 8 | dosya[okumaİmleci + 3];
    }
    static int uzunluğuOku(int okumaİmleci, int çalıştır, int sonlanış) {
        int değer = dosya[okumaİmleci], süre_değer = komut_süre(değer);
        if (değer == 170 || değer == 171) {
            int TABAN_konum = okumaİmleci + 1;
            while ((TABAN_konum - çalıştır) % 4 != 0) TABAN_konum++;
            if (sonlanış - TABAN_konum < (değer == 170 ? 12 : 8)) return 0;
            int girdi_BAĞ_DEĞ_SAY = değer == 170 ? konum_bilgi(TABAN_konum + 8) - konum_bilgi(TABAN_konum + 4) + 1 : konum_bilgi(TABAN_konum + 4);
            if (girdi_BAĞ_DEĞ_SAY < 0 || girdi_BAĞ_DEĞ_SAY > 2048) return 0;
            süre_değer = TABAN_konum - okumaİmleci + (değer == 170 ? 12 + 4 * girdi_BAĞ_DEĞ_SAY : 8 + 8 * girdi_BAĞ_DEĞ_SAY);
        }
        if (değer == 196 && okumaİmleci + 1 < sonlanış) {
            int Word_veri = dosya[okumaİmleci + 1]; süre_değer = Word_veri == 132 ? 6 : (Word_veri == 21 || Word_veri == 25 || Word_veri == 54 || Word_veri == 58) ? 4 : 0;
        }
        return süre_değer > 0 && süre_değer <= sonlanış - okumaİmleci ? süre_değer : 0;
    }
    static void çek_hedef_değer(int hedef_değer, int işlev_değer) {
        if (hedef_değer < metot_Start[işlev_değer] || hedef_değer >= metot_Bitiş[işlev_değer] || sınır_değer[hedef_değer] != işlev_değer + 1) hata_değer("invalid branch target");
    }
    static void sınıfıOku(int Sınıf_Tanım) {
        ayrıştırılanGüncelSınıf = Sınıf_Tanım; okumaKonumu = Sınıf_Tanım * 16384; Boyut = okumaKonumu + Sınıf_Tanım_boyutlandırmak[Sınıf_Tanım];
        if (bilgi() != 0xcafebabe) { hata_değer("not a class file"); return; }
        int altSürüm = kısaTamsayıDeğeri(), sürüm_değer = kısaTamsayıDeğeri();
        if (sürüm_değer < 45 || sürüm_değer > 52 || altSürüm != 0) { hata_değer("supported class versions: 45..52, minor 0"); return; }
        int sabit_BAĞ_DEĞ_SAY = kısaTamsayıDeğeri(), TABAN_konum = Sınıf_Tanım * 512;
        if (sabit_BAĞ_DEĞ_SAY < 1 || sabit_BAĞ_DEĞ_SAY > 512) { hata_değer("constant pool limit (511)"); return; }
        for (int girdi_BAĞ_DEĞ_SAY = 1; girdi_BAĞ_DEĞ_SAY < sabit_BAĞ_DEĞ_SAY && !hata; girdi_BAĞ_DEĞ_SAY++) {
            int sayı = TABAN_konum + girdi_BAĞ_DEĞ_SAY, Tip_değer = bayt_değer(); sabit_etiket[sayı] = Tip_değer;
            if (Tip_değer == 1) { sabit_SANİYE_değer[sayı] = kısaTamsayıDeğeri(); sabitinİlkDeğeri[sayı] = okumaKonumu; baytlarıAtla(sabit_SANİYE_değer[sayı]); }
            else if (Tip_değer == 3) sabitinİlkDeğeri[sayı] = bilgi();
            else if (Tip_değer == 7 || Tip_değer == 8) sabitinİlkDeğeri[sayı] = sabitDizininiOku();
            else if (Tip_değer == 9 || Tip_değer == 10 || Tip_değer == 11 || Tip_değer == 12) { sabitinİlkDeğeri[sayı] = sabitDizininiOku(); sabit_SANİYE_değer[sayı] = sabitDizininiOku(); }
            else hata_değer("unsupported constant type");
        }
        int izin_değer = kısaTamsayıDeğeri();
        if ((izin_değer & (0x2000 | 0x4000)) != 0) hata_değer("annotation/enum class unsupported");
        Sınıf_Tanım_ad[Sınıf_Tanım] = sınıf_adı_SMS(sabitDizininiOku());
        Sınıf_Tanım_ana[Sınıf_Tanım] = sınıf_adı_SMS(sabitDizininiOku());
        int arabirim_BAĞ_DEĞ_SAY = kısaTamsayıDeğeri(); if (arabirim_BAĞ_DEĞ_SAY > 16) { hata_değer("interface count limit"); return; }
        Sınıf_arabirim_BAĞ_DEĞ_SAY[Sınıf_Tanım] = arabirim_BAĞ_DEĞ_SAY;
        for (int Loop_Dizin = 0; Loop_Dizin < arabirim_BAĞ_DEĞ_SAY; Loop_Dizin++) Sınıf_arabirim[Sınıf_Tanım * 16 + Loop_Dizin] = sınıf_adı_SMS(sabitDizininiOku());
        int Alan_BAĞ_DEĞ_SAY = kısaTamsayıDeğeri();
        if (Alan_BAĞ_DEĞ_SAY > 512 - yuva_BAĞ_DEĞ_SAY) { hata_değer("field count limit (512)"); return; }
        for (int Loop_Dizin = 0; Loop_Dizin < Alan_BAĞ_DEĞ_SAY && !hata; Loop_Dizin++) {
            int Dosya_Dizin = yuva_BAĞ_DEĞ_SAY++; yuva_sahip[Dosya_Dizin] = Sınıf_Tanım; yuva_izinler[Dosya_Dizin] = kısaTamsayıDeğeri(); yuva_ad[Dosya_Dizin] = sabitDizininiOku(); yuva_TÜR[Dosya_Dizin] = sabitDizininiOku();
            çek_sabit(yuva_ad[Dosya_Dizin], 1); çek_sabit(yuva_TÜR[Dosya_Dizin], 1);
            int korunanDeğer = okumaKonumu; okumaKonumu = sabitinİlkDeğeri[yuva_TÜR[Dosya_Dizin]]; int alan_KOD = tanımlayıcı_TÜR(okumaKonumu + sabit_SANİYE_değer[yuva_TÜR[Dosya_Dizin]], false); okumaKonumu = korunanDeğer;
            if ((yuva_izinler[Dosya_Dizin] & 8) == 0) yuva_konum[Dosya_Dizin] = Sınıf_yuva_BAĞ_DEĞ_SAY[Sınıf_Tanım]++;
            int öznitelik_veri = kısaTamsayıDeğeri();
            for (int iç_konum = 0; iç_konum < öznitelik_veri && !hata; iç_konum++) {
                int ad_sabit = sabitDizininiOku(), geçerli_süre = bilgi();
                if (Word_SMS(ad_sabit, "ConstantValue") && geçerli_süre == 2) {
                    int veri_değer = sabitDizininiOku();
                    if (alan_KOD == 1 && çek_sabit(veri_değer, 3)) yuva_veri[Dosya_Dizin] = sabitinİlkDeğeri[veri_değer];
                    else if (alan_KOD == 2 && çek_sabit(veri_değer, 8)) yuva_veri[Dosya_Dizin] = sabit_SMS(sabitinİlkDeğeri[veri_değer]);
                } else baytlarıAtla(geçerli_süre);
            }
        }
        int öğe_BAĞ_DEĞ_SAY = kısaTamsayıDeğeri();
        if (öğe_BAĞ_DEĞ_SAY > 512 - metot_BAĞ_DEĞ_SAY) { hata_değer("method count limit (512)"); return; }
        for (int Loop_Dizin = 0; Loop_Dizin < öğe_BAĞ_DEĞ_SAY && !hata; Loop_Dizin++) {
            int sayı = metot_BAĞ_DEĞ_SAY++; metot_sahip[sayı] = Sınıf_Tanım;
            metot_erişim[sayı] = kısaTamsayıDeğeri(); metot_ad_SMS[sayı] = sabitDizininiOku(); metot_TÜR[sayı] = sabitDizininiOku();
            çek_sabit(metot_ad_SMS[sayı], 1); tanımlayıcıyıOku(sayı);
            if ((metot_erişim[sayı] & 8) == 0) {
                if (metot_bağımsız_değişken_BAĞ_DEĞ_SAY[sayı] == 16) { hata_değer("too many instance method arguments"); return; }
                for (int Karşılaştırma_konum = metot_bağımsız_değişken_BAĞ_DEĞ_SAY[sayı]; Karşılaştırma_konum > 0; Karşılaştırma_konum--) metot_bağımsız_değişken_TÜR[sayı * 16 + Karşılaştırma_konum] = metot_bağımsız_değişken_TÜR[sayı * 16 + Karşılaştırma_konum - 1];
                metot_bağımsız_değişken_TÜR[sayı * 16] = 2; metot_bağımsız_değişken_BAĞ_DEĞ_SAY[sayı]++;
            }
            if ((metot_erişim[sayı] & 0x100) != 0) hata_değer("user native method unsupported");
            if (Word_SMS(metot_ad_SMS[sayı], "<clinit>")) sınıfTanımınıBaşlat[Sınıf_Tanım] = sayı + 1;
            for (int ön_kamera_değer = 0; ön_kamera_değer < sayı; ön_kamera_değer++) if (metot_sahip[ön_kamera_değer] == Sınıf_Tanım && eşleşenSözcük(metot_ad_SMS[ön_kamera_değer], metot_ad_SMS[sayı]) && eşleşenSözcük(metot_TÜR[ön_kamera_değer], metot_TÜR[sayı])) hata_değer("duplicate method");
            int öznitelik_BAĞ_DEĞ_SAY = kısaTamsayıDeğeri();
            for (int öznitelik_değer = 0; öznitelik_değer < öznitelik_BAĞ_DEĞ_SAY && !hata; öznitelik_değer++) {
                int İsim = sabitDizininiOku(), süre_değer = bilgi(), çalıştır = okumaKonumu;
                if (!klip(çalıştır, süre_değer)) { hata_değer("truncated method attribute"); break; }
                if (Word_SMS(İsim, "Code")) {
                    if (metot_Start[sayı] != 0) hata_değer("duplicate Code attribute");
                    yöntemBaşınaEnBüyükYığınDerinliği[sayı] = kısaTamsayıDeğeri(); yöntemYerelDeğişkenleri[sayı] = kısaTamsayıDeğeri(); int KOD_süre = bilgi();
                    if (yöntemBaşınaEnBüyükYığınDerinliği[sayı] > 128 || yöntemYerelDeğişkenleri[sayı] > 128 || yöntemYerelDeğişkenleri[sayı] < metot_bağımsız_değişken_BAĞ_DEĞ_SAY[sayı]
                        || KOD_süre < 1 || KOD_süre > 8192) hata_değer("method memory limits exceeded");
                    metot_Start[sayı] = okumaKonumu; baytlarıAtla(KOD_süre); metot_Bitiş[sayı] = okumaKonumu;
                    int yakalayanlarınSayısı = kısaTamsayıDeğeri();
                    if (yakalayanlarınSayısı > 1024 - yakalamaSayısı) { hata_değer("exception table limit"); return; }
                    for (int iç_konum = 0; iç_konum < yakalayanlarınSayısı; iç_konum++) {
                        int hata_Başvuru = yakalamaSayısı++; yakalamaYöntemi[hata_Başvuru] = sayı;
                        yakalamaBaşlangıcı[hata_Başvuru] = metot_Start[sayı] + kısaTamsayıDeğeri(); yakalamaSonu[hata_Başvuru] = metot_Start[sayı] + kısaTamsayıDeğeri();
                        yakalamaKonumu[hata_Başvuru] = metot_Start[sayı] + kısaTamsayıDeğeri(); int kodlanmışDeğer = sabitDizininiOku(); yakalamaSınıfı[hata_Başvuru] = kodlanmışDeğer == 0 ? 0 : sınıf_adı_SMS(kodlanmışDeğer);
                    }
                    atlamak_öznitelik();
                    if (okumaKonumu != çalıştır + süre_değer) hata_değer("Code attribute size mismatch");
                } else baytlarıAtla(süre_değer);
            }
            if ((metot_erişim[sayı] & 0x400) != 0) continue;
            if (metot_Start[sayı] == 0) hata_değer("missing Code attribute");
            int yuva_girdi = metot_Start[sayı];
            while (yuva_girdi < metot_Bitiş[sayı] && !hata) {
                int süre_değer = uzunluğuOku(yuva_girdi, metot_Start[sayı], metot_Bitiş[sayı]);
                if (süre_değer == 0) { hata_değer("unsupported or truncated bytecode"); break; }
                sınır_değer[yuva_girdi] = sayı + 1; yuva_girdi += süre_değer;
            }
            yuva_girdi = metot_Start[sayı];
            while (yuva_girdi < metot_Bitiş[sayı] && !hata) {
                int değer = dosya[yuva_girdi];
                if (değer >= 153 && değer <= 167 || değer == 198 || değer == 199) çek_hedef_değer(yuva_girdi + (short)(dosya[yuva_girdi + 1] << 8 | dosya[yuva_girdi + 2]), sayı);
                if (değer == 200) çek_hedef_değer(yuva_girdi + konum_bilgi(yuva_girdi + 1), sayı);
                if (değer == 170 || değer == 171) {
                    int okumaİmleci = yuva_girdi + 1; while ((okumaİmleci - metot_Start[sayı]) % 4 != 0) okumaİmleci++;
                    çek_hedef_değer(yuva_girdi + konum_bilgi(okumaİmleci), sayı);
                    int girdi_BAĞ_DEĞ_SAY = değer == 170 ? konum_bilgi(okumaİmleci + 8) - konum_bilgi(okumaİmleci + 4) + 1 : konum_bilgi(okumaİmleci + 4);
                    okumaİmleci += değer == 170 ? 12 : 8;
                    for (int iç_konum = 0; iç_konum < girdi_BAĞ_DEĞ_SAY; iç_konum++) çek_hedef_değer(yuva_girdi + konum_bilgi(okumaİmleci + iç_konum * (değer == 170 ? 4 : 8) + (değer == 170 ? 0 : 4)), sayı);
                }
                yuva_girdi += uzunluğuOku(yuva_girdi, metot_Start[sayı], metot_Bitiş[sayı]);
            }
            for (int iç_konum = 0; iç_konum < yakalamaSayısı; iç_konum++) if (yakalamaYöntemi[iç_konum] == sayı) {
                çek_hedef_değer(yakalamaBaşlangıcı[iç_konum], sayı); çek_hedef_değer(yakalamaKonumu[iç_konum], sayı);
                if (yakalamaSonu[iç_konum] != metot_Bitiş[sayı]) çek_hedef_değer(yakalamaSonu[iç_konum], sayı);
                if (yakalamaBaşlangıcı[iç_konum] >= yakalamaSonu[iç_konum]) hata_değer("invalid exception range");
            }
        }
        if (!hata) atlamak_öznitelik();
        if (okumaKonumu != Boyut) hata_değer("extra class file data");
    }
    static int ayırmak_Depolama(int Tip_değer, int süre_değer) { return yeniBellek(Tip_değer, süre_değer); }
    static boolean nesne_değer(int Başvuru, int Tip_değer) {
        if (!bilgi_teknolojisi_geçerli_nesne(Başvuru)) return false;
        if (yığın_değer[Başvuru] != Tip_değer) { hata_değer("object type mismatch"); return false; }
        return true;
    }
    static int sabit_SMS(int Dizin) {
        if (!çek_sabit(Dizin, 1)) return 0;
        if (dize_Başvuru[Dizin] != 0) return dize_Başvuru[Dizin];
        int Başvuru = ayırmak_Depolama(1, sabit_SANİYE_değer[Dizin]); if (hata) return 0;
        int sonlanış = sabitinİlkDeğeri[Dizin] + sabit_SANİYE_değer[Dizin], sayı = sabitinİlkDeğeri[Dizin], süre_değer = 0;
        while (sayı < sonlanış && !hata) {
            int değer = dosya[sayı++];
            if (değer == 0) hata_değer("invalid modified UTF-8");
            else if (değer >= 192 && değer <= 223 && sayı < sonlanış) {
                int Sonraki_öğe = dosya[sayı++];
                if ((Sonraki_öğe & 192) != 128) hata_değer("invalid modified UTF-8");
                değer = (değer & 31) << 6 | Sonraki_öğe & 63;
                if (değer != 0 && değer < 128) hata_değer("overlong modified UTF-8");
            } else if (değer >= 224 && değer <= 239 && sayı + 1 < sonlanış) {
                int birinciİşlenen = dosya[sayı++], SANİYE_işlenen = dosya[sayı++];
                if ((birinciİşlenen & 192) != 128 || (SANİYE_işlenen & 192) != 128) hata_değer("invalid modified UTF-8");
                değer = (değer & 15) << 12 | (birinciİşlenen & 63) << 6 | SANİYE_işlenen & 63;
                if (değer < 2048) hata_değer("overlong modified UTF-8");
            } else if (değer >= 128) hata_değer("invalid modified UTF-8");
            yığın_değer[Başvuru + 2 + süre_değer++] = değer;
        }
        yığın_değer[Başvuru + 1] = süre_değer; dize_Başvuru[Dizin] = Başvuru; return Başvuru;
    }
    static int konak_karakter(String değer) {
        int Başvuru = ayırmak_Depolama(1, değer.length()); if (hata) return 0;
        for (int sayı = 0; sayı < değer.length(); sayı++) yığın_değer[Başvuru + 2 + sayı] = değer.charAt(sayı);
        return Başvuru;
    }
    static void yazma_SMS(int Başvuru) {
        if (Başvuru == 0) { kullanıcı_alanı.Yazma("null"); return; }
        if (!nesne_değer(Başvuru, 1)) return;
        for (int sayı = 0; sayı < yığın_değer[Başvuru + 1]; sayı++) kullanıcı_alanı.yazma_karakter_değer(yığın_değer[Başvuru + 2 + sayı]);
    }
    static int rakam_karakter(int değer) {
        int Başvuru = ayırmak_Depolama(1, 11); if (hata) return 0;
        int süre_değer = 0;
        if (değer < 0) yığın_değer[Başvuru + 2 + süre_değer++] = '-'; else değer = -değer;
        int konum_dizini = 1000000000; boolean çalıştır = false;
        while (konum_dizini != 0) {
            int sayı = -(değer / konum_dizini);
            if (sayı != 0 || çalıştır || konum_dizini == 1) { yığın_değer[Başvuru + 2 + süre_değer++] = '0' + sayı; çalıştır = true; }
            değer %= konum_dizini; konum_dizini /= 10;
        }
        yığın_değer[Başvuru + 1] = süre_değer; return Başvuru;
    }
    static int tamsayıyıÇöz(int Başvuru) {
        if (!nesne_değer(Başvuru, 1)) return 0;
        int süre_değer = yığın_değer[Başvuru + 1], sayı = 0, değer = 0; boolean Negatif_değer = false;
        if (süre_değer > 0 && (yığın_değer[Başvuru + 2] == '-' || yığın_değer[Başvuru + 2] == '+')) { Negatif_değer = yığın_değer[Başvuru + 2] == '-'; sayı++; }
        if (sayı == süre_değer) hata_değer("NumberFormatException");
        for (; sayı < süre_değer && !hata; sayı++) {
            int rakam_değer = yığın_değer[Başvuru + 2 + sayı] - '0';
            if (rakam_değer < 0 || rakam_değer > 9 || değer < -214748364 || değer == -214748364 && rakam_değer > (Negatif_değer ? 8 : 7)) hata_değer("NumberFormatException");
            değer = değer * 10 - rakam_değer;
        }
        return Negatif_değer ? değer : -değer;
    }
    static void değerYaz(int değer, int TÜR_değer) {
        if (hata) return;
        if (kare_Dizin < 0 || kare_Yığın[kare_Dizin] >= yöntemBaşınaEnBüyükYığınDerinliği[kare_metot[kare_Dizin]]) { hata_değer("operand stack overflow"); return; }
        int yuva_girdi = kare_Dizin * 128 + kare_Yığın[kare_Dizin]++; işlenenYığınındakiDeğerler[yuva_girdi] = değer; işlenenYığınındakiTürler[yuva_girdi] = TÜR_değer;
    }
    static int eksi(int TÜR_değer) {
        if (hata) return 0;
        if (kare_Dizin < 0 || kare_Yığın[kare_Dizin] < 1) { hata_değer("operand stack underflow"); return 0; }
        int yuva_girdi = kare_Dizin * 128 + --kare_Yığın[kare_Dizin]; dönüş_türü = işlenenYığınındakiTürler[yuva_girdi];
        if (TÜR_değer != 0 && dönüş_türü != TÜR_değer) hata_değer("operand type mismatch");
        if (dönüş_türü == 2) korumak_değer(işlenenYığınındakiDeğerler[yuva_girdi]);
        return işlenenYığınındakiDeğerler[yuva_girdi];
    }
    static void yereliOku(int Dizin, int TÜR_değer) {
        if (Dizin >= yöntemYerelDeğişkenleri[kare_metot[kare_Dizin]] || Dizin < 0 || yerel_TÜR[kare_Dizin * 128 + Dizin] != TÜR_değer) { hata_değer("invalid or uninitialized local"); return; }
        değerYaz(yerel_değer[kare_Dizin * 128 + Dizin], TÜR_değer);
    }
    static void yazma_yerel(int Dizin, int TÜR_değer) {
        if (Dizin >= yöntemYerelDeğişkenleri[kare_metot[kare_Dizin]] || Dizin < 0) { hata_değer("local index out of range"); return; }
        int değer = eksi(TÜR_değer); yerel_değer[kare_Dizin * 128 + Dizin] = değer; yerel_TÜR[kare_Dizin * 128 + Dizin] = TÜR_değer;
    }
    static int işlemKoduBaytınıOku() {
        int konum = kare_konum[kare_Dizin];
        if (konum < metot_Start[kare_metot[kare_Dizin]] || konum >= metot_Bitiş[kare_metot[kare_Dizin]]) { hata_değer("instruction pointer out of range"); return 0; }
        kare_konum[kare_Dizin]++; return dosya[konum];
    }
    static int işlemKoduKısaTamsayısınıOku() { return işlemKoduBaytınıOku() << 8 | işlemKoduBaytınıOku(); }
    static void taşımak_değer_83b651b8(int konum) {
        int işlev_değer = kare_metot[kare_Dizin];
        if (konum < metot_Start[işlev_değer] || konum >= metot_Bitiş[işlev_değer] || sınır_değer[konum] != işlev_değer + 1) hata_değer("invalid branch target");
        else kare_konum[kare_Dizin] = konum;
    }
    static void çağrıYap(int işlev_değer) {
        if (kare_Dizin % 32 == 31) { hata_değer("call stack limit (32)"); return; }
        int Sonraki_öğe = kare_Dizin + 1;
        for (int sayı = 0; sayı < 128; sayı++) yerel_TÜR[Sonraki_öğe * 128 + sayı] = 0;
        for (int sayı = metot_bağımsız_değişken_BAĞ_DEĞ_SAY[işlev_değer] - 1; sayı >= 0; sayı--) {
            yerel_değer[Sonraki_öğe * 128 + sayı] = eksi(metot_bağımsız_değişken_TÜR[işlev_değer * 16 + sayı]); yerel_TÜR[Sonraki_öğe * 128 + sayı] = metot_bağımsız_değişken_TÜR[işlev_değer * 16 + sayı];
        }
        if (hata) return;
        kare_Dizin = Sonraki_öğe; çerçeveyiBaşlat[kare_Dizin] = 0; kare_metot[kare_Dizin] = işlev_değer; kare_konum[kare_Dizin] = metot_Start[işlev_değer]; kare_Yığın[kare_Dizin] = 0;
    }
    static void İade_KR(int TÜR_değer) {
        if (TÜR_değer != metot_İade[kare_metot[kare_Dizin]]) { hata_değer("return type mismatch"); return; }
        int değer = TÜR_değer == 0 ? 0 : eksi(TÜR_değer);
        if (çerçeveyiBaşlat[kare_Dizin] != 0) Sınıf_Tanım_Durum[çerçeveyiBaşlat[kare_Dizin] - 1] = 2;
        if (kare_kilit[kare_Dizin] != 0) { sürüm_kilit(kare_kilit[kare_Dizin]); kare_kilit[kare_Dizin] = 0; }
        kare_Dizin--; if (kare_Dizin >= geçerli_yazışma * 32 && TÜR_değer != 0) değerYaz(değer, TÜR_değer);
    }
    static int[] akış_dosya_adı = new int[64];
    static void Dosya_akış_Ara(int sahip_değer, int İsim, int biçim_değer, int komut) {
        boolean metinÇıktısı = Word_SMS(sahip_değer, "java/io/FileOutputStream");
        int Tip_değer = metinÇıktısı ? 6 : 5;
        if (komut == 183 && Word_SMS(İsim, "<init>")) {
            boolean sonrakiBaytDeğeri = false;
            if (metinÇıktısı && Word_SMS(biçim_değer, "(Ljava/lang/String;Z)V")) sonrakiBaytDeğeri = eksi(1) != 0;
            else if (!Word_SMS(biçim_değer, "(Ljava/lang/String;)V")) { hata_değer("unsupported file stream constructor"); return; }
            int Dosya_girdi_ad = eksi(2), akış_değer = eksi(2);
            if (!nesne_değer(Dosya_girdi_ad, 1) || !nesne_değer(akış_değer, Tip_değer) || hata) return;
            if (yığın_değer[akış_değer + 3] != 0) { hata_değer("file stream already initialized"); return; }
            int süre_değer = yığın_değer[Dosya_girdi_ad + 1];
            if (süre_değer < 1 || süre_değer > 63) { hata_değer("invalid file name length"); return; }
            for (int yuva_girdi = 0; yuva_girdi < süre_değer; yuva_girdi++) {
                int değer = yığın_değer[Dosya_girdi_ad + 2 + yuva_girdi];
                if (değer < 1) { hata_değer("invalid file stream path"); return; }
                akış_dosya_adı[yuva_girdi] = değer;
            }
            akış_dosya_adı[süre_değer] = 0;
            int tanımlayıcı_girdi = kullanıcı_alanı.açık_Dosya_tanımlayıcı(akış_dosya_adı, metinÇıktısı ? (sonrakiBaytDeğeri ? 1089 : 577) : 0);
            if (tanımlayıcı_girdi < 0) { hata_değer("FileNotFoundException: file open failed"); return; }
            yığın_değer[akış_değer + 2] = tanımlayıcı_girdi; yığın_değer[akış_değer + 3] = 1;
            return;
        }
        if (komut != 182) { hata_değer("invalid file stream invocation"); return; }
        if ((metinÇıktısı && Word_SMS(İsim, "write") || !metinÇıktısı && Word_SMS(İsim, "read"))
            && (Word_SMS(biçim_değer, metinÇıktısı ? "([B)V" : "([B)I") || Word_SMS(biçim_değer, metinÇıktısı ? "([BII)V" : "([BII)I"))) {
            boolean klip_değer = Word_SMS(biçim_değer, metinÇıktısı ? "([BII)V" : "([BII)I");
            int girdi_BAĞ_DEĞ_SAY = klip_değer ? eksi(1) : 0, başlangıçNoktası = klip_değer ? eksi(1) : 0, veri_DİZİ = eksi(2), nesne_Başvuru = eksi(2);
            if (!nesne_değer(veri_DİZİ, 20) || !nesne_değer(nesne_Başvuru, Tip_değer)) return;
            if (!klip_değer) girdi_BAĞ_DEĞ_SAY = yığın_değer[veri_DİZİ + 1];
            if (başlangıçNoktası < 0 || girdi_BAĞ_DEĞ_SAY < 0 || başlangıçNoktası > yığın_değer[veri_DİZİ + 1] - girdi_BAĞ_DEĞ_SAY) { istisnaFırlat(6, "file buffer bounds"); return; }
            if (yığın_değer[nesne_Başvuru + 3] == 0 || yığın_değer[nesne_Başvuru + 2] < 0) { hata_değer("IOException: stream closed"); return; }
            int Bitenler_BAĞ_DEĞ_SAY = 0;
            while (Bitenler_BAĞ_DEĞ_SAY < girdi_BAĞ_DEĞ_SAY && !hata) {
                int dönenDeğer = metinÇıktısı ? kullanıcı_alanı.dosyayaTekBaytYaz(yığın_değer[nesne_Başvuru + 2], yığın_değer[veri_DİZİ + 2 + başlangıçNoktası + Bitenler_BAĞ_DEĞ_SAY]) : kullanıcı_alanı.dosyadanTekBaytOku(yığın_değer[nesne_Başvuru + 2]);
                if (dönenDeğer < 0) { hata_değer(metinÇıktısı ? "IOException: write failed" : "IOException: read failed"); break; }
                if (!metinÇıktısı && dönenDeğer == 256) break;
                if (!metinÇıktısı) yığın_değer[veri_DİZİ + 2 + başlangıçNoktası + Bitenler_BAĞ_DEĞ_SAY] = (byte)dönenDeğer;
                Bitenler_BAĞ_DEĞ_SAY++;
            }
            if (!metinÇıktısı) değerYaz(girdi_BAĞ_DEĞ_SAY != 0 && Bitenler_BAĞ_DEĞ_SAY == 0 ? -1 : Bitenler_BAĞ_DEĞ_SAY, 1);
            return;
        }
        if (metinÇıktısı && Word_SMS(İsim, "flush") && Word_SMS(biçim_değer, "()V")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, Tip_değer) && yığın_değer[nesne_Başvuru + 2] < 0) hata_değer("IOException: stream closed"); return; }
        int Eylem = -1, değer = 0;
        if (Word_SMS(İsim, "close") && Word_SMS(biçim_değer, "()V")) Eylem = 0;
        if (!metinÇıktısı && Word_SMS(İsim, "read") && Word_SMS(biçim_değer, "()I")) Eylem = 1;
        if (metinÇıktısı && Word_SMS(İsim, "write") && Word_SMS(biçim_değer, "(I)V")) { Eylem = 2; değer = eksi(1); }
        if (Eylem < 0) { hata_değer("unsupported file stream method"); return; }
        int akış_değer = eksi(2);
        if (!nesne_değer(akış_değer, Tip_değer) || hata) return;
        if (yığın_değer[akış_değer + 3] == 0) { hata_değer("uninitialized file stream"); return; }
        int tanımlayıcı_girdi = yığın_değer[akış_değer + 2];
        if (Eylem == 0) {
            if (tanımlayıcı_girdi >= 0 && kullanıcı_alanı.Kapat_Dosya_tanımlayıcı(tanımlayıcı_girdi) < 0) hata_değer("IOException: close failed");
            yığın_değer[akış_değer + 2] = -1; return;
        }
        if (tanımlayıcı_girdi < 0) { hata_değer("IOException: stream closed"); return; }
        if (Eylem == 1) {
            int sonuç = kullanıcı_alanı.dosyadanTekBaytOku(tanımlayıcı_girdi);
            if (sonuç < -1) hata_değer("IOException: read failed"); else değerYaz(sonuç == 256 ? -1 : sonuç, 1);
        } else if (kullanıcı_alanı.dosyayaTekBaytYaz(tanımlayıcı_girdi, değer) != 1) hata_değer("IOException: write failed");
    }
    static void Ara_metot(int Dizin, int komut) {
        if (Dizin <= 0 || Dizin >= sabit_etiket.length || (sabit_etiket[Dizin] != 10 && sabit_etiket[Dizin] != 11)) { hata_değer("invalid method reference"); return; }
        int sahip_değer = sınıf_adı_SMS(sabitinİlkDeğeri[Dizin]), İsim = Başvuru_ad(sabit_SANİYE_değer[Dizin]), biçim_değer = başvuru_türü(sabit_SANİYE_değer[Dizin]);
        if (hata) return;
        if (varsayılanıÇağır(sahip_değer, İsim, biçim_değer, komut)) return;
        if (Word_SMS(sahip_değer, "java/io/FileInputStream") || Word_SMS(sahip_değer, "java/io/FileOutputStream")) {
            Dosya_akış_Ara(sahip_değer, İsim, biçim_değer, komut); return;
        }
        if (komut == 184 && Word_SMS(sahip_değer, "java/lang/Integer") && Word_SMS(İsim, "parseInt") && Word_SMS(biçim_değer, "(Ljava/lang/String;)I")) {
            değerYaz(tamsayıyıÇöz(eksi(2)), 1); return;
        }
        if (komut == 182 && Word_SMS(sahip_değer, "java/io/PrintStream") && (Word_SMS(İsim, "println") || Word_SMS(İsim, "print"))) {
            int TÜR_değer = 0, değer = 0;
            if (Word_SMS(biçim_değer, "(I)V")) { TÜR_değer = 1; değer = eksi(1); }
            else if (Word_SMS(biçim_değer, "(Z)V")) { TÜR_değer = 2; değer = eksi(1); }
            else if (Word_SMS(biçim_değer, "(C)V")) { TÜR_değer = 3; değer = eksi(1); }
            else if (Word_SMS(biçim_değer, "(Ljava/lang/String;)V")) { TÜR_değer = 4; değer = eksi(2); }
            else if (!Word_SMS(biçim_değer, "()V") || !Word_SMS(İsim, "println")) hata_değer("unsupported print descriptor");
            if (eksi(2) != -1) hata_değer("invalid PrintStream receiver");
            if (hata) return;
            if (TÜR_değer == 1) JavaAraçları.sayıYaz(değer);
            if (TÜR_değer == 2) kullanıcı_alanı.Yazma(değer == 0 ? "false" : "true");
            if (TÜR_değer == 3) kullanıcı_alanı.yazma_karakter_değer(değer & 65535);
            if (TÜR_değer == 4) yazma_SMS(değer);
            if (Word_SMS(İsim, "println")) kullanıcı_alanı.yazma_karakter_değer(10);
            return;
        }
        if (komut == 182 && Word_SMS(sahip_değer, "java/lang/String")) {
            if (Word_SMS(İsim, "length") && Word_SMS(biçim_değer, "()I")) {
                int Başvuru = eksi(2); if (nesne_değer(Başvuru, 1)) değerYaz(yığın_değer[Başvuru + 1], 1); return;
            }
            if (Word_SMS(İsim, "charAt") && Word_SMS(biçim_değer, "(I)C")) {
                int alt_simge_değer = eksi(1), Başvuru = eksi(2);
                if (nesne_değer(Başvuru, 1)) {
                    if (alt_simge_değer < 0 || alt_simge_değer >= yığın_değer[Başvuru + 1]) hata_değer("StringIndexOutOfBoundsException"); else değerYaz(yığın_değer[Başvuru + 2 + alt_simge_değer], 1);
                }
                return;
            }
        }
        if (Word_SMS(sahip_değer, "java/lang/StringBuilder")) {
            if (komut == 183 && Word_SMS(İsim, "<init>") && Word_SMS(biçim_değer, "()V")) { nesne_değer(eksi(2), 4); return; }
            if (komut == 182 && Word_SMS(İsim, "toString") && Word_SMS(biçim_değer, "()Ljava/lang/String;")) {
                int Başvuru = eksi(2); if (nesne_değer(Başvuru, 4)) değerYaz(yığın_değer[Başvuru + 2] == 0 ? konak_karakter("") : yığın_değer[Başvuru + 2], 2); return;
            }
            if (komut == 182 && Word_SMS(İsim, "append")) {
                int metin = 0;
                if (Word_SMS(biçim_değer, "(I)Ljava/lang/StringBuilder;")) metin = rakam_karakter(eksi(1));
                else if (Word_SMS(biçim_değer, "(Z)Ljava/lang/StringBuilder;")) metin = konak_karakter(eksi(1) == 0 ? "false" : "true");
                else if (Word_SMS(biçim_değer, "(C)Ljava/lang/StringBuilder;")) {
                    int değer = eksi(1); metin = ayırmak_Depolama(1, 1); if (!hata) yığın_değer[metin + 2] = değer & 65535;
                }
                else if (Word_SMS(biçim_değer, "(Ljava/lang/String;)Ljava/lang/StringBuilder;")) { metin = eksi(2); if (metin == 0) metin = konak_karakter("null"); }
                else { hata_değer("unsupported StringBuilder append"); return; }
                int Başvuru = eksi(2); if (!nesne_değer(Başvuru, 4) || !nesne_değer(metin, 1)) return;
                int ön_kamera_değer = yığın_değer[Başvuru + 2], ön_kamera_değer_süre = ön_kamera_değer == 0 ? 0 : yığın_değer[ön_kamera_değer + 1], BACK_değer_süre = yığın_değer[metin + 1];
                int yeniMetin = ayırmak_Depolama(1, ön_kamera_değer_süre + BACK_değer_süre); if (hata) return;
                for (int sayı = 0; sayı < ön_kamera_değer_süre; sayı++) yığın_değer[yeniMetin + 2 + sayı] = yığın_değer[ön_kamera_değer + 2 + sayı];
                for (int sayı = 0; sayı < BACK_değer_süre; sayı++) yığın_değer[yeniMetin + 2 + ön_kamera_değer_süre + sayı] = yığın_değer[metin + 2 + sayı];
                yığın_değer[Başvuru + 2] = yeniMetin; değerYaz(Başvuru, 2); return;
            }
        }
        int Sınıf_Tanım = BUL_Sınıf_Tanım(sahip_değer); if (Sınıf_Tanım < 0 || hata) return;
        int Dosya_Dizin = BUL_metot(Sınıf_Tanım, İsim, biçim_değer);
        if (Dosya_Dizin < 0) {
            for (int kod_noktası = Sınıf_Tanım, girdi_BAĞ_DEĞ_SAY = 0; kod_noktası >= 0 && girdi_BAĞ_DEĞ_SAY < 16; girdi_BAĞ_DEĞ_SAY++, kod_noktası = ana_Sınıf(kod_noktası))
                if (Word_SMS(Sınıf_Tanım_ana[kod_noktası], "java/lang/Thread")) { işParçacığınıÇağır(İsim, biçim_değer, komut); return; }
            hata_değer("NoSuchMethodError"); return;
        }
        if (((metot_erişim[Dosya_Dizin] & 8) != 0) != (komut == 184)) { hata_değer("method static/instance mismatch"); return; }
        if (komut == 184) { if (!başlat(metot_sahip[Dosya_Dizin], çerçeveKomutu[kare_Dizin])) return; }
        else {
            int okumaİmleci = kare_Yığın[kare_Dizin] - metot_bağımsız_değişken_BAĞ_DEĞ_SAY[Dosya_Dizin];
            if (okumaİmleci < 0 || işlenenYığınındakiTürler[kare_Dizin * 128 + okumaİmleci] != 2) { hata_değer("invalid method receiver"); return; }
            int nesne_Başvuru = işlenenYığınındakiDeğerler[kare_Dizin * 128 + okumaİmleci];
            if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return;
            if (yığın_değer[nesne_Başvuru] < 32 || !sınıfıİçerirMi(yığın_değer[nesne_Başvuru] - 32, sahip_değer)) { hata_değer("method receiver type mismatch"); return; }
            if (komut != 183) Dosya_Dizin = BUL_metot(yığın_değer[nesne_Başvuru] - 32, İsim, biçim_değer);
        }
        if (Dosya_Dizin < 0 || (metot_erişim[Dosya_Dizin] & 0x400) != 0) { hata_değer("AbstractMethodError"); return; }
        int kilit_Başvuru = 0;
        if ((metot_erişim[Dosya_Dizin] & 32) != 0) {
            if (komut == 184) { int kod_noktası = metot_sahip[Dosya_Dizin]; if (Sınıf_kilit[kod_noktası] == 0) Sınıf_kilit[kod_noktası] = ayırmak_Depolama(8, 0); kilit_Başvuru = Sınıf_kilit[kod_noktası]; }
            else kilit_Başvuru = işlenenYığınındakiDeğerler[kare_Dizin * 128 + kare_Yığın[kare_Dizin] - metot_bağımsız_değişken_BAĞ_DEĞ_SAY[Dosya_Dizin]];
            if (!kilidiAl(kilit_Başvuru)) { if (!hata) kare_konum[kare_Dizin] = çerçeveKomutu[kare_Dizin]; return; }
        }
        çağrıYap(Dosya_Dizin); if (!hata) kare_kilit[kare_Dizin] = kilit_Başvuru;
    }
    static boolean diziyeYazılabilirMi(int DİZİ_Başvuru, int veri_değer) {
        if (veri_değer == 0 || dizi_öğesi[DİZİ_Başvuru] == 0) return true;
        boolean başarılıMı = dizi_öğesi[DİZİ_Başvuru] == -1 ? (veri_değer > 0 && veri_değer < yığın_Bitiş_konum && yığın_değer[veri_değer] == 1) : eşleşenNesne(veri_değer, dizi_öğesi[DİZİ_Başvuru]);
        if (!başarılıMı && !hata) istisnaFırlat(17, "array element type mismatch");
        return başarılıMı;
    }
    static int DİZİ_yuva(int Başvuru, int alt_simge_değer, int TÜR_değer) {
        if (!nesne_değer(Başvuru, TÜR_değer)) return 0;
        if (alt_simge_değer < 0 || alt_simge_değer >= yığın_değer[Başvuru + 1]) { hata_değer("ArrayIndexOutOfBoundsException"); return 0; }
        return Başvuru + 2 + alt_simge_değer;
    }
    static void yürütmek_komut() {
        int bölümdenKalanVeri = 500000, parça_değer = 100;
        while (true) {
            if (hata) { if (fırlatılanNesne != 0) sap_özel_durum(); if (hata || kare_Dizin < geçerli_yazışma * 32) break; }
            if (kare_Dizin < geçerli_yazışma * 32 || değişiklik_isteği || --parça_değer == 0) { if (!geçiş_yazışma()) break; parça_değer = 100; }
            if (kare_Dizin == 0 && Sınıf_Tanım_Durum[girdi_Sınıf_Tanım] != 2 && !başlat(girdi_Sınıf_Tanım, kare_konum[kare_Dizin])) continue;
            if (kare_Dizin == geçerli_yazışma * 32 && geçerli_yazışma != 0 && (metot_erişim[kare_metot[kare_Dizin]] & 32) != 0 && kare_kilit[kare_Dizin] == 0) {
                int nesne_Başvuru = yazışma_hedef[geçerli_yazışma]; if (!kilidiAl(nesne_Başvuru)) { if (hata) break; continue; } kare_kilit[kare_Dizin] = nesne_Başvuru;
            }
            geçiciSayı = 0;
            if (--bölümdenKalanVeri == 0) { hata_değer("instruction limit (500000)"); break; }
            int çalıştır = kare_konum[kare_Dizin]; çerçeveKomutu[kare_Dizin] = çalıştır; int değer = işlemKoduBaytınıOku();
            if (hata) break;
            if (değer == 0) continue;
            if (değer == 1) { değerYaz(0, 2); continue; }
            if (değer >= 2 && değer <= 8) { değerYaz(değer - 3, 1); continue; }
            if (değer == 16) { değerYaz((byte)işlemKoduBaytınıOku(), 1); continue; }
            if (değer == 17) { değerYaz((short)işlemKoduKısaTamsayısınıOku(), 1); continue; }
            if (değer == 18 || değer == 19) {
                int sayı = metot_sahip[kare_metot[kare_Dizin]] * 512 + (değer == 18 ? işlemKoduBaytınıOku() : işlemKoduKısaTamsayısınıOku());
                if (sayı <= 0 || sayı >= sabit_etiket.length) hata_değer("invalid ldc constant");
                else if (sabit_etiket[sayı] == 3) değerYaz(sabitinİlkDeğeri[sayı], 1);
                else if (sabit_etiket[sayı] == 8) değerYaz(sabit_SMS(sabitinİlkDeğeri[sayı]), 2);
                else hata_değer("unsupported ldc constant");
                continue;
            }
            if (değer == 21 || değer == 25) { yereliOku(işlemKoduBaytınıOku(), değer == 21 ? 1 : 2); continue; }
            if (değer >= 26 && değer <= 29) { yereliOku(değer - 26, 1); continue; }
            if (değer >= 42 && değer <= 45) { yereliOku(değer - 42, 2); continue; }
            if (değer == 54 || değer == 58) { yazma_yerel(işlemKoduBaytınıOku(), değer == 54 ? 1 : 2); continue; }
            if (değer >= 59 && değer <= 62) { yazma_yerel(değer - 59, 1); continue; }
            if (değer >= 75 && değer <= 78) { yazma_yerel(değer - 75, 2); continue; }
            if (değer == 46 || değer >= 50 && değer <= 53) {
                int girdi_konum = eksi(1), nesne_Başvuru = eksi(2), alan_KOD = değer == 46 ? 2 : değer == 50 ? 3 : değer == 51 ? 20 : değer == 52 ? 22 : 23;
                if (değer == 51 && nesne_Başvuru > 0 && nesne_Başvuru < yığın_Bitiş_konum && yığın_değer[nesne_Başvuru] == 21) alan_KOD = 21;
                int okumaİmleci = DİZİ_yuva(nesne_Başvuru, girdi_konum, alan_KOD); if (!hata) değerYaz(yığın_değer[okumaİmleci], değer == 50 ? 2 : 1); continue;
            }
            if (değer == 79 || değer >= 83 && değer <= 86) {
                int girdi_Başvuru = eksi(değer == 83 ? 2 : 1), girdi_konum = eksi(1), nesne_Başvuru = eksi(2), alan_KOD = değer == 79 ? 2 : değer == 83 ? 3 : değer == 84 ? 20 : değer == 85 ? 22 : 23;
                if (değer == 84 && nesne_Başvuru > 0 && nesne_Başvuru < yığın_Bitiş_konum && yığın_değer[nesne_Başvuru] == 21) alan_KOD = 21;
                int okumaİmleci = DİZİ_yuva(nesne_Başvuru, girdi_konum, alan_KOD);
                if (!hata && alan_KOD == 3 && !diziyeYazılabilirMi(nesne_Başvuru, girdi_Başvuru)) continue;
                if (!hata) yığın_değer[okumaİmleci] = alan_KOD == 20 ? (byte)girdi_Başvuru : alan_KOD == 21 ? girdi_Başvuru & 1 : alan_KOD == 22 ? (char)girdi_Başvuru : alan_KOD == 23 ? (short)girdi_Başvuru : girdi_Başvuru;
                continue;
            }
            if (değer >= 87 && değer <= 95) { yığınKomutu(değer); continue; }
            if (değer == 96 || değer == 100 || değer == 104 || değer == 108 || değer == 112 || değer == 120
                || değer == 122 || değer == 124 || değer == 126 || değer == 128 || değer == 130) {
                int SANİYE_işlenen = eksi(1), birinciİşlenen = eksi(1), sonuç = 0;
                if ((değer == 108 || değer == 112) && SANİYE_işlenen == 0) { hata_değer("ArithmeticException: / by zero"); continue; }
                if (değer == 96) sonuç = birinciİşlenen + SANİYE_işlenen;
                if (değer == 100) sonuç = birinciİşlenen - SANİYE_işlenen;
                if (değer == 104) sonuç = birinciİşlenen * SANİYE_işlenen;
                if (değer == 108) sonuç = birinciİşlenen / SANİYE_işlenen;
                if (değer == 112) sonuç = birinciİşlenen % SANİYE_işlenen;
                if (değer == 120) sonuç = birinciİşlenen << SANİYE_işlenen;
                if (değer == 122) sonuç = birinciİşlenen >> SANİYE_işlenen;
                if (değer == 124) sonuç = birinciİşlenen >>> SANİYE_işlenen;
                if (değer == 126) sonuç = birinciİşlenen & SANİYE_işlenen;
                if (değer == 128) sonuç = birinciİşlenen | SANİYE_işlenen;
                if (değer == 130) sonuç = birinciİşlenen ^ SANİYE_işlenen;
                değerYaz(sonuç, 1); continue;
            }
            if (değer == 116) { değerYaz(-eksi(1), 1); continue; }
            if (değer == 132) {
                int yerel_Scope = işlemKoduBaytınıOku(), artış_adım = (byte)işlemKoduBaytınıOku(); yereliOku(yerel_Scope, 1); değerYaz(eksi(1) + artış_adım, 1); yazma_yerel(yerel_Scope, 1); continue;
            }
            if (değer >= 145 && değer <= 147) {
                int sayı = eksi(1); değerYaz(değer == 145 ? (byte)sayı : değer == 146 ? (char)sayı : (short)sayı, 1); continue;
            }
            if (değer >= 153 && değer <= 167 || değer == 198 || değer == 199) {
                int hedef_değer = çalıştır + (short)işlemKoduKısaTamsayısınıOku(); boolean devamEtmeli = değer == 167;
                if (değer >= 153 && değer <= 158) {
                    int sayı = eksi(1); devamEtmeli = değer == 153 ? sayı == 0 : değer == 154 ? sayı != 0 : değer == 155 ? sayı < 0 : değer == 156 ? sayı >= 0 : değer == 157 ? sayı > 0 : sayı <= 0;
                } else if (değer >= 159 && değer <= 166) {
                    int SANİYE_işlenen = eksi(değer >= 165 ? 2 : 1), birinciİşlenen = eksi(değer >= 165 ? 2 : 1);
                    devamEtmeli = değer == 159 || değer == 165 ? birinciİşlenen == SANİYE_işlenen : değer == 160 || değer == 166 ? birinciİşlenen != SANİYE_işlenen : değer == 161 ? birinciİşlenen < SANİYE_işlenen : değer == 162 ? birinciİşlenen >= SANİYE_işlenen : değer == 163 ? birinciİşlenen > SANİYE_işlenen : birinciİşlenen <= SANİYE_işlenen;
                } else if (değer == 198 || değer == 199) { int sayı = eksi(2); devamEtmeli = değer == 198 ? sayı == 0 : sayı != 0; }
                if (devamEtmeli) taşımak_değer_83b651b8(hedef_değer); continue;
            }
            if (değer == 172 || değer == 176 || değer == 177) { İade_KR(değer == 172 ? 1 : değer == 176 ? 2 : 0); continue; }
            if (değer >= 178 && değer <= 181) { alanıÇağır(işlemKoduSabitiniOku(), değer, çalıştır); continue; }
            if (değer >= 182 && değer <= 185) {
                int kodlanmışDeğer = işlemKoduSabitiniOku();
                if (değer == 185) { int toplam_BAĞ_DEĞ_SAY = işlemKoduBaytınıOku(); if (toplam_BAĞ_DEĞ_SAY == 0 || işlemKoduBaytınıOku() != 0) { hata_değer("invalid invokeinterface operands"); continue; } }
                Ara_metot(kodlanmışDeğer, değer); continue;
            }
            if (değer == 187) { yeniNesne(sınıf_adı_SMS(işlemKoduSabitiniOku()), çalıştır); continue; }
            if (değer == 188 || değer == 189) {
                int alan_KOD = 3, bileşen = 0;
                if (değer == 188) { int geçiciVeri = işlemKoduBaytınıOku(); alan_KOD = geçiciVeri == 10 ? 2 : geçiciVeri == 8 ? 20 : geçiciVeri == 4 ? 21 : geçiciVeri == 5 ? 22 : geçiciVeri == 9 ? 23 : 0; }
                else bileşen = sınıf_adı_SMS(işlemKoduSabitiniOku());
                if (alan_KOD == 0) { hata_değer("unsupported primitive array type"); continue; }
                int geçerli_süre = eksi(1), nesne_Başvuru = ayırmak_Depolama(alan_KOD, geçerli_süre); if (!hata) dizi_öğesi[nesne_Başvuru] = bileşen; değerYaz(nesne_Başvuru, 2); continue;
            }
            if (değer == 190) {
                int nesne_Başvuru = eksi(2);
                if (bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) { int Karşılaştırma_konum = yığın_değer[nesne_Başvuru]; if (Karşılaştırma_konum != 2 && Karşılaştırma_konum != 3 && (Karşılaştırma_konum < 20 || Karşılaştırma_konum > 23)) hata_değer("not an array"); else değerYaz(yığın_değer[nesne_Başvuru + 1], 1); }
                continue;
            }
            if (değer == 191) {
                int nesne_Başvuru = eksi(2); if (bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) { if (yığın_değer[nesne_Başvuru] != 9) hata_değer("athrow requires supported Throwable"); else { fırlatılanNesne = nesne_Başvuru; hata = true; } }
                continue;
            }
            if (değer == 192 || değer == 193) {
                int ad_sabit = sınıf_adı_SMS(işlemKoduSabitiniOku()), nesne_Başvuru = eksi(2); boolean KAÇINCI = eşleşenNesne(nesne_Başvuru, ad_sabit);
                if (değer == 193) değerYaz(nesne_Başvuru != 0 && KAÇINCI ? 1 : 0, 1);
                else { if (!KAÇINCI && !hata) hata_değer("ClassCastException"); değerYaz(nesne_Başvuru, 2); }
                continue;
            }
            if (değer == 170 || değer == 171) {
                int okumaİmleci = çalıştır + 1, Dosya_Dizin = kare_metot[kare_Dizin], tuş_Başvuru = eksi(1);
                while ((okumaİmleci - metot_Start[Dosya_Dizin]) % 4 != 0) okumaİmleci++;
                int hedef_ADRES = konum_bilgi(okumaİmleci);
                if (değer == 170) { int düşükDeğer = konum_bilgi(okumaİmleci + 4), yüksekDeğer = konum_bilgi(okumaİmleci + 8); if (tuş_Başvuru >= düşükDeğer && tuş_Başvuru <= yüksekDeğer) hedef_ADRES = konum_bilgi(okumaİmleci + 12 + (tuş_Başvuru - düşükDeğer) * 4); }
                else { int toplam_BAĞ_DEĞ_SAY = konum_bilgi(okumaİmleci + 4); for (int Loop_Dizin = 0; Loop_Dizin < toplam_BAĞ_DEĞ_SAY; Loop_Dizin++) if (konum_bilgi(okumaİmleci + 8 + Loop_Dizin * 8) == tuş_Başvuru) hedef_ADRES = konum_bilgi(okumaİmleci + 12 + Loop_Dizin * 8); }
                taşımak_değer_83b651b8(çalıştır + hedef_ADRES); continue;
            }
            if (değer == 200) { taşımak_değer_83b651b8(çalıştır + konum_bilgi(çalıştır + 1)); continue; }
            if (değer == 194 || değer == 195) {
                int nesne_Başvuru = eksi(2);
                if (değer == 195) sürüm_kilit(nesne_Başvuru);
                else if (!kilidiAl(nesne_Başvuru) && !hata) { değerYaz(nesne_Başvuru, 2); kare_konum[kare_Dizin] = çalıştır; }
                continue;
            }
            if (değer == 196) {
                int komut_KOD = işlemKoduBaytınıOku(), girdi_konum = işlemKoduKısaTamsayısınıOku();
                if (komut_KOD == 21 || komut_KOD == 25) yereliOku(girdi_konum, komut_KOD == 21 ? 1 : 2);
                else if (komut_KOD == 54 || komut_KOD == 58) yazma_yerel(girdi_konum, komut_KOD == 54 ? 1 : 2);
                else if (komut_KOD == 132) { int DELTA_değer = (short)işlemKoduKısaTamsayısınıOku(); yereliOku(girdi_konum, 1); değerYaz(eksi(1) + DELTA_değer, 1); yazma_yerel(girdi_konum, 1); }
                else hata_değer("unsupported wide opcode");
                continue;
            }
            hata_değer("unsupported bytecode");
        }
    }
    static int BUL_Sınıf_Tanım(int İsim) {
        for (int Loop_Dizin = 0; Loop_Dizin < Sınıf_Tanım_BAĞ_DEĞ_SAY; Loop_Dizin++) if (Sınıf_Tanım_ad[Loop_Dizin] != 0 && eşleşenSözcük(Sınıf_Tanım_ad[Loop_Dizin], İsim)) return Loop_Dizin;
        return yük_Sınıf_Tanım(sabit_SMS(İsim));
    }
    static int yük_Sınıf_Tanım(int ad_dize) {
        if (!nesne_değer(ad_dize, 1)) return -1;
        int süre_değer = yığın_değer[ad_dize + 1];
        if (süre_değer < 1 || süre_değer > 505 || Sınıf_Tanım_BAĞ_DEĞ_SAY == 16) { hata_değer("class name/count limit"); return -1; }
        for (int Loop_Dizin = 0; Loop_Dizin < süre_değer; Loop_Dizin++) { int kod_noktası = yığın_değer[ad_dize + 2 + Loop_Dizin]; dosya_adı_SMS[Loop_Dizin] = kod_noktası == '/' ? '.' : kod_noktası; }
        dosya_adı_SMS[süre_değer] = '.'; dosya_adı_SMS[süre_değer + 1] = 'c'; dosya_adı_SMS[süre_değer + 2] = 'l'; dosya_adı_SMS[süre_değer + 3] = 'a'; dosya_adı_SMS[süre_değer + 4] = 's'; dosya_adı_SMS[süre_değer + 5] = 's'; dosya_adı_SMS[süre_değer + 6] = 0;
        int Boyut = kullanıcı_alanı.dosyayıOku(dosya_adı_SMS, geçici_dosya);
        if (Boyut < 0) { hata_değer("ClassNotFoundException"); return -1; }
        int Sınıf_Tanım = Sınıf_Tanım_BAĞ_DEĞ_SAY++; Sınıf_Tanım_boyutlandırmak[Sınıf_Tanım] = Boyut;
        for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) dosya[Sınıf_Tanım * 16384 + Loop_Dizin] = geçici_dosya[Loop_Dizin];
        sınıfıOku(Sınıf_Tanım); if (hata) return -1;
        int fiili_veri = sabit_SMS(Sınıf_Tanım_ad[Sınıf_Tanım]);
        if (!metinler_eşit(fiili_veri, ad_dize, true)) { hata_değer("class name does not match file"); return -1; }
        int ana_değer = Sınıf_Tanım_ana[Sınıf_Tanım];
        if (ana_değer != 0 && !Word_SMS(ana_değer, "java/lang/Object") && !Word_SMS(ana_değer, "java/lang/Thread")) {
            // 한 번 등록한 클래스를 yeniden_denemek_değer 적재하지 않지만 상속 고리는 명시적으로 거부한다.
            int tepeDeğeri = BUL_Sınıf_Tanım(ana_değer);
            if (hata || tepeDeğeri < 0) return -1;
            int okumaİmleci = tepeDeğeri, aşama_BAĞ_DEĞ_SAY = 0;
            while (okumaİmleci >= 0 && aşama_BAĞ_DEĞ_SAY++ < 16) {
                if (okumaİmleci == Sınıf_Tanım) { hata_değer("cyclic inheritance"); return -1; }
                okumaİmleci = ana_Sınıf(okumaİmleci);
            }
            int başlangıçÖtelemesi = Sınıf_yuva_BAĞ_DEĞ_SAY[tepeDeğeri];
            for (int Dosya_Dizin = 0; Dosya_Dizin < yuva_BAĞ_DEĞ_SAY; Dosya_Dizin++) if (yuva_sahip[Dosya_Dizin] == Sınıf_Tanım && (yuva_izinler[Dosya_Dizin] & 8) == 0) yuva_konum[Dosya_Dizin] += başlangıçÖtelemesi;
            Sınıf_yuva_BAĞ_DEĞ_SAY[Sınıf_Tanım] += başlangıçÖtelemesi;
        }
        return Sınıf_Tanım;
    }
    static int ana_Sınıf(int Sınıf_Tanım) {
        int İsim = Sınıf_Tanım_ana[Sınıf_Tanım];
        for (int Loop_Dizin = 0; Loop_Dizin < Sınıf_Tanım_BAĞ_DEĞ_SAY; Loop_Dizin++) if (İsim != 0 && Sınıf_Tanım_ad[Loop_Dizin] != 0 && eşleşenSözcük(Sınıf_Tanım_ad[Loop_Dizin], İsim)) return Loop_Dizin;
        return -1;
    }
    static int BUL_metot(int Sınıf_Tanım, int İsim, int biçim_değer) {
        for (int derinlikDeğeri = 0; Sınıf_Tanım >= 0 && derinlikDeğeri < 16; derinlikDeğeri++, Sınıf_Tanım = ana_Sınıf(Sınıf_Tanım)) {
            for (int Loop_Dizin = 0; Loop_Dizin < metot_BAĞ_DEĞ_SAY; Loop_Dizin++) if (metot_sahip[Loop_Dizin] == Sınıf_Tanım && eşleşenSözcük(metot_ad_SMS[Loop_Dizin], İsim) && eşleşenSözcük(metot_TÜR[Loop_Dizin], biçim_değer)) return Loop_Dizin;
        }
        return -1;
    }
    static int ad_metot(int Sınıf_Tanım, String İsim, String biçim_değer) {
        for (int derinlikDeğeri = 0; Sınıf_Tanım >= 0 && derinlikDeğeri < 16; derinlikDeğeri++, Sınıf_Tanım = ana_Sınıf(Sınıf_Tanım))
            for (int Loop_Dizin = 0; Loop_Dizin < metot_BAĞ_DEĞ_SAY; Loop_Dizin++) if (metot_sahip[Loop_Dizin] == Sınıf_Tanım && Word_SMS(metot_ad_SMS[Loop_Dizin], İsim) && Word_SMS(metot_TÜR[Loop_Dizin], biçim_değer)) return Loop_Dizin;
        return -1;
    }
    static int TÜR_Tip(int İsim) { return dosya[sabitinİlkDeğeri[İsim]] == 'L' || dosya[sabitinİlkDeğeri[İsim]] == '[' ? 2 : 1; }
    static boolean başlat(int Sınıf_Tanım, int komut_Start) {
        if (Sınıf_Tanım < 0 || hata) return false;
        if (Sınıf_Tanım_Durum[Sınıf_Tanım] == 3) { hata_değer("NoClassDefFoundError: initialization failed"); return false; }
        if (Sınıf_Tanım_Durum[Sınıf_Tanım] == 1 && Sınıf_yazışma[Sınıf_Tanım] != geçerli_yazışma) { kare_konum[kare_Dizin] = komut_Start; değişiklik_isteği = true; return false; }
        if (Sınıf_Tanım_Durum[Sınıf_Tanım] != 0) return true;
        int tepeDeğeri = ana_Sınıf(Sınıf_Tanım);
        if (tepeDeğeri >= 0 && !başlat(tepeDeğeri, komut_Start)) return false;
        Sınıf_Tanım_Durum[Sınıf_Tanım] = 1; Sınıf_yazışma[Sınıf_Tanım] = geçerli_yazışma;
        if (sınıfTanımınıBaşlat[Sınıf_Tanım] != 0) {
            kare_konum[kare_Dizin] = komut_Start;
            çağrıYap(sınıfTanımınıBaşlat[Sınıf_Tanım] - 1); if (!hata) çerçeveyiBaşlat[kare_Dizin] = Sınıf_Tanım + 1;
            return false;
        }
        Sınıf_Tanım_Durum[Sınıf_Tanım] = 2; return true;
    }
    static void alanıÇağır(int Dizin, int komut, int çalıştır) {
        if (!çek_sabit(Dizin, 9)) return;
        int sahip_değer = sınıf_adı_SMS(sabitinİlkDeğeri[Dizin]), İsim = Başvuru_ad(sabit_SANİYE_değer[Dizin]), biçim_değer = başvuru_türü(sabit_SANİYE_değer[Dizin]);
        if (Word_SMS(sahip_değer, "java/lang/System") && (Word_SMS(İsim, "out") || Word_SMS(İsim, "err")) && Word_SMS(biçim_değer, "Ljava/io/PrintStream;") && komut == 178) { değerYaz(-1, 2); return; }
        int Sınıf_Tanım = BUL_Sınıf_Tanım(sahip_değer); if (Sınıf_Tanım < 0 || hata) return;
        int aramadaBulunanDeğer = -1;
        for (int okumaİmleci = Sınıf_Tanım, derinlikDeğeri = 0; okumaİmleci >= 0 && derinlikDeğeri < 16 && aramadaBulunanDeğer < 0; derinlikDeğeri++, okumaİmleci = ana_Sınıf(okumaİmleci))
            for (int Dosya_Dizin = 0; Dosya_Dizin < yuva_BAĞ_DEĞ_SAY; Dosya_Dizin++) if (yuva_sahip[Dosya_Dizin] == okumaİmleci && eşleşenSözcük(yuva_ad[Dosya_Dizin], İsim) && eşleşenSözcük(yuva_TÜR[Dosya_Dizin], biçim_değer)) aramadaBulunanDeğer = Dosya_Dizin;
        if (aramadaBulunanDeğer < 0) { hata_değer("NoSuchFieldError"); return; }
        boolean statik_değer = komut == 178 || komut == 179;
        if (statik_değer != ((yuva_izinler[aramadaBulunanDeğer] & 8) != 0)) { hata_değer("field static/instance mismatch"); return; }
        if (statik_değer && !başlat(yuva_sahip[aramadaBulunanDeğer], çalıştır)) return;
        int TÜR_değer = TÜR_Tip(biçim_değer), değer = 0;
        if (komut == 179 || komut == 181) değer = eksi(TÜR_değer);
        if (statik_değer) { if (komut == 178) değerYaz(yuva_veri[aramadaBulunanDeğer], TÜR_değer); else if (!hata) yuva_veri[aramadaBulunanDeğer] = değer; return; }
        int nesne_Başvuru = eksi(2);
        if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return;
        if (yığın_değer[nesne_Başvuru] < 32 || !sınıfıİçerirMi(yığın_değer[nesne_Başvuru] - 32, sahip_değer)) { hata_değer("field receiver type mismatch"); return; }
        int korunanYuva = nesne_Başvuru + 2 + yuva_konum[aramadaBulunanDeğer];
        if (komut == 180) değerYaz(yığın_değer[korunanYuva], TÜR_değer);
        else if (!hata) { yığın_değer[korunanYuva] = değer; yığın_Başvuru[korunanYuva] = TÜR_değer == 2 ? 1 : 0; }
    }
    static boolean sınıfıİçerirMi(int Sınıf_Tanım, int İsim) {
        for (int derinlik = 0; Sınıf_Tanım >= 0 && derinlik < 16; derinlik++, Sınıf_Tanım = ana_Sınıf(Sınıf_Tanım)) {
            if (eşleşenSözcük(Sınıf_Tanım_ad[Sınıf_Tanım], İsim) || (Sınıf_Tanım_ana[Sınıf_Tanım] != 0 && eşleşenSözcük(Sınıf_Tanım_ana[Sınıf_Tanım], İsim))) return true;
            for (int iç_konum = 0; iç_konum < Sınıf_arabirim_BAĞ_DEĞ_SAY[Sınıf_Tanım]; iç_konum++) if (eşleşenSözcük(Sınıf_arabirim[Sınıf_Tanım * 16 + iç_konum], İsim)) return true;
        }
        return false;
    }
    static boolean metinler_eşit(int ilkVeri, int bayt_veri, boolean yol) {
        if (ilkVeri == bayt_veri) return true;
        if (ilkVeri <= 0 || bayt_veri <= 0 || yığın_değer[ilkVeri] != 1 || yığın_değer[bayt_veri] != 1 || yığın_değer[ilkVeri + 1] != yığın_değer[bayt_veri + 1]) return false;
        for (int Loop_Dizin = 0; Loop_Dizin < yığın_değer[ilkVeri + 1]; Loop_Dizin++) {
            int x_koordinatı = yığın_değer[ilkVeri + 2 + Loop_Dizin], Y_koordinat = yığın_değer[bayt_veri + 2 + Loop_Dizin];
            if (yol) { if (x_koordinatı == '.') x_koordinatı = '/'; if (Y_koordinat == '.') Y_koordinat = '/'; }
            if (x_koordinatı != Y_koordinat) return false;
        }
        return true;
    }
    static boolean bilgi_teknolojisi_geçerli_nesne(int nesne_Başvuru) {
        if (nesne_Başvuru == 0) { hata_değer("NullPointerException"); return false; }
        if (nesne_Başvuru < 1 || nesne_Başvuru >= yığın_Bitiş_konum || öbekGenişliği[nesne_Başvuru] < 2 || yığın_değer[nesne_Başvuru] == 0) { hata_değer("invalid object reference"); return false; }
        return true;
    }
    static void korumak_değer(int nesne_Başvuru) {
        if (nesne_Başvuru > 0 && nesne_Başvuru < yığın_Bitiş_konum && öbekGenişliği[nesne_Başvuru] >= 2 && geçiciSayı < geçiciBaşvuru.length) geçiciBaşvuru[geçiciSayı++] = nesne_Başvuru;
    }
    static void şov_değer(int nesne_Başvuru) {
        if (nesne_Başvuru > 0 && nesne_Başvuru < yığın_Bitiş_konum && öbekGenişliği[nesne_Başvuru] >= 2 && yığın_değer[nesne_Başvuru] != 0 && öbekİşareti[nesne_Başvuru] == 0) {
            öbekİşareti[nesne_Başvuru] = 1; ekranınGösterilmesiniBekle[monitör_BAĞ_DEĞ_SAY++] = nesne_Başvuru;
        }
    }
    static void çöpTopla() {
        monitör_BAĞ_DEĞ_SAY = 0; tahsilat_BAĞ_DEĞ_SAY++;
        for (int çek_konum = 1; çek_konum < yığın_Bitiş_konum; çek_konum += öbekGenişliği[çek_konum]) öbekİşareti[çek_konum] = 0;
        for (int Loop_Dizin = 0; Loop_Dizin < dize_Başvuru.length; Loop_Dizin++) şov_değer(dize_Başvuru[Loop_Dizin]);
        for (int Loop_Dizin = 0; Loop_Dizin < yuva_BAĞ_DEĞ_SAY; Loop_Dizin++) if ((yuva_izinler[Loop_Dizin] & 8) != 0 && TÜR_Tip(yuva_TÜR[Loop_Dizin]) == 2) şov_değer(yuva_veri[Loop_Dizin]);
        for (int geçiciVeri = 0; geçiciVeri < yazışma_BAĞ_DEĞ_SAY; geçiciVeri++) {
            şov_değer(yazışma_nesne[geçiciVeri]); şov_değer(yazışma_hedef[geçiciVeri]);
            int tepeKonumu = geçiciVeri == geçerli_yazışma ? kare_Dizin : yazışma_kare[geçiciVeri];
            for (int Dosya_Dizin = geçiciVeri * 32; Dosya_Dizin <= tepeKonumu; Dosya_Dizin++) {
                for (int iç_konum = 0; iç_konum < yöntemYerelDeğişkenleri[kare_metot[Dosya_Dizin]]; iç_konum++) if (yerel_TÜR[Dosya_Dizin * 128 + iç_konum] == 2) şov_değer(yerel_değer[Dosya_Dizin * 128 + iç_konum]);
                for (int iç_konum = 0; iç_konum < kare_Yığın[Dosya_Dizin]; iç_konum++) if (işlenenYığınındakiTürler[Dosya_Dizin * 128 + iç_konum] == 2) şov_değer(işlenenYığınındakiDeğerler[Dosya_Dizin * 128 + iç_konum]);
            }
        }
        for (int Loop_Dizin = 0; Loop_Dizin < ekranBaşvurusu.length; Loop_Dizin++) şov_değer(ekranBaşvurusu[Loop_Dizin]);
        for (int Loop_Dizin = 0; Loop_Dizin < sonrakiSayı; Loop_Dizin++) şov_değer(sonraZamanla[Loop_Dizin]);
        for (int Loop_Dizin = 0; Loop_Dizin < depo_bilgi.length; Loop_Dizin++) şov_değer(depo_bilgi[Loop_Dizin]);
        for (int Loop_Dizin = 0; Loop_Dizin < Sınıf_Tanım_BAĞ_DEĞ_SAY; Loop_Dizin++) şov_değer(Sınıf_kilit[Loop_Dizin]);
        for (int çek_konum = 1; çek_konum < yığın_Bitiş_konum; çek_konum += öbekGenişliği[çek_konum]) if (kilitDerinliği[çek_konum] > 0) şov_değer(çek_konum);
        şov_değer(fırlatılanNesne);
        for (int Loop_Dizin = 0; Loop_Dizin < geçiciSayı; Loop_Dizin++) şov_değer(geçiciBaşvuru[Loop_Dizin]);
        while (monitör_BAĞ_DEĞ_SAY > 0) {
            int nesne_Başvuru = ekranınGösterilmesiniBekle[--monitör_BAĞ_DEĞ_SAY], alan_KOD = yığın_değer[nesne_Başvuru];
            for (int Loop_Dizin = nesne_Başvuru + 2; Loop_Dizin < nesne_Başvuru + öbekGenişliği[nesne_Başvuru]; Loop_Dizin++) if (alan_KOD == 3 || alan_KOD == 4 || yığın_Başvuru[Loop_Dizin] != 0) şov_değer(yığın_değer[Loop_Dizin]);
        }
        for (int çek_konum = 1; çek_konum < yığın_Bitiş_konum; çek_konum += öbekGenişliği[çek_konum]) if (öbekİşareti[çek_konum] == 0) yığın_değer[çek_konum] = 0;
        for (int çek_konum = 1; çek_konum < yığın_Bitiş_konum; çek_konum += öbekGenişliği[çek_konum]) if (yığın_değer[çek_konum] == 0) {
            while (çek_konum + öbekGenişliği[çek_konum] < yığın_Bitiş_konum && yığın_değer[çek_konum + öbekGenişliği[çek_konum]] == 0) { int Sonraki_konum = çek_konum + öbekGenişliği[çek_konum]; öbekGenişliği[çek_konum] += öbekGenişliği[Sonraki_konum]; öbekGenişliği[Sonraki_konum] = 0; }
            if (çek_konum + öbekGenişliği[çek_konum] == yığın_Bitiş_konum) { yığın_Bitiş_konum = çek_konum; break; }
        }
    }
    static int yeniBellek(int Tip_değer, int süre_değer) {
        if (süre_değer < 0) { hata_değer("NegativeArraySizeException"); return 0; }
        if (süre_değer > yığın_değer.length - 3) { hata_değer("object heap exhausted"); return 0; }
        int gerekenSayı = süre_değer + 2, nesne_Başvuru = 0;
        if (gerekenSayı <= yığın_değer.length - yığın_Bitiş_konum) { nesne_Başvuru = yığın_Bitiş_konum; yığın_Bitiş_konum += gerekenSayı; }
        else {
            çöpTopla();
            for (int okumaİmleci = 1; okumaİmleci < yığın_Bitiş_konum; okumaİmleci += öbekGenişliği[okumaİmleci]) if (yığın_değer[okumaİmleci] == 0 && öbekGenişliği[okumaİmleci] >= gerekenSayı) { nesne_Başvuru = okumaİmleci; break; }
            if (nesne_Başvuru != 0) {
                int kalanUzunluk = öbekGenişliği[nesne_Başvuru] - gerekenSayı;
                if (kalanUzunluk >= 2) { öbekGenişliği[nesne_Başvuru + gerekenSayı] = kalanUzunluk; yığın_değer[nesne_Başvuru + gerekenSayı] = 0; }
                else gerekenSayı += kalanUzunluk;
            } else if (gerekenSayı <= yığın_değer.length - yığın_Bitiş_konum) { nesne_Başvuru = yığın_Bitiş_konum; yığın_Bitiş_konum += gerekenSayı; }
        }
        if (nesne_Başvuru == 0) { hata_değer("object heap exhausted"); return 0; }
        for (int Loop_Dizin = 0; Loop_Dizin < gerekenSayı; Loop_Dizin++) { yığın_değer[nesne_Başvuru + Loop_Dizin] = 0; yığın_Başvuru[nesne_Başvuru + Loop_Dizin] = 0; öbekGenişliği[nesne_Başvuru + Loop_Dizin] = 0; }
        dizi_öğesi[nesne_Başvuru] = 0;
        öbekGenişliği[nesne_Başvuru] = gerekenSayı; yığın_değer[nesne_Başvuru] = Tip_değer; yığın_değer[nesne_Başvuru + 1] = süre_değer; korumak_değer(nesne_Başvuru); return nesne_Başvuru;
    }
    static int özel_durum_Sınıf(String ad_sabit) {
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/Throwable")) return 1;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/Exception")) return 2;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/RuntimeException")) return 3;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/ArithmeticException")) return 4;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/NullPointerException")) return 5;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/IndexOutOfBoundsException")) return 6;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/ArrayIndexOutOfBoundsException")) return 7;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/StringIndexOutOfBoundsException")) return 8;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/IllegalArgumentException")) return 9;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/NumberFormatException")) return 10;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/io/IOException")) return 11;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/io/FileNotFoundException")) return 12;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/IllegalStateException")) return 13;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/ClassCastException")) return 14;
        if (JavaAraçları.eşitMetin(ad_sabit, "java/lang/NegativeArraySizeException")) return 15;
        return 0;
    }
    static int özel_durum_sabit(int İsim) {
        for (int Loop_Dizin = 1; Loop_Dizin <= 41; Loop_Dizin++) if (Word_SMS(İsim, özel_durum_ad(Loop_Dizin))) return Loop_Dizin;
        return 0;
    }
    static String özel_durum_ad(int hesap_değer) {
        if (hesap_değer == 40) return "java/lang/InterruptedException";
        if (hesap_değer == 41) return "Türkçe/Öz/BeklemeKesildiİstisnası";
        if (hesap_değer == 39) return "java/net/SocketException";
        if (hesap_değer == 20) return "Türkçe/Öz/özel_durum";
        if (hesap_değer == 21) return "Türkçe/Öz/yürütme_özel_durum";
        if (hesap_değer == 22) return "Türkçe/Öz/G_Ç_özel_durum";
        if (hesap_değer == 23) return "Türkçe/Öz/bekle_ZAMANAŞIMI_özel_durum";
        if (hesap_değer == 24) return "Türkçe/Öz/ADRES_ARA_özel_durum";
        if (hesap_değer == 25) return "Türkçe/Öz/DosyaBulunamadıİstisnası";
        if (hesap_değer == 26) return "Türkçe/Öz/iletişim_özel_durum";
        if (hesap_değer == 27) return "Türkçe/Öz/geçersiz_bağımsız_değişken_özel_durum";
        if (hesap_değer == 28) return "Türkçe/Öz/SayıBiçimiHatası";
        if (hesap_değer == 29) return "Türkçe/Öz/Sınırİstisnası";
        if (hesap_değer == 30) return "Türkçe/Öz/DiziSınırıİstisnası";
        if (hesap_değer == 31) return "Türkçe/Öz/DizgeSınırıİstisnası";
        if (hesap_değer == 32) return "Türkçe/Öz/boş_referans_özel_durum";
        if (hesap_değer == 33) return "Türkçe/Öz/AritmetikİşlemHatası";
        if (hesap_değer == 34) return "Türkçe/Öz/Durum_özel_durum";
        if (hesap_değer == 35) return "Türkçe/Öz/TÜR_Yayın_özel_durum";
        if (hesap_değer == 36) return "Türkçe/Öz/Negatif_DİZİ_boyutlandırmak_hata";
        if (hesap_değer == 37) return "Türkçe/Öz/DİZİ_depo_hata";
        if (hesap_değer == 38) return "Türkçe/Öz/yazışma_Durum_özel_durum";
        if (hesap_değer == 1) return "java/lang/Throwable"; if (hesap_değer == 2) return "java/lang/Exception";
        if (hesap_değer == 3) return "java/lang/RuntimeException"; if (hesap_değer == 4) return "java/lang/ArithmeticException";
        if (hesap_değer == 5) return "java/lang/NullPointerException"; if (hesap_değer == 6) return "java/lang/IndexOutOfBoundsException";
        if (hesap_değer == 7) return "java/lang/ArrayIndexOutOfBoundsException"; if (hesap_değer == 8) return "java/lang/StringIndexOutOfBoundsException";
        if (hesap_değer == 9) return "java/lang/IllegalArgumentException"; if (hesap_değer == 10) return "java/lang/NumberFormatException";
        if (hesap_değer == 11) return "java/io/IOException"; if (hesap_değer == 12) return "java/io/FileNotFoundException";
        if (hesap_değer == 17) return "java/lang/ArrayStoreException";
        if (hesap_değer == 18) return "java/net/UnknownHostException";
        if (hesap_değer == 19) return "java/net/SocketTimeoutException";
        if (hesap_değer == 16) return "java/lang/IllegalThreadStateException";
        if (hesap_değer == 13) return "java/lang/IllegalStateException"; if (hesap_değer == 14) return "java/lang/ClassCastException";
        return "java/lang/NegativeArraySizeException";
    }
    static int özel_durum_ana(int hesap_değer) {
        if (hesap_değer == 40) return 2;
        if (hesap_değer == 41) return 40;
        if (hesap_değer == 39) return 11;
        if (hesap_değer == 1) return 0;
        if (hesap_değer == 2) return 1;
        if (hesap_değer == 3) return 2;
        if (hesap_değer == 4) return 3;
        if (hesap_değer == 5) return 3;
        if (hesap_değer == 6) return 3;
        if (hesap_değer == 7) return 6;
        if (hesap_değer == 8) return 6;
        if (hesap_değer == 9) return 3;
        if (hesap_değer == 10) return 9;
        if (hesap_değer == 11) return 2;
        if (hesap_değer == 12) return 11;
        if (hesap_değer == 13) return 3;
        if (hesap_değer == 14) return 3;
        if (hesap_değer == 15) return 3;
        if (hesap_değer == 16) return 9;
        if (hesap_değer == 17) return 3;
        if (hesap_değer == 18) return 11;
        if (hesap_değer == 19) return 11;
        if (hesap_değer == 20) return 2;
        if (hesap_değer == 21) return 3;
        if (hesap_değer == 22) return 11;
        if (hesap_değer == 23) return 22;
        if (hesap_değer == 24) return 22;
        if (hesap_değer == 25) return 22;
        if (hesap_değer == 26) return 22;
        if (hesap_değer == 27) return 9;
        if (hesap_değer == 28) return 27;
        if (hesap_değer == 29) return 6;
        if (hesap_değer == 30) return 29;
        if (hesap_değer == 31) return 29;
        if (hesap_değer == 32) return 5;
        if (hesap_değer == 33) return 4;
        if (hesap_değer == 34) return 13;
        if (hesap_değer == 35) return 14;
        if (hesap_değer == 36) return 15;
        if (hesap_değer == 37) return 17;
        if (hesap_değer == 38) return 16;
        return 0;
    }
    static boolean istisnaİçerirMi(int gerçek_değer, int aranan) {
        for (int derinlikDeğeri = 0; gerçek_değer != 0 && derinlikDeğeri < 16; derinlikDeğeri++, gerçek_değer = özel_durum_ana(gerçek_değer))
            if (gerçek_değer == aranan) return true;
        return false;
    }
    static void istisnaFırlat(int hesap_değer, String beniOkuBaşvurusu) {
        int nesne_Başvuru = yeniBellek(9, 2); if (hata) return;
        yığın_değer[nesne_Başvuru + 2] = hesap_değer; yığın_değer[nesne_Başvuru + 3] = konak_karakter(beniOkuBaşvurusu); yığın_Başvuru[nesne_Başvuru + 3] = 1;
        fırlatılanNesne = nesne_Başvuru; hata = true;
    }
    static boolean eşleşenNesne(int nesne_Başvuru, int İsim) {
        if (nesne_Başvuru == 0) return true;
        if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return false;
        int alan_KOD = yığın_değer[nesne_Başvuru];
        if (Word_SMS(İsim, "java/lang/Object")) return true;
        if (alan_KOD >= 32) return sınıfıİçerirMi(alan_KOD - 32, İsim);
        if (alan_KOD == 9) { int hedef_ADRES = özel_durum_sabit(İsim); return hedef_ADRES != 0 && istisnaİçerirMi(yığın_değer[nesne_Başvuru + 2], hedef_ADRES); }
        if (alan_KOD == 1) return Word_SMS(İsim, "java/lang/String") || Word_SMS(İsim, "java/lang/CharSequence");
        if (alan_KOD == 4) return Word_SMS(İsim, "java/lang/StringBuilder") || Word_SMS(İsim, "java/lang/CharSequence");
        if (alan_KOD == 10) return Word_SMS(İsim, "java/util/ArrayList") || Word_SMS(İsim, "java/util/List");
        if (alan_KOD == 11) return Word_SMS(İsim, "java/util/HashMap") || Word_SMS(İsim, "java/util/Map");
        if (alan_KOD == 12) return Word_SMS(İsim, "java/lang/Integer") || Word_SMS(İsim, "java/lang/Number");
        if (alan_KOD >= 24 && alan_KOD <= 28 && yığın_değer[nesne_Başvuru + 13] != 0) return koreceEkranSınıfı(İsim) == alan_KOD || Word_SMS(İsim, "Türkçe/Öz/EkranÖgesi");
        if (alan_KOD >= 24 && alan_KOD <= 28) return (koreceEkranSınıfı(İsim) == 0 && ekranSınıfı(İsim) == alan_KOD) || Word_SMS(İsim, "java/awt/Component") || Word_SMS(İsim, "java/awt/Container") || Word_SMS(İsim, "javax/swing/JComponent");
        if (alan_KOD == 29) return Word_SMS(İsim, yığın_değer[nesne_Başvuru + 3] != 0 ? "Türkçe/Öz/Eylem_uyarı" : "java/awt/event/ActionEvent");
        if (alan_KOD == 30) return Word_SMS(İsim, "java/awt/FlowLayout") || Word_SMS(İsim, "java/awt/LayoutManager");
        if (alan_KOD == 17) return Word_SMS(İsim, "java/net/Socket");
        if (alan_KOD == 18) return Word_SMS(İsim, "java/net/ServerSocket");
        if (alan_KOD == 19) return Word_SMS(İsim, yığın_değer[nesne_Başvuru + 3] == 0 ? "java/io/InputStream" : "java/io/OutputStream");
        if (alan_KOD == 14) return Word_SMS(İsim, "java/net/InetAddress");
        if (alan_KOD == 15) return Word_SMS(İsim, "java/net/DatagramSocket");
        if (alan_KOD == 16) return Word_SMS(İsim, "java/net/DatagramPacket");
        if (alan_KOD == 13) return Word_SMS(İsim, yığın_değer[nesne_Başvuru + 3] != 0 ? "Türkçe/Öz/arkaPlanGörevi" : "java/lang/Thread");
        if (alan_KOD == 2) return Word_SMS(İsim, "[I"); if (alan_KOD == 20) return Word_SMS(İsim, "[B"); if (alan_KOD == 21) return Word_SMS(İsim, "[Z");
        if (alan_KOD == 22) return Word_SMS(İsim, "[C"); if (alan_KOD == 23) return Word_SMS(İsim, "[S");
        if (alan_KOD != 3) return false;
        if (Word_SMS(İsim, "[Ljava/lang/Object;")) return true;
        int bileşen = dizi_öğesi[nesne_Başvuru];
        if (bileşen == -1) return Word_SMS(İsim, "[Ljava/lang/String;") || Word_SMS(İsim, "[Ljava/lang/CharSequence;");
        if (bileşen == 0) return false;
        if (diziSınıflarınıKarşılaştır(bileşen, İsim)) return true;
        if ((Word_SMS(bileşen, "java/lang/String") || Word_SMS(bileşen, "java/lang/StringBuilder")) && Word_SMS(İsim, "[Ljava/lang/CharSequence;")) return true;
        for (int Loop_Dizin = 0; Loop_Dizin < Sınıf_Tanım_BAĞ_DEĞ_SAY; Loop_Dizin++) if (eşleşenSözcük(Sınıf_Tanım_ad[Loop_Dizin], bileşen)) {
            for (int kod_noktası = Loop_Dizin, derinlik = 0; kod_noktası >= 0 && derinlik < 16; derinlik++, kod_noktası = ana_Sınıf(kod_noktası)) {
                if (diziSınıflarınıKarşılaştır(Sınıf_Tanım_ana[kod_noktası], İsim)) return true;
                for (int iç_konum = 0; iç_konum < Sınıf_arabirim_BAĞ_DEĞ_SAY[kod_noktası]; iç_konum++) if (diziSınıflarınıKarşılaştır(Sınıf_arabirim[kod_noktası * 16 + iç_konum], İsim)) return true;
            }
        }
        return false;
    }
    static boolean diziSınıflarınıKarşılaştır(int ad_sabit, int tanımlayıcı) {
        int çek_konum = sabitinİlkDeğeri[tanımlayıcı], girdi_BAĞ_DEĞ_SAY = sabit_SANİYE_değer[tanımlayıcı];
        if (ad_sabit == 0 || girdi_BAĞ_DEĞ_SAY < 4 || dosya[çek_konum] != '[' || dosya[çek_konum + 1] != 'L' || dosya[çek_konum + girdi_BAĞ_DEĞ_SAY - 1] != ';' || sabit_SANİYE_değer[ad_sabit] != girdi_BAĞ_DEĞ_SAY - 3) return false;
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY - 3; Loop_Dizin++) if (dosya[sabitinİlkDeğeri[ad_sabit] + Loop_Dizin] != dosya[çek_konum + 2 + Loop_Dizin]) return false;
        return true;
    }
    static void sap_özel_durum() {
        if (fırlatılanNesne == 0) return;
        hata = false;
        while (kare_Dizin >= geçerli_yazışma * 32) {
            int Dosya_Dizin = kare_metot[kare_Dizin], okumaİmleci = çerçeveKomutu[kare_Dizin];
            for (int Loop_Dizin = 0; Loop_Dizin < yakalamaSayısı; Loop_Dizin++) if (yakalamaYöntemi[Loop_Dizin] == Dosya_Dizin && okumaİmleci >= yakalamaBaşlangıcı[Loop_Dizin] && okumaİmleci < yakalamaSonu[Loop_Dizin]
                && (yakalamaSınıfı[Loop_Dizin] == 0 || eşleşenNesne(fırlatılanNesne, yakalamaSınıfı[Loop_Dizin]))) {
                kare_konum[kare_Dizin] = yakalamaKonumu[Loop_Dizin]; kare_Yığın[kare_Dizin] = 0; değerYaz(fırlatılanNesne, 2); fırlatılanNesne = 0; return;
            }
            if (çerçeveyiBaşlat[kare_Dizin] != 0) Sınıf_Tanım_Durum[çerçeveyiBaşlat[kare_Dizin] - 1] = 3;
            if (kare_kilit[kare_Dizin] != 0) { sürüm_kilit(kare_kilit[kare_Dizin]); kare_kilit[kare_Dizin] = 0; }
            kare_Dizin--;
        }
        kullanıcı_alanı.Yazma("Uncaught ");
        if (yığın_değer[fırlatılanNesne] == 9) { kullanıcı_alanı.Yazma(özel_durum_ad(yığın_değer[fırlatılanNesne + 2])); kullanıcı_alanı.Yazma(": "); yazma_SMS(yığın_değer[fırlatılanNesne + 3]); }
        else kullanıcı_alanı.Yazma("user exception");
        kullanıcı_alanı.yazma_karakter_değer(10); fırlatılanNesne = 0; hata = true;
    }
    // 이 JVM의 işlenen_Yığın 항목은 geçerli_öğe category-1(int/reference)만 허용한다.
    static void yığınKomutu(int komut_KOD) {
        int ilkVeri = eksi(0), ilkBiçim = dönüş_türü;
        if (komut_KOD == 87) return;
        if (komut_KOD == 89) { değerYaz(ilkVeri, ilkBiçim); değerYaz(ilkVeri, ilkBiçim); return; }
        int bayt_veri = eksi(0), SANİYE_biçim = dönüş_türü;
        if (komut_KOD == 88) return;
        if (komut_KOD == 90) { değerYaz(ilkVeri, ilkBiçim); değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim); return; }
        if (komut_KOD == 92) { değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim); değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim); return; }
        if (komut_KOD == 95) { değerYaz(ilkVeri, ilkBiçim); değerYaz(bayt_veri, SANİYE_biçim); return; }
        int kod_noktası = eksi(0), üçüncüBiçim = dönüş_türü;
        if (komut_KOD == 91) { değerYaz(ilkVeri, ilkBiçim); değerYaz(kod_noktası, üçüncüBiçim); değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim); return; }
        if (komut_KOD == 93) { değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim); değerYaz(kod_noktası, üçüncüBiçim); değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim); return; }
        int sondakiDeğer = eksi(0), dördüncüBiçim = dönüş_türü;
        değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim); değerYaz(sondakiDeğer, dördüncüBiçim); değerYaz(kod_noktası, üçüncüBiçim); değerYaz(bayt_veri, SANİYE_biçim); değerYaz(ilkVeri, ilkBiçim);
    }
    static void yeniNesne(int ad_sabit, int başlangıçNoktası) {
        int alan_KOD = 0, geçerli_süre = 0, özel_durum_Başvuru = özel_durum_sabit(ad_sabit);
        if (Word_SMS(ad_sabit, "java/lang/StringBuilder")) { alan_KOD = 4; geçerli_süre = 1; }
        if (Word_SMS(ad_sabit, "java/io/FileInputStream")) { alan_KOD = 5; geçerli_süre = 2; }
        if (Word_SMS(ad_sabit, "java/io/FileOutputStream")) { alan_KOD = 6; geçerli_süre = 2; }
        if (özel_durum_Başvuru != 0) { alan_KOD = 9; geçerli_süre = 2; }
        if (Word_SMS(ad_sabit, "java/util/ArrayList")) { alan_KOD = 10; geçerli_süre = 2; }
        if (Word_SMS(ad_sabit, "java/util/HashMap")) { alan_KOD = 11; geçerli_süre = 2; }
        if (Word_SMS(ad_sabit, "java/lang/Integer")) { alan_KOD = 12; geçerli_süre = 1; }
        if (Word_SMS(ad_sabit, "java/net/Socket")) { alan_KOD = 17; geçerli_süre = 5; }
        if (Word_SMS(ad_sabit, "java/net/ServerSocket")) { alan_KOD = 18; geçerli_süre = 5; }
        if (Word_SMS(ad_sabit, "java/net/DatagramSocket")) { alan_KOD = 15; geçerli_süre = 3; }
        if (Word_SMS(ad_sabit, "java/net/DatagramPacket")) { alan_KOD = 16; geçerli_süre = 4; }
        if (Word_SMS(ad_sabit, "java/lang/Thread") || Word_SMS(ad_sabit, "Türkçe/Öz/arkaPlanGörevi")) { alan_KOD = 13; geçerli_süre = 2; }
        if (Word_SMS(ad_sabit, "java/lang/Object")) { alan_KOD = 8; }
        if (alan_KOD == 0 && ekranSınıfı(ad_sabit) != 0) { alan_KOD = ekranSınıfı(ad_sabit); geçerli_süre = 12; }
        if (alan_KOD == 0) {
            int kod_noktası = BUL_Sınıf_Tanım(ad_sabit); if (kod_noktası < 0 || hata || !başlat(kod_noktası, başlangıçNoktası)) return;
            alan_KOD = 32 + kod_noktası; geçerli_süre = Sınıf_yuva_BAĞ_DEĞ_SAY[kod_noktası];
        }
        int nesne_Başvuru = ayırmak_Depolama(alan_KOD, geçerli_süre); if (hata) return;
        if (alan_KOD == 13 && Word_SMS(ad_sabit, "Türkçe/Öz/arkaPlanGörevi")) yığın_değer[nesne_Başvuru + 3] = 1;
        if (alan_KOD >= 24 && alan_KOD <= 28 && koreceEkranSınıfı(ad_sabit) != 0) yığın_değer[nesne_Başvuru + 13] = 1;
        if (alan_KOD == 5 || alan_KOD == 6 || alan_KOD == 15 || alan_KOD == 17 || alan_KOD == 18) yığın_değer[nesne_Başvuru + 2] = -1;
        if (alan_KOD == 9) yığın_değer[nesne_Başvuru + 2] = özel_durum_Başvuru;
        değerYaz(nesne_Başvuru, 2);
    }
    static boolean değerlerEşitMi(int ilkVeri, int bayt_veri) {
        if (ilkVeri == bayt_veri) return true;
        if (ilkVeri == 0 || bayt_veri == 0 || ilkVeri < 0 || bayt_veri < 0 || ilkVeri >= yığın_Bitiş_konum || bayt_veri >= yığın_Bitiş_konum) return false;
        if (yığın_değer[ilkVeri] == 1 && yığın_değer[bayt_veri] == 1) return metinler_eşit(ilkVeri, bayt_veri, false);
        return yığın_değer[ilkVeri] == 12 && yığın_değer[bayt_veri] == 12 && yığın_değer[ilkVeri + 2] == yığın_değer[bayt_veri + 2];
    }
    static int SMS_parça(int nesne_Başvuru, int Start_konum, int Bitiş_konum) {
        if (!nesne_değer(nesne_Başvuru, 1)) return 0;
        if (Start_konum < 0 || Bitiş_konum < Start_konum || Bitiş_konum > yığın_değer[nesne_Başvuru + 1]) { hata_değer("StringIndexOutOfBoundsException"); return 0; }
        int dönenDeğer = ayırmak_Depolama(1, Bitiş_konum - Start_konum); if (hata) return 0;
        for (int Loop_Dizin = Start_konum; Loop_Dizin < Bitiş_konum; Loop_Dizin++) yığın_değer[dönenDeğer + 2 + Loop_Dizin - Start_konum] = yığın_değer[nesne_Başvuru + 2 + Loop_Dizin];
        return dönenDeğer;
    }
    static int Katıl_SMS(int ilkVeri, int bayt_veri) {
        if (!nesne_değer(ilkVeri, 1) || !nesne_değer(bayt_veri, 1)) return 0;
        int girdi_BAĞ_DEĞ_SAY = yığın_değer[ilkVeri + 1], metot_Dizin = yığın_değer[bayt_veri + 1], dönenDeğer = ayırmak_Depolama(1, girdi_BAĞ_DEĞ_SAY + metot_Dizin); if (hata) return 0;
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) yığın_değer[dönenDeğer + 2 + Loop_Dizin] = yığın_değer[ilkVeri + 2 + Loop_Dizin];
        for (int Loop_Dizin = 0; Loop_Dizin < metot_Dizin; Loop_Dizin++) yığın_değer[dönenDeğer + 2 + girdi_BAĞ_DEĞ_SAY + Loop_Dizin] = yığın_değer[bayt_veri + 2 + Loop_Dizin];
        return dönenDeğer;
    }
    static boolean varsayılanıÇağır(int sahip, int ad_sabit, int tanımlayıcı_sabit, int komut_KOD) {
        if (Word_SMS(sahip, "Türkçe/Öz/Argümanlar") && komut_KOD == 184) {
            if (Word_SMS(ad_sabit, "öğe_BAĞ_DEĞ_SAY") && Word_SMS(tanımlayıcı_sabit, "()I")) { değerYaz(kullanıcı_alanı.argümanAdedi() - 1, 1); return true; }
            if (Word_SMS(ad_sabit, "metin") && Word_SMS(tanımlayıcı_sabit, "(I)Ljava/lang/String;")) {
                int sıraDizini = eksi(1);
                if (sıraDizini < 0 || sıraDizini >= kullanıcı_alanı.argümanAdedi() - 1) istisnaFırlat(29, "yürütmek_komut bağımsız_değişkenler 범위를 벗어났습니다");
                else değerYaz(konak_karakter(kullanıcı_alanı.bağımsız_değişkenler(sıraDizini + 1)), 2);
                return true;
            }
            hata_değer("지원하지 않는 Türkçe yürütmek_komut bağımsız_değişkenler çağrıYap"); return true;
        }
        if (Word_SMS(sahip, "Türkçe/Öz/arkaPlanGörevi")) { işlem_yazışma(ad_sabit, tanımlayıcı_sabit, komut_KOD, true); return true; }
        if (koreceEkranınSahibi(sahip)) { koreceEkranıÇağır(sahip, ad_sabit, tanımlayıcı_sabit, komut_KOD); return true; }
        if (ekranSahibi(sahip)) { ekranıÇağır(sahip, ad_sabit, tanımlayıcı_sabit, komut_KOD); return true; }
        if (Word_SMS(sahip, "java/net/Socket") || Word_SMS(sahip, "java/net/ServerSocket") || Word_SMS(sahip, "java/io/InputStream") || Word_SMS(sahip, "java/io/OutputStream")) { akışıÇağır(sahip, ad_sabit, tanımlayıcı_sabit, komut_KOD); return true; }
        if (Word_SMS(sahip, "Türkçe/Öz/çekirdek_değer") && komut_KOD == 184) {
            if (Word_SMS(ad_sabit, "ekranGenişliği") && Word_SMS(tanımlayıcı_sabit, "()I")) { değerYaz(kullanıcı_alanı.ekranGenişliği(), 1); return true; }
            if (Word_SMS(ad_sabit, "ekranYüksekliği") && Word_SMS(tanımlayıcı_sabit, "()I")) { değerYaz(kullanıcı_alanı.ekranYüksekliği(), 1); return true; }
            if (Word_SMS(ad_sabit, "milisaniye") && Word_SMS(tanımlayıcı_sabit, "()I")) { değerYaz(kullanıcı_alanı.milisaniye(), 1); return true; }
            if (Word_SMS(ad_sabit, "görüntüyüBekle") && Word_SMS(tanımlayıcı_sabit, "()I")) { değerYaz(kullanıcı_alanı.görüntüyüBekle(), 1); return true; }
            if (Word_SMS(ad_sabit, "dikdörtgen") && Word_SMS(tanımlayıcı_sabit, "(IIIII)I")) { int pikselRengi = eksi(1), boyu = eksi(1), genişliği = eksi(1), Y_koordinat = eksi(1), x_koordinatı = eksi(1); değerYaz(kullanıcı_alanı.dikdörtgen(x_koordinatı, Y_koordinat, genişliği, boyu, pikselRengi), 1); return true; }
        }
        if (Word_SMS(sahip, "java/net/InetAddress") || Word_SMS(sahip, "java/net/DatagramPacket") || Word_SMS(sahip, "java/net/DatagramSocket")) { ağıÇağır(sahip, ad_sabit, tanımlayıcı_sabit, komut_KOD); return true; }
        if (Word_SMS(sahip, "java/lang/Thread")) { işParçacığınıÇağır(ad_sabit, tanımlayıcı_sabit, komut_KOD); return true; }
        if (Word_SMS(sahip, "java/lang/Object")) {
            if (Word_SMS(ad_sabit, "<init>") && Word_SMS(tanımlayıcı_sabit, "()V") && komut_KOD == 183) { bilgi_teknolojisi_geçerli_nesne(eksi(2)); return true; }
            if (Word_SMS(ad_sabit, "equals") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Object;)Z")) { int bayt_veri = eksi(2), ilkVeri = eksi(2); if (bilgi_teknolojisi_geçerli_nesne(ilkVeri)) değerYaz(ilkVeri == bayt_veri ? 1 : 0, 1); return true; }
        }
        if (özel_durum_sabit(sahip) != 0) {
            if (Word_SMS(ad_sabit, "<init>") && komut_KOD == 183 && (Word_SMS(tanımlayıcı_sabit, "()V") || Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;)V"))) {
                int istem = Word_SMS(tanımlayıcı_sabit, "()V") ? 0 : eksi(2), nesne_Başvuru = eksi(2);
                if (nesne_değer(nesne_Başvuru, 9)) { yığın_değer[nesne_Başvuru + 3] = istem; yığın_Başvuru[nesne_Başvuru + 3] = 1; } return true;
            }
            if ((Word_SMS(ad_sabit, "getMessage") || Word_SMS(ad_sabit, "Açıklama")) && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/String;")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, 9)) değerYaz(yığın_değer[nesne_Başvuru + 3], 2); return true; }
        }
        if (Word_SMS(sahip, "java/lang/String")) {
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "getBytes") && (Word_SMS(tanımlayıcı_sabit, "()[B") || Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;)[B"))) {
                int kodlama_ad = Word_SMS(tanımlayıcı_sabit, "()[B") ? 0 : eksi(2), nesne_Başvuru = eksi(2);
                if (!nesne_değer(nesne_Başvuru, 1)) return true;
                if (kodlama_ad != 0 && !metinler_eşit(kodlama_ad, konak_karakter("UTF-8"), false) && !metinler_eşit(kodlama_ad, konak_karakter("UTF8"), false) && !metinler_eşit(kodlama_ad, konak_karakter("utf-8"), false)) { istisnaFırlat(11, "only UTF-8 encoding is supported"); return true; }
                int girdi_BAĞ_DEĞ_SAY = yığın_değer[nesne_Başvuru + 1], dönenDeğer = ayırmak_Depolama(20, girdi_BAĞ_DEĞ_SAY * 3), kullanımSayısı = 0; if (hata) return true;
                for (int iç_konum = 0; iç_konum < girdi_BAĞ_DEĞ_SAY; iç_konum++) {
                    int kod_noktası = yığın_değer[nesne_Başvuru + 2 + iç_konum];
                    if (kod_noktası >= 0xd800 && kod_noktası <= 0xdbff && iç_konum + 1 < girdi_BAĞ_DEĞ_SAY && yığın_değer[nesne_Başvuru + 3 + iç_konum] >= 0xdc00 && yığın_değer[nesne_Başvuru + 3 + iç_konum] <= 0xdfff) kod_noktası = 0x10000 + ((kod_noktası - 0xd800) << 10) + yığın_değer[nesne_Başvuru + 2 + ++iç_konum] - 0xdc00;
                    else if (kod_noktası >= 0xd800 && kod_noktası <= 0xdfff) kod_noktası = '?';
                    if (kod_noktası < 128) yığın_değer[dönenDeğer + 2 + kullanımSayısı++] = kod_noktası;
                    else { int bayt_BAĞ_DEĞ_SAY = kod_noktası < 2048 ? 2 : kod_noktası < 65536 ? 3 : 4; yığın_değer[dönenDeğer + 2 + kullanımSayısı++] = (byte)((bayt_BAĞ_DEĞ_SAY == 2 ? 192 : bayt_BAĞ_DEĞ_SAY == 3 ? 224 : 240) | kod_noktası >> (6 * (bayt_BAĞ_DEĞ_SAY - 1))); for (int Karşılaştırma_konum = bayt_BAĞ_DEĞ_SAY - 1; Karşılaştırma_konum > 0; Karşılaştırma_konum--) yığın_değer[dönenDeğer + 2 + kullanımSayısı++] = (byte)(128 | kod_noktası >> (6 * (Karşılaştırma_konum - 1)) & 63); }
                }
                yığın_değer[dönenDeğer + 1] = kullanımSayısı; değerYaz(dönenDeğer, 2); return true;
            }
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "valueOf") && Word_SMS(tanımlayıcı_sabit, "(I)Ljava/lang/String;")) { değerYaz(rakam_karakter(eksi(1)), 2); return true; }
            if (komut_KOD != 182) return false;
            if (Word_SMS(ad_sabit, "equals") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Object;)Z")) { int bayt_veri = eksi(2), ilkVeri = eksi(2); if (nesne_değer(ilkVeri, 1)) değerYaz(metinler_eşit(ilkVeri, bayt_veri, false) ? 1 : 0, 1); return true; }
            if (Word_SMS(ad_sabit, "isEmpty") && Word_SMS(tanımlayıcı_sabit, "()Z")) { int ilkVeri = eksi(2); if (nesne_değer(ilkVeri, 1)) değerYaz(yığın_değer[ilkVeri + 1] == 0 ? 1 : 0, 1); return true; }
            if (Word_SMS(ad_sabit, "substring") && (Word_SMS(tanımlayıcı_sabit, "(I)Ljava/lang/String;") || Word_SMS(tanımlayıcı_sabit, "(II)Ljava/lang/String;"))) {
                boolean SANİYE_değer = Word_SMS(tanımlayıcı_sabit, "(II)Ljava/lang/String;"); int Bitiş_konum = SANİYE_değer ? eksi(1) : 0, başlangıçNoktası = eksi(1), ilkVeri = eksi(2);
                if (nesne_değer(ilkVeri, 1)) değerYaz(SMS_parça(ilkVeri, başlangıçNoktası, SANİYE_değer ? Bitiş_konum : yığın_değer[ilkVeri + 1]), 2); return true;
            }
            if (Word_SMS(ad_sabit, "concat") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;)Ljava/lang/String;")) { int bayt_veri = eksi(2), ilkVeri = eksi(2); değerYaz(Katıl_SMS(ilkVeri, bayt_veri), 2); return true; }
            if (Word_SMS(ad_sabit, "hashCode") && Word_SMS(tanımlayıcı_sabit, "()I")) { int ilkVeri = eksi(2), özet_değer_bb8f435c = 0; if (nesne_değer(ilkVeri, 1)) { for (int Loop_Dizin = 0; Loop_Dizin < yığın_değer[ilkVeri + 1]; Loop_Dizin++) özet_değer_bb8f435c = özet_değer_bb8f435c * 31 + yığın_değer[ilkVeri + 2 + Loop_Dizin]; değerYaz(özet_değer_bb8f435c, 1); } return true; }
            if (Word_SMS(ad_sabit, "toString") && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/String;")) { int ilkVeri = eksi(2); if (nesne_değer(ilkVeri, 1)) değerYaz(ilkVeri, 2); return true; }
        }
        if (Word_SMS(sahip, "java/lang/Integer")) {
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "valueOf") && Word_SMS(tanımlayıcı_sabit, "(I)Ljava/lang/Integer;")) { int veri_değer = eksi(1), nesne_Başvuru = veri_değer >= -128 && veri_değer <= 127 ? depo_bilgi[veri_değer + 128] : 0; if (nesne_Başvuru == 0) { nesne_Başvuru = ayırmak_Depolama(12, 1); if (!hata) { yığın_değer[nesne_Başvuru + 2] = veri_değer; if (veri_değer >= -128 && veri_değer <= 127) depo_bilgi[veri_değer + 128] = nesne_Başvuru; } } değerYaz(nesne_Başvuru, 2); return true; }
            if (komut_KOD == 183 && Word_SMS(ad_sabit, "<init>") && Word_SMS(tanımlayıcı_sabit, "(I)V")) { int veri_değer = eksi(1), nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, 12)) yığın_değer[nesne_Başvuru + 2] = veri_değer; return true; }
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "intValue") && Word_SMS(tanımlayıcı_sabit, "()I")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, 12)) değerYaz(yığın_değer[nesne_Başvuru + 2], 1); return true; }
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "toString") && Word_SMS(tanımlayıcı_sabit, "(I)Ljava/lang/String;")) { değerYaz(rakam_karakter(eksi(1)), 2); return true; }
        }
        if (Word_SMS(sahip, "java/lang/Math") && komut_KOD == 184) {
            if (Word_SMS(ad_sabit, "abs") && Word_SMS(tanımlayıcı_sabit, "(I)I")) { int okunanDeğer = eksi(1); değerYaz(okunanDeğer < 0 ? -okunanDeğer : okunanDeğer, 1); return true; }
            if ((Word_SMS(ad_sabit, "min") || Word_SMS(ad_sabit, "max")) && Word_SMS(tanımlayıcı_sabit, "(II)I")) { int bayt_veri = eksi(1), ilkVeri = eksi(1); değerYaz(Word_SMS(ad_sabit, "min") ? (ilkVeri < bayt_veri ? ilkVeri : bayt_veri) : (ilkVeri > bayt_veri ? ilkVeri : bayt_veri), 1); return true; }
        }
        if (Word_SMS(sahip, "java/lang/System") && komut_KOD == 184) {
            if (Word_SMS(ad_sabit, "gc") && Word_SMS(tanımlayıcı_sabit, "()V")) { çöpTopla(); return true; }
            if (Word_SMS(ad_sabit, "arraycopy") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Object;ILjava/lang/Object;II)V")) {
                int girdi_BAĞ_DEĞ_SAY = eksi(1), hedef_değer_Dizin = eksi(1), bayt_veri = eksi(2), Start_konum = eksi(1), ilkVeri = eksi(2);
                if (bilgi_teknolojisi_geçerli_nesne(ilkVeri) && bilgi_teknolojisi_geçerli_nesne(bayt_veri)) {
                    int alan_KOD = yığın_değer[ilkVeri];
                    if (yığın_değer[bayt_veri] != alan_KOD || (alan_KOD != 2 && alan_KOD != 3 && (alan_KOD < 20 || alan_KOD > 23))) hata_değer("arraycopy type mismatch");
                    else if (girdi_BAĞ_DEĞ_SAY < 0 || Start_konum < 0 || hedef_değer_Dizin < 0 || Start_konum > yığın_değer[ilkVeri + 1] - girdi_BAĞ_DEĞ_SAY || hedef_değer_Dizin > yığın_değer[bayt_veri + 1] - girdi_BAĞ_DEĞ_SAY) hata_değer("ArrayIndexOutOfBoundsException");
                    else if (ilkVeri == bayt_veri && hedef_değer_Dizin > Start_konum) { for (int Loop_Dizin = girdi_BAĞ_DEĞ_SAY - 1; Loop_Dizin >= 0; Loop_Dizin--) yığın_değer[bayt_veri + 2 + hedef_değer_Dizin + Loop_Dizin] = yığın_değer[ilkVeri + 2 + Start_konum + Loop_Dizin]; }
                    else { for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY && !hata; Loop_Dizin++) { int veri_değer = yığın_değer[ilkVeri + 2 + Start_konum + Loop_Dizin]; if (alan_KOD != 3 || diziyeYazılabilirMi(bayt_veri, veri_değer)) yığın_değer[bayt_veri + 2 + hedef_değer_Dizin + Loop_Dizin] = veri_değer; } }
                }
                return true;
            }
        }
        if (Word_SMS(sahip, "java/util/ArrayList") || Word_SMS(sahip, "java/util/List") || Word_SMS(sahip, "java/util/HashMap") || Word_SMS(sahip, "java/util/Map")) {
            koleksiyonuÇağır(sahip, ad_sabit, tanımlayıcı_sabit, komut_KOD); return true;
        }
        return false;
    }
    static void koleksiyonuGenişlet(int nesne_Başvuru, int gerekenSayı) {
        int Önceki_değer = yığın_değer[nesne_Başvuru + 2], kapasite_veri = Önceki_değer == 0 ? 0 : yığın_değer[Önceki_değer + 1];
        if (kapasite_veri >= gerekenSayı) return;
        int Sonraki_konum = kapasite_veri < 8 ? 8 : kapasite_veri * 2; if (Sonraki_konum < gerekenSayı) Sonraki_konum = gerekenSayı;
        int veri_DİZİ = ayırmak_Depolama(3, Sonraki_konum); if (hata) return;
        for (int Loop_Dizin = 0; Loop_Dizin < kapasite_veri; Loop_Dizin++) yığın_değer[veri_DİZİ + 2 + Loop_Dizin] = yığın_değer[Önceki_değer + 2 + Loop_Dizin];
        yığın_değer[nesne_Başvuru + 2] = veri_DİZİ; yığın_Başvuru[nesne_Başvuru + 2] = 1;
    }
    static void koleksiyonuÇağır(int sahip, int ad_sabit, int tanımlayıcı_sabit, int komut_KOD) {
        boolean eşlenenBaşvuru = Word_SMS(sahip, "java/util/HashMap") || Word_SMS(sahip, "java/util/Map"); int alan_KOD = eşlenenBaşvuru ? 11 : 10;
        if (Word_SMS(ad_sabit, "<init>") && komut_KOD == 183 && Word_SMS(tanımlayıcı_sabit, "()V")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, alan_KOD)) koleksiyonuGenişlet(nesne_Başvuru, 8); return; }
        if (komut_KOD != 182 && komut_KOD != 185) { hata_değer("invalid collection invocation"); return; }
        if (Word_SMS(ad_sabit, "size") && Word_SMS(tanımlayıcı_sabit, "()I") || Word_SMS(ad_sabit, "isEmpty") && Word_SMS(tanımlayıcı_sabit, "()Z")) {
            int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, alan_KOD)) değerYaz(Word_SMS(ad_sabit, "size") ? yığın_değer[nesne_Başvuru + 3] : yığın_değer[nesne_Başvuru + 3] == 0 ? 1 : 0, 1); return;
        }
        if (Word_SMS(ad_sabit, "clear") && Word_SMS(tanımlayıcı_sabit, "()V")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, alan_KOD)) { int veri_DİZİ = yığın_değer[nesne_Başvuru + 2]; for (int Loop_Dizin = 0; Loop_Dizin < yığın_değer[veri_DİZİ + 1]; Loop_Dizin++) yığın_değer[veri_DİZİ + 2 + Loop_Dizin] = 0; yığın_değer[nesne_Başvuru + 3] = 0; } return; }
        if (!eşlenenBaşvuru && Word_SMS(ad_sabit, "add") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Object;)Z")) {
            int veri_değer = eksi(2), nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 10)) return;
            int girdi_BAĞ_DEĞ_SAY = yığın_değer[nesne_Başvuru + 3]; koleksiyonuGenişlet(nesne_Başvuru, girdi_BAĞ_DEĞ_SAY + 1); if (!hata) { yığın_değer[yığın_değer[nesne_Başvuru + 2] + 2 + girdi_BAĞ_DEĞ_SAY] = veri_değer; yığın_değer[nesne_Başvuru + 3] = girdi_BAĞ_DEĞ_SAY + 1; değerYaz(1, 1); } return;
        }
        if (!eşlenenBaşvuru && (Word_SMS(ad_sabit, "get") || Word_SMS(ad_sabit, "remove")) && Word_SMS(tanımlayıcı_sabit, "(I)Ljava/lang/Object;") || !eşlenenBaşvuru && Word_SMS(ad_sabit, "set") && Word_SMS(tanımlayıcı_sabit, "(ILjava/lang/Object;)Ljava/lang/Object;")) {
            boolean bilgi_teknolojisi_Atanmış = Word_SMS(ad_sabit, "set"); int veri_değer = bilgi_teknolojisi_Atanmış ? eksi(2) : 0, girdi_konum = eksi(1), nesne_Başvuru = eksi(2);
            if (!nesne_değer(nesne_Başvuru, 10)) return;
            int girdi_BAĞ_DEĞ_SAY = yığın_değer[nesne_Başvuru + 3], veri_DİZİ = yığın_değer[nesne_Başvuru + 2];
            if (girdi_konum < 0 || girdi_konum >= girdi_BAĞ_DEĞ_SAY) { istisnaFırlat(6, "list index"); return; }
            int Önceki_değer = yığın_değer[veri_DİZİ + 2 + girdi_konum];
            if (bilgi_teknolojisi_Atanmış) yığın_değer[veri_DİZİ + 2 + girdi_konum] = veri_değer;
            if (Word_SMS(ad_sabit, "remove")) { for (int Loop_Dizin = girdi_konum + 1; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) yığın_değer[veri_DİZİ + 1 + Loop_Dizin] = yığın_değer[veri_DİZİ + 2 + Loop_Dizin]; yığın_değer[veri_DİZİ + 1 + girdi_BAĞ_DEĞ_SAY] = 0; yığın_değer[nesne_Başvuru + 3] = girdi_BAĞ_DEĞ_SAY - 1; }
            değerYaz(Önceki_değer, 2); return;
        }
        if (eşlenenBaşvuru && (Word_SMS(ad_sabit, "get") || Word_SMS(ad_sabit, "remove")) && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Object;)Ljava/lang/Object;") || eşlenenBaşvuru && Word_SMS(ad_sabit, "put") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;") || eşlenenBaşvuru && Word_SMS(ad_sabit, "containsKey") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Object;)Z")) {
            boolean eklemeMi = Word_SMS(ad_sabit, "put"), kaldırmak = Word_SMS(ad_sabit, "remove");
            int veri_değer = eklemeMi ? eksi(2) : 0, tuş_Başvuru = eksi(2), nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 11)) return;
            int girdi_BAĞ_DEĞ_SAY = yığın_değer[nesne_Başvuru + 3], veri_DİZİ = yığın_değer[nesne_Başvuru + 2], bulunduMu = -1;
            for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) if (değerlerEşitMi(tuş_Başvuru, yığın_değer[veri_DİZİ + 2 + 2 * Loop_Dizin])) { bulunduMu = Loop_Dizin; break; }
            int Önceki_değer = bulunduMu < 0 ? 0 : yığın_değer[veri_DİZİ + 3 + 2 * bulunduMu];
            if (eklemeMi) {
                if (bulunduMu < 0) { koleksiyonuGenişlet(nesne_Başvuru, (girdi_BAĞ_DEĞ_SAY + 1) * 2); veri_DİZİ = yığın_değer[nesne_Başvuru + 2]; bulunduMu = girdi_BAĞ_DEĞ_SAY; if (!hata) yığın_değer[nesne_Başvuru + 3] = girdi_BAĞ_DEĞ_SAY + 1; }
                if (!hata) { yığın_değer[veri_DİZİ + 2 + 2 * bulunduMu] = tuş_Başvuru; yığın_değer[veri_DİZİ + 3 + 2 * bulunduMu] = veri_değer; }
            }
            if (kaldırmak && bulunduMu >= 0) { for (int Loop_Dizin = bulunduMu + 1; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) { yığın_değer[veri_DİZİ + 2 * Loop_Dizin] = yığın_değer[veri_DİZİ + 2 + 2 * Loop_Dizin]; yığın_değer[veri_DİZİ + 1 + 2 * Loop_Dizin] = yığın_değer[veri_DİZİ + 3 + 2 * Loop_Dizin]; } yığın_değer[veri_DİZİ + 2 * girdi_BAĞ_DEĞ_SAY] = 0; yığın_değer[veri_DİZİ + 1 + 2 * girdi_BAĞ_DEĞ_SAY] = 0; yığın_değer[nesne_Başvuru + 3] = girdi_BAĞ_DEĞ_SAY - 1; }
            if (Word_SMS(ad_sabit, "containsKey")) değerYaz(bulunduMu >= 0 ? 1 : 0, 1); else değerYaz(Önceki_değer, 2);
            return;
        }
        hata_değer("unsupported collection method");
    }
    static boolean kilidiAl(int nesne_Başvuru) {
        if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return false;
        if (kilitDerinliği[nesne_Başvuru] != 0 && kilit_sahip[nesne_Başvuru] != geçerli_yazışma + 1) { değişiklik_isteği = true; return false; }
        kilit_sahip[nesne_Başvuru] = geçerli_yazışma + 1; kilitDerinliği[nesne_Başvuru]++; return true;
    }
    static void sürüm_kilit(int nesne_Başvuru) {
        if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return;
        if (kilitDerinliği[nesne_Başvuru] == 0 || kilit_sahip[nesne_Başvuru] != geçerli_yazışma + 1) { istisnaFırlat(13, "monitor not owned"); return; }
        if (--kilitDerinliği[nesne_Başvuru] == 0) kilit_sahip[nesne_Başvuru] = 0;
    }
    static boolean geçiş_yazışma() {
        yazışma_kare[geçerli_yazışma] = kare_Dizin;
        if (kare_Dizin < geçerli_yazışma * 32) yazışma_Durum[geçerli_yazışma] = 3;
        for (int Loop_Dizin = 0; Loop_Dizin < yazışma_BAĞ_DEĞ_SAY; Loop_Dizin++) if (yazışma_Durum[Loop_Dizin] == 2 && yazışma_Durum[işParçacığınıBekle[Loop_Dizin]] == 3) yazışma_Durum[Loop_Dizin] = 1;
        for (int Loop_Dizin = 1; Loop_Dizin <= yazışma_BAĞ_DEĞ_SAY; Loop_Dizin++) {
            int Sonraki_konum = (geçerli_yazışma + Loop_Dizin) % yazışma_BAĞ_DEĞ_SAY;
            if (yazışma_Durum[Sonraki_konum] == 1) { geçerli_yazışma = Sonraki_konum; kare_Dizin = yazışma_kare[Sonraki_konum]; değişiklik_isteği = false; return true; }
        }
        for (int Loop_Dizin = 0; Loop_Dizin < yazışma_BAĞ_DEĞ_SAY; Loop_Dizin++) if (yazışma_Durum[Loop_Dizin] != 3) { hata_değer("thread deadlock"); return false; }
        return false;
    }
    static void işParçacığınıÇağır(int ad_sabit, int tanımlayıcı_sabit, int komut_KOD) { işlem_yazışma(ad_sabit, tanımlayıcı_sabit, komut_KOD, false); }
    static void işlem_yazışma(int ad_sabit, int tanımlayıcı_sabit, int komut_KOD, boolean Türkçe) {
        if (komut_KOD == 184 && Word_SMS(ad_sabit, Türkçe ? "ÖDEME_Görev" : "yield") && Word_SMS(tanımlayıcı_sabit, "()V")) { değişiklik_isteği = true; return; }
        if (komut_KOD == 184 && Word_SMS(ad_sabit, "currentThread") && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/Thread;")) { değerYaz(yazışma_nesne[geçerli_yazışma], 2); return; }
        if (komut_KOD == 183 && Word_SMS(ad_sabit, "<init>") && (Word_SMS(tanımlayıcı_sabit, "()V") || Word_SMS(tanımlayıcı_sabit, Türkçe ? "(LTürkçe/Öz/ÇalıştırılabilirGörev;)V" : "(Ljava/lang/Runnable;)V"))) {
            int hedef_ADRES = Word_SMS(tanımlayıcı_sabit, "()V") ? 0 : eksi(2), nesne_Başvuru = eksi(2);
            if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return;
            if (yığın_değer[nesne_Başvuru] == 13) { yığın_değer[nesne_Başvuru + 2] = hedef_ADRES; yığın_Başvuru[nesne_Başvuru + 2] = 1; }
            else if (hedef_ADRES != 0) hata_değer("Runnable constructor for Thread subclass unsupported");
            return;
        }
        if (komut_KOD == 182 && (Word_SMS(ad_sabit, Türkçe ? "Start_Görev" : "start") || Word_SMS(ad_sabit, Türkçe ? "beklemeyeGeç" : "join")) && Word_SMS(tanımlayıcı_sabit, "()V") || komut_KOD == 182 && Word_SMS(ad_sabit, Türkçe ? "hayattaMı" : "isAlive") && Word_SMS(tanımlayıcı_sabit, "()Z")) {
            int nesne_Başvuru = eksi(2); if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return;
            int hesap_değer = -1; for (int Loop_Dizin = 0; Loop_Dizin < yazışma_BAĞ_DEĞ_SAY; Loop_Dizin++) if (yazışma_nesne[Loop_Dizin] == nesne_Başvuru) hesap_değer = Loop_Dizin;
            if (Word_SMS(ad_sabit, Türkçe ? "hayattaMı" : "isAlive")) { değerYaz(hesap_değer >= 0 && yazışma_Durum[hesap_değer] != 3 ? 1 : 0, 1); return; }
            if (Word_SMS(ad_sabit, Türkçe ? "beklemeyeGeç" : "join")) { if (hesap_değer >= 0 && yazışma_Durum[hesap_değer] != 3) { işParçacığınıBekle[geçerli_yazışma] = hesap_değer; yazışma_Durum[geçerli_yazışma] = 2; değişiklik_isteği = true; } return; }
            if (hesap_değer >= 0) { istisnaFırlat(Türkçe ? 38 : 16, "thread already started"); return; }
            if (yazışma_BAĞ_DEĞ_SAY == 4) { hata_değer("thread limit (4 including main)"); return; }
            int hedef_ADRES = yığın_değer[nesne_Başvuru] == 13 ? yığın_değer[nesne_Başvuru + 2] : nesne_Başvuru;
            int Dosya_Dizin = hedef_ADRES > 0 && yığın_değer[hedef_ADRES] >= 32 ? ad_metot(yığın_değer[hedef_ADRES] - 32, Türkçe ? "Çalıştır" : "run", "()V") : -1;
            if (hedef_ADRES != 0 && Dosya_Dizin < 0) { hata_değer("Runnable.run required"); return; }
            hesap_değer = yazışma_BAĞ_DEĞ_SAY++; yazışma_nesne[hesap_değer] = nesne_Başvuru; yazışma_hedef[hesap_değer] = hedef_ADRES;
            int kare = hesap_değer * 32; yazışma_kare[hesap_değer] = Dosya_Dizin < 0 ? kare - 1 : kare; yazışma_Durum[hesap_değer] = Dosya_Dizin < 0 ? 3 : 1;
            if (Dosya_Dizin >= 0) { kare_metot[kare] = Dosya_Dizin; kare_konum[kare] = metot_Start[Dosya_Dizin]; yerel_değer[kare * 128] = hedef_ADRES; yerel_TÜR[kare * 128] = 2; }
            return;
        }
        hata_değer("unsupported Thread method");
    }
    static int[] geçiciAğDeğeri = new int[514], ADRES_SMS = new int[16];
    static int yerel_ADRES() { return ADRES_nesne(0x7f000001); }
    static int ADRES_nesne(int değer) { int nesne_Başvuru = ayırmak_Depolama(14, 1); if (!hata) yığın_değer[nesne_Başvuru + 2] = değer; return nesne_Başvuru; }
    static int adresiÇöz(int nesne_Başvuru) {
        if (nesne_Başvuru == 0 || metinler_eşit(nesne_Başvuru, konak_karakter("localhost"), false)) return 0x7f000001;
        if (!nesne_değer(nesne_Başvuru, 1)) return 0;
        int veri_değer = 0, toplam_BAĞ_DEĞ_SAY = 0, ADRES_bayt = 0, rakamlar = 0, girdi_BAĞ_DEĞ_SAY = yığın_değer[nesne_Başvuru + 1];
        for (int Loop_Dizin = 0; Loop_Dizin <= girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) {
            int kod_noktası = Loop_Dizin == girdi_BAĞ_DEĞ_SAY ? '.' : yığın_değer[nesne_Başvuru + 2 + Loop_Dizin];
            if (kod_noktası == '.') { if (rakamlar == 0 || toplam_BAĞ_DEĞ_SAY == 4) { istisnaFırlat(18, "numeric IPv4 address required; DNS unavailable"); return 0; } veri_değer = veri_değer << 8 | ADRES_bayt; toplam_BAĞ_DEĞ_SAY++; ADRES_bayt = rakamlar = 0; }
            else { if (kod_noktası < '0' || kod_noktası > '9' || ++rakamlar > 3 || (ADRES_bayt = ADRES_bayt * 10 + kod_noktası - '0') > 255) { istisnaFırlat(18, "numeric IPv4 address required; DNS unavailable"); return 0; } }
        }
        if (toplam_BAĞ_DEĞ_SAY != 4) { istisnaFırlat(18, "invalid IPv4 address"); return 0; } return veri_değer;
    }
    static int ADRES_karakter(int veri_değer) {
        int girdi_BAĞ_DEĞ_SAY = 0;
        for (int kaydırmak = 24; kaydırmak >= 0; kaydırmak -= 8) {
            int ADRES_bayt = veri_değer >>> kaydırmak & 255;
            if (ADRES_bayt >= 100) ADRES_SMS[girdi_BAĞ_DEĞ_SAY++] = '0' + ADRES_bayt / 100;
            if (ADRES_bayt >= 10) ADRES_SMS[girdi_BAĞ_DEĞ_SAY++] = '0' + ADRES_bayt / 10 % 10;
            ADRES_SMS[girdi_BAĞ_DEĞ_SAY++] = '0' + ADRES_bayt % 10; if (kaydırmak != 0) ADRES_SMS[girdi_BAĞ_DEĞ_SAY++] = '.';
        }
        int nesne_Başvuru = ayırmak_Depolama(1, girdi_BAĞ_DEĞ_SAY); if (!hata) for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) yığın_değer[nesne_Başvuru + 2 + Loop_Dizin] = ADRES_SMS[Loop_Dizin]; return nesne_Başvuru;
    }
    static void ağıÇağır(int sahip, int ad_sabit, int tanımlayıcı_sabit, int komut_KOD) {
        if (Word_SMS(sahip, "java/net/InetAddress")) {
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "getLoopbackAddress") && Word_SMS(tanımlayıcı_sabit, "()Ljava/net/InetAddress;")) { değerYaz(yerel_ADRES(), 2); return; }
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "getByName") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;)Ljava/net/InetAddress;")) {
                int veri_değer = adresiÇöz(eksi(2)); if (fırlatılanNesne == 0 && !hata) değerYaz(ADRES_nesne(veri_değer), 2); return;
            }
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "getHostAddress") && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/String;")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, 14)) değerYaz(ADRES_karakter(yığın_değer[nesne_Başvuru + 2]), 2); return; }
        }
        if (Word_SMS(sahip, "java/net/DatagramPacket")) {
            if (komut_KOD == 183 && Word_SMS(ad_sabit, "<init>") && (Word_SMS(tanımlayıcı_sabit, "([BI)V") || Word_SMS(tanımlayıcı_sabit, "([BILjava/net/InetAddress;I)V"))) {
                boolean hedef_değer_Başvuru = Word_SMS(tanımlayıcı_sabit, "([BILjava/net/InetAddress;I)V"); int bağlantı_noktası_numarası = hedef_değer_Başvuru ? eksi(1) : 0, ADRES_Başvuru = hedef_değer_Başvuru ? eksi(2) : 0;
                int girdi_BAĞ_DEĞ_SAY = eksi(1), veri_DİZİ = eksi(2), nesne_Başvuru = eksi(2);
                if (!nesne_değer(nesne_Başvuru, 16) || !nesne_değer(veri_DİZİ, 20)) return;
                if (girdi_BAĞ_DEĞ_SAY < 0 || girdi_BAĞ_DEĞ_SAY > yığın_değer[veri_DİZİ + 1] || bağlantı_noktası_numarası < 0 || bağlantı_noktası_numarası > 65535) { istisnaFırlat(9, "invalid datagram length/port"); return; }
                if (ADRES_Başvuru != 0 && !nesne_değer(ADRES_Başvuru, 14)) return;
                yığın_değer[nesne_Başvuru + 2] = veri_DİZİ; yığın_Başvuru[nesne_Başvuru + 2] = 1; yığın_değer[nesne_Başvuru + 3] = girdi_BAĞ_DEĞ_SAY;
                yığın_değer[nesne_Başvuru + 4] = ADRES_Başvuru; yığın_Başvuru[nesne_Başvuru + 4] = 1; yığın_değer[nesne_Başvuru + 5] = bağlantı_noktası_numarası; return;
            }
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "setLength") && Word_SMS(tanımlayıcı_sabit, "(I)V")) {
                int girdi_BAĞ_DEĞ_SAY = eksi(1), nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 16)) return;
                if (girdi_BAĞ_DEĞ_SAY < 0 || girdi_BAĞ_DEĞ_SAY > yığın_değer[yığın_değer[nesne_Başvuru + 2] + 1]) istisnaFırlat(9, "invalid datagram length"); else yığın_değer[nesne_Başvuru + 3] = girdi_BAĞ_DEĞ_SAY; return;
            }
            if (komut_KOD == 182 && (Word_SMS(ad_sabit, "getData") && Word_SMS(tanımlayıcı_sabit, "()[B") || Word_SMS(ad_sabit, "getLength") && Word_SMS(tanımlayıcı_sabit, "()I") || Word_SMS(ad_sabit, "getAddress") && Word_SMS(tanımlayıcı_sabit, "()Ljava/net/InetAddress;") || Word_SMS(ad_sabit, "getPort") && Word_SMS(tanımlayıcı_sabit, "()I"))) {
                int nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 16)) return;
                int girdi_konum = Word_SMS(ad_sabit, "getData") ? 2 : Word_SMS(ad_sabit, "getLength") ? 3 : Word_SMS(ad_sabit, "getAddress") ? 4 : 5;
                değerYaz(yığın_değer[nesne_Başvuru + girdi_konum], girdi_konum == 2 || girdi_konum == 4 ? 2 : 1); return;
            }
        }
        if (Word_SMS(sahip, "java/net/DatagramSocket")) {
            if (komut_KOD == 183 && Word_SMS(ad_sabit, "<init>") && (Word_SMS(tanımlayıcı_sabit, "()V") || Word_SMS(tanımlayıcı_sabit, "(I)V"))) {
                int bağlantı_noktası_numarası = Word_SMS(tanımlayıcı_sabit, "()V") ? 0 : eksi(1), nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 15)) return;
                if (bağlantı_noktası_numarası < 0 || bağlantı_noktası_numarası > 65535) { istisnaFırlat(9, "invalid port"); return; }
                int açılanDosyaNumarası = kullanıcı_alanı.açık_ağ(bağlantı_noktası_numarası); if (açılanDosyaNumarası < 0) istisnaFırlat(39, "UDP socket/bind failed"); else yığın_değer[nesne_Başvuru + 2] = açılanDosyaNumarası; return;
            }
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "setSoTimeout") && Word_SMS(tanımlayıcı_sabit, "(I)V")) {
                int milisaniyeDeğeri = eksi(1), nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 15)) return;
                if (milisaniyeDeğeri < 0) istisnaFırlat(9, "negative timeout"); else yığın_değer[nesne_Başvuru + 3] = milisaniyeDeğeri; return;
            }
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "getLocalPort") && Word_SMS(tanımlayıcı_sabit, "()I")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, 15)) değerYaz(yığın_değer[nesne_Başvuru + 2] < 0 ? -1 : kullanıcı_alanı.ağ_taşımak(yığın_değer[nesne_Başvuru + 2]), 1); return; }
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "isClosed") && Word_SMS(tanımlayıcı_sabit, "()Z")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, 15)) değerYaz(yığın_değer[nesne_Başvuru + 2] < 0 ? 1 : 0, 1); return; }
            if (komut_KOD == 182 && Word_SMS(ad_sabit, "close") && Word_SMS(tanımlayıcı_sabit, "()V")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, 15) && yığın_değer[nesne_Başvuru + 2] >= 0) { kullanıcı_alanı.Kapat_Dosya_tanımlayıcı(yığın_değer[nesne_Başvuru + 2]); yığın_değer[nesne_Başvuru + 2] = -1; } return; }
            if (komut_KOD == 182 && (Word_SMS(ad_sabit, "send") || Word_SMS(ad_sabit, "receive")) && Word_SMS(tanımlayıcı_sabit, "(Ljava/net/DatagramPacket;)V")) {
                int paket = eksi(2), nesne_Başvuru = eksi(2); if (!nesne_değer(paket, 16) || !nesne_değer(nesne_Başvuru, 15)) return;
                int veri_DİZİ = yığın_değer[paket + 2], geçerli_süre = yığın_değer[paket + 3], açılanDosyaNumarası = yığın_değer[nesne_Başvuru + 2];
                if (açılanDosyaNumarası < 0) { istisnaFırlat(39, "socket closed"); return; }
                if (Word_SMS(ad_sabit, "send")) {
                    if (!nesne_değer(yığın_değer[paket + 4], 14)) return;
                    if (geçerli_süre > 512) { istisnaFırlat(11, "datagram limit (512 bytes)"); return; }
                    for (int Loop_Dizin = 0; Loop_Dizin < geçerli_süre; Loop_Dizin++) geçiciAğDeğeri[Loop_Dizin] = yığın_değer[veri_DİZİ + 2 + Loop_Dizin];
                    if (kullanıcı_alanı.göndermek_ağ(açılanDosyaNumarası, yığın_değer[yığın_değer[paket + 4] + 2], yığın_değer[paket + 5], geçiciAğDeğeri, geçerli_süre) < 0) istisnaFırlat(11, "UDP send failed");
                } else {
                    int girdi_BAĞ_DEĞ_SAY = kullanıcı_alanı.almak_ağ(açılanDosyaNumarası, geçiciAğDeğeri, geçerli_süre > 512 ? 512 : geçerli_süre);
                    if (girdi_BAĞ_DEĞ_SAY == -11) {
                        int geçerli_zaman = kullanıcı_alanı.milisaniye();
                        if (yığın_değer[nesne_Başvuru + 4] == 0) yığın_değer[nesne_Başvuru + 4] = geçerli_zaman + 1;
                        if (yığın_değer[nesne_Başvuru + 3] > 0 && geçerli_zaman - (yığın_değer[nesne_Başvuru + 4] - 1) >= yığın_değer[nesne_Başvuru + 3]) { yığın_değer[nesne_Başvuru + 4] = 0; istisnaFırlat(19, "receive timed out"); return; }
                        değerYaz(nesne_Başvuru, 2); değerYaz(paket, 2); kare_konum[kare_Dizin] = çerçeveKomutu[kare_Dizin]; değişiklik_isteği = true; return;
                    }
                    yığın_değer[nesne_Başvuru + 4] = 0;
                    if (girdi_BAĞ_DEĞ_SAY < 0) { istisnaFırlat(11, "UDP receive failed"); return; }
                    for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) yığın_değer[veri_DİZİ + 2 + Loop_Dizin] = (byte)geçiciAğDeğeri[Loop_Dizin];
                    yığın_değer[paket + 3] = girdi_BAĞ_DEĞ_SAY; yığın_değer[paket + 4] = ADRES_nesne(geçiciAğDeğeri[513]); yığın_Başvuru[paket + 4] = 1; yığın_değer[paket + 5] = geçiciAğDeğeri[512];
                }
                return;
            }
        }
        hata_değer("unsupported java.net method");
    }
    static boolean akışıBekle(int nesne_Başvuru) {
        int geçerli_zaman = kullanıcı_alanı.milisaniye();
        if (yığın_değer[nesne_Başvuru + 5] == 0) yığın_değer[nesne_Başvuru + 5] = geçerli_zaman + 1;
        if (yığın_değer[nesne_Başvuru + 3] > 0 && geçerli_zaman - (yığın_değer[nesne_Başvuru + 5] - 1) >= yığın_değer[nesne_Başvuru + 3]) { yığın_değer[nesne_Başvuru + 5] = 0; istisnaFırlat(19, "stream wait timed out"); return false; }
        kare_konum[kare_Dizin] = çerçeveKomutu[kare_Dizin]; değişiklik_isteği = true; return true;
    }
    static void akışıÇağır(int sahip, int ad_sabit, int tanımlayıcı_sabit, int komut_KOD) {
        boolean almak_sayfa = Word_SMS(sahip, "java/net/ServerSocket"), akış = Word_SMS(sahip, "java/io/InputStream") || Word_SMS(sahip, "java/io/OutputStream");
        if (!akış && komut_KOD == 183 && Word_SMS(ad_sabit, "<init>")) {
            boolean bilgi_teknolojisi_boş_Durum = Word_SMS(tanımlayıcı_sabit, "()V"), adlandırılmış = Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;I)V"), adreslenmiş = Word_SMS(tanımlayıcı_sabit, "(Ljava/net/InetAddress;I)V");
            if (!(bilgi_teknolojisi_boş_Durum || almak_sayfa && Word_SMS(tanımlayıcı_sabit, "(I)V") || !almak_sayfa && (adlandırılmış || adreslenmiş))) { hata_değer("unsupported socket constructor"); return; }
            int bağlantı_noktası_numarası = bilgi_teknolojisi_boş_Durum ? 0 : eksi(1), ADRES_Başvuru = adlandırılmış || adreslenmiş ? eksi(2) : 0, nesne_Başvuru = eksi(2);
            if (!nesne_değer(nesne_Başvuru, almak_sayfa ? 18 : 17)) return;
            if (bağlantı_noktası_numarası < 0 || bağlantı_noktası_numarası > 65535) { istisnaFırlat(9, "invalid port"); return; }
            if (adreslenmiş && !nesne_değer(ADRES_Başvuru, 14)) return;
            int ağ_kimliği = adlandırılmış ? adresiÇöz(ADRES_Başvuru) : adreslenmiş ? yığın_değer[ADRES_Başvuru + 2] : 0x7f000001;
            if (hata || fırlatılanNesne != 0) return;
            int açılanDosyaNumarası = kullanıcı_alanı.akış_denetim(0, 0, 0); if (açılanDosyaNumarası < 0) { istisnaFırlat(39, "socket slots exhausted"); return; }
            int işlenenDeğer = bilgi_teknolojisi_boş_Durum ? 0 : almak_sayfa ? kullanıcı_alanı.akış_denetim(1, açılanDosyaNumarası, bağlantı_noktası_numarası) : kullanıcı_alanı.bağla_akış(açılanDosyaNumarası, ağ_kimliği, bağlantı_noktası_numarası);
            if (işlenenDeğer < 0) { kullanıcı_alanı.Kapat_Dosya_tanımlayıcı(açılanDosyaNumarası); istisnaFırlat(39, "socket bind/connect failed"); return; }
            yığın_değer[nesne_Başvuru + 2] = açılanDosyaNumarası; yığın_değer[nesne_Başvuru + 4] = bağlantı_noktası_numarası; yığın_değer[nesne_Başvuru + 6] = bilgi_teknolojisi_boş_Durum ? 0 : 1; return;
        }
        if (!akış && Word_SMS(ad_sabit, "setSoTimeout") && Word_SMS(tanımlayıcı_sabit, "(I)V")) { int milisaniyeDeğeri = eksi(1), nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, almak_sayfa ? 18 : 17)) return; if (milisaniyeDeğeri < 0) istisnaFırlat(9, "negative timeout"); else yığın_değer[nesne_Başvuru + 3] = milisaniyeDeğeri; return; }
        if (!akış && Word_SMS(ad_sabit, "close") && Word_SMS(tanımlayıcı_sabit, "()V")) { int nesne_Başvuru = eksi(2); if (nesne_değer(nesne_Başvuru, almak_sayfa ? 18 : 17) && yığın_değer[nesne_Başvuru + 2] >= 0) { kullanıcı_alanı.Kapat_Dosya_tanımlayıcı(yığın_değer[nesne_Başvuru + 2]); yığın_değer[nesne_Başvuru + 2] = -1; } return; }
        if (!akış && (Word_SMS(ad_sabit, "getLocalPort") || Word_SMS(ad_sabit, "getPort") || Word_SMS(ad_sabit, "isClosed") || Word_SMS(ad_sabit, "isConnected"))) {
            int nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, almak_sayfa ? 18 : 17)) return;
            değerYaz(Word_SMS(ad_sabit, "isClosed") ? yığın_değer[nesne_Başvuru + 2] < 0 ? 1 : 0 : Word_SMS(ad_sabit, "isConnected") ? yığın_değer[nesne_Başvuru + 6] : Word_SMS(ad_sabit, "getPort") ? yığın_değer[nesne_Başvuru + 4] : yığın_değer[nesne_Başvuru + 2] < 0 ? -1 : kullanıcı_alanı.akış_denetim(4, yığın_değer[nesne_Başvuru + 2], 0), 1); return;
        }
        if (almak_sayfa && Word_SMS(ad_sabit, "accept") && Word_SMS(tanımlayıcı_sabit, "()Ljava/net/Socket;")) {
            int nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 18)) return; int açılanDosyaNumarası = kullanıcı_alanı.akış_denetim(3, yığın_değer[nesne_Başvuru + 2], 0);
            if (açılanDosyaNumarası == -11) { if (akışıBekle(nesne_Başvuru)) değerYaz(nesne_Başvuru, 2); return; }
            yığın_değer[nesne_Başvuru + 5] = 0; if (açılanDosyaNumarası < 0) { istisnaFırlat(11, "accept failed"); return; }
            int dönenDeğer = ayırmak_Depolama(17, 5); if (hata) { kullanıcı_alanı.Kapat_Dosya_tanımlayıcı(açılanDosyaNumarası); return; } yığın_değer[dönenDeğer + 2] = açılanDosyaNumarası; yığın_değer[dönenDeğer + 4] = kullanıcı_alanı.akış_denetim(5, açılanDosyaNumarası, 0); yığın_değer[dönenDeğer + 6] = 1; değerYaz(dönenDeğer, 2); return;
        }
        if (!almak_sayfa && !akış && ((Word_SMS(ad_sabit, "getInputStream") && Word_SMS(tanımlayıcı_sabit, "()Ljava/io/InputStream;")) || (Word_SMS(ad_sabit, "getOutputStream") && Word_SMS(tanımlayıcı_sabit, "()Ljava/io/OutputStream;")))) {
            int nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 17)) return; if (yığın_değer[nesne_Başvuru + 2] < 0 || yığın_değer[nesne_Başvuru + 6] == 0) { istisnaFırlat(39, "socket is not connected"); return; }
            int dönenDeğer = ayırmak_Depolama(19, 4); if (hata) return; yığın_değer[dönenDeğer + 2] = nesne_Başvuru; yığın_Başvuru[dönenDeğer + 2] = 1; yığın_değer[dönenDeğer + 3] = Word_SMS(ad_sabit, "getInputStream") ? 0 : 1; değerYaz(dönenDeğer, 2); return;
        }
        if (akış) {
            boolean okunduMu = Word_SMS(ad_sabit, "read"), bilgi_teknolojisi_yazma_işlem = Word_SMS(ad_sabit, "write"), blok = Word_SMS(tanımlayıcı_sabit, "([B)I") || Word_SMS(tanımlayıcı_sabit, "([B)V"), bilgi_teknolojisi_ALTDİZİ = Word_SMS(tanımlayıcı_sabit, "([BII)I") || Word_SMS(tanımlayıcı_sabit, "([BII)V");
            int girdi_BAĞ_DEĞ_SAY = bilgi_teknolojisi_ALTDİZİ ? eksi(1) : 0, başlangıçÖtelemesi = bilgi_teknolojisi_ALTDİZİ ? eksi(1) : 0, veri_DİZİ = blok || bilgi_teknolojisi_ALTDİZİ ? eksi(2) : 0;
            int veri_değer = bilgi_teknolojisi_yazma_işlem && Word_SMS(tanımlayıcı_sabit, "(I)V") ? eksi(1) : 0, nesne_Başvuru = eksi(2);
            if (!nesne_değer(nesne_Başvuru, 19)) return; int ana_Başvuru = yığın_değer[nesne_Başvuru + 2], açılanDosyaNumarası = yığın_değer[ana_Başvuru + 2];
            if (açılanDosyaNumarası < 0) { istisnaFırlat(11, "stream closed"); return; }
            if (Word_SMS(ad_sabit, "close") && Word_SMS(tanımlayıcı_sabit, "()V")) { kullanıcı_alanı.Kapat_Dosya_tanımlayıcı(açılanDosyaNumarası); yığın_değer[ana_Başvuru + 2] = -1; return; }
            if (Word_SMS(ad_sabit, "flush") && Word_SMS(tanımlayıcı_sabit, "()V")) return;
            if ((!okunduMu && !bilgi_teknolojisi_yazma_işlem) || okunduMu != (yığın_değer[nesne_Başvuru + 3] == 0)) { hata_değer("unsupported stream operation"); return; }
            if (blok || bilgi_teknolojisi_ALTDİZİ) { if (!nesne_değer(veri_DİZİ, 20)) return; if (blok) girdi_BAĞ_DEĞ_SAY = yığın_değer[veri_DİZİ + 1]; if (başlangıçÖtelemesi < 0 || girdi_BAĞ_DEĞ_SAY < 0 || başlangıçÖtelemesi > yığın_değer[veri_DİZİ + 1] - girdi_BAĞ_DEĞ_SAY) { istisnaFırlat(6, "stream array bounds"); return; } }
            else girdi_BAĞ_DEĞ_SAY = 1;
            if (girdi_BAĞ_DEĞ_SAY == 0) { if (okunduMu) değerYaz(0, 1); return; }
            int Bitenler_BAĞ_DEĞ_SAY = bilgi_teknolojisi_yazma_işlem ? yığın_değer[nesne_Başvuru + 4] : 0, işlenenDeğer = 0;
            while (Bitenler_BAĞ_DEĞ_SAY < girdi_BAĞ_DEĞ_SAY) {
                işlenenDeğer = okunduMu ? kullanıcı_alanı.dosyadanTekBaytOku(açılanDosyaNumarası) : kullanıcı_alanı.dosyayaTekBaytYaz(açılanDosyaNumarası, blok || bilgi_teknolojisi_ALTDİZİ ? yığın_değer[veri_DİZİ + 2 + başlangıçÖtelemesi + Bitenler_BAĞ_DEĞ_SAY] : veri_değer);
                if (işlenenDeğer < 0 || okunduMu && işlenenDeğer == 256) break;
                if (okunduMu && (blok || bilgi_teknolojisi_ALTDİZİ)) yığın_değer[veri_DİZİ + 2 + başlangıçÖtelemesi + Bitenler_BAĞ_DEĞ_SAY] = (byte)işlenenDeğer;
                Bitenler_BAĞ_DEĞ_SAY++; if (okunduMu && !(blok || bilgi_teknolojisi_ALTDİZİ)) break;
            }
            if (işlenenDeğer == -11 && (bilgi_teknolojisi_yazma_işlem || Bitenler_BAĞ_DEĞ_SAY == 0)) {
                yığın_değer[nesne_Başvuru + 4] = Bitenler_BAĞ_DEĞ_SAY;
                if (akışıBekle(ana_Başvuru)) { değerYaz(nesne_Başvuru, 2); if (blok || bilgi_teknolojisi_ALTDİZİ) değerYaz(veri_DİZİ, 2); if (bilgi_teknolojisi_ALTDİZİ) { değerYaz(başlangıçÖtelemesi, 1); değerYaz(girdi_BAĞ_DEĞ_SAY, 1); } if (bilgi_teknolojisi_yazma_işlem && !(blok || bilgi_teknolojisi_ALTDİZİ)) değerYaz(veri_değer, 1); } return;
            }
            yığın_değer[nesne_Başvuru + 4] = 0; yığın_değer[ana_Başvuru + 5] = 0;
            if (işlenenDeğer < 0 && işlenenDeğer != -11) { istisnaFırlat(11, "stream I/O failed"); return; }
            if (okunduMu) değerYaz(Bitenler_BAĞ_DEĞ_SAY == 0 && işlenenDeğer == 256 ? -1 : blok || bilgi_teknolojisi_ALTDİZİ ? Bitenler_BAĞ_DEĞ_SAY : işlenenDeğer, 1); return;
        }
        hata_değer("unsupported Socket/ServerSocket method");
    }
    static int[] ekranBaşvurusu = new int[32], geçiciEkranMetni = new int[256], sonraZamanla = new int[8];
    static int sonrakiSayı;
    static int[] sonrakiKoreceDeğer = new int[8];
    static boolean olayİşleniyorMu;
    static int koreceEkranSınıfı(int ad_sabit) {
        if (Word_SMS(ad_sabit, "Türkçe/Öz/Pencere")) return 24;
        if (Word_SMS(ad_sabit, "Türkçe/Öz/Etiket")) return 26;
        if (Word_SMS(ad_sabit, "Türkçe/Öz/düğme")) return 27;
        if (Word_SMS(ad_sabit, "Türkçe/Öz/metin_alanı")) return 28;
        if (Word_SMS(ad_sabit, "Türkçe/Öz/Eylem_uyarı")) return 29;
        return 0;
    }
    static boolean koreceEkranınSahibi(int ad_sabit) {
        return koreceEkranSınıfı(ad_sabit) != 0 || Word_SMS(ad_sabit, "Türkçe/Öz/EkranÖgesi") || Word_SMS(ad_sabit, "Türkçe/Öz/olay_sıra");
    }
    static int ekranSınıfı(int ad_sabit) {
        int KoreceSınıf = koreceEkranSınıfı(ad_sabit); if (KoreceSınıf != 0) return KoreceSınıf;
        if (Word_SMS(ad_sabit, "javax/swing/JFrame")) return 24;
        if (Word_SMS(ad_sabit, "javax/swing/JPanel")) return 25;
        if (Word_SMS(ad_sabit, "javax/swing/JLabel")) return 26;
        if (Word_SMS(ad_sabit, "javax/swing/JButton")) return 27;
        if (Word_SMS(ad_sabit, "javax/swing/JTextField")) return 28;
        if (Word_SMS(ad_sabit, "java/awt/event/ActionEvent")) return 29;
        if (Word_SMS(ad_sabit, "java/awt/FlowLayout")) return 30;
        return 0;
    }
    static boolean ekranSahibi(int ad_sabit) {
        return ekranSınıfı(ad_sabit) != 0 || Word_SMS(ad_sabit, "java/awt/Component") || Word_SMS(ad_sabit, "java/awt/Container") || Word_SMS(ad_sabit, "javax/swing/JComponent") || Word_SMS(ad_sabit, "javax/swing/AbstractButton") || Word_SMS(ad_sabit, "javax/swing/text/JTextComponent") || Word_SMS(ad_sabit, "javax/swing/SwingUtilities");
    }
    static boolean ekranNesnesi(int nesne_Başvuru) { if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return false; if (yığın_değer[nesne_Başvuru] < 24 || yığın_değer[nesne_Başvuru] > 28) { hata_değer("unsupported Swing receiver"); return false; } return true; }
    static void ekranKarakteriniAyarla(int nesne_Başvuru, int SMS_Başvuru) {
        if (SMS_Başvuru != 0 && !nesne_değer(SMS_Başvuru, 1)) return;
        int girdi_BAĞ_DEĞ_SAY = SMS_Başvuru == 0 ? 0 : yığın_değer[SMS_Başvuru + 1]; if (girdi_BAĞ_DEĞ_SAY > 254) { istisnaFırlat(9, "GUI text limit"); return; }
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) geçiciEkranMetni[Loop_Dizin] = yığın_değer[SMS_Başvuru + 2 + Loop_Dizin];
        if (kullanıcı_alanı.ekranMetni(yığın_değer[nesne_Başvuru + 2], geçiciEkranMetni, girdi_BAĞ_DEĞ_SAY) < 0) { istisnaFırlat(9, "GUI text too long/invalid"); return; }
        yığın_değer[nesne_Başvuru + 3] = SMS_Başvuru; yığın_Başvuru[nesne_Başvuru + 3] = 1;
    }
    static int ekranKarakteriniOku(int nesne_Başvuru) {
        int hesap_değer = yığın_değer[nesne_Başvuru + 2], girdi_BAĞ_DEĞ_SAY = kullanıcı_alanı.ekranBağlantısı(8, hesap_değer, 0, 0, 0, 0), kullanımSayısı = 0;
        if (girdi_BAĞ_DEĞ_SAY < 0) { hata_değer("GUI text read failed"); return 0; }
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) { int kodlanmışDeğer = kullanıcı_alanı.ekranBağlantısı(9, hesap_değer, Loop_Dizin, 0, 0, 0); if (kodlanmışDeğer >= 65536) { kodlanmışDeğer -= 65536; geçiciEkranMetni[kullanımSayısı++] = 0xd800 | kodlanmışDeğer >> 10; geçiciEkranMetni[kullanımSayısı++] = 0xdc00 | kodlanmışDeğer & 1023; } else geçiciEkranMetni[kullanımSayısı++] = kodlanmışDeğer; }
        int dönenDeğer = ayırmak_Depolama(1, kullanımSayısı); if (!hata) for (int Loop_Dizin = 0; Loop_Dizin < kullanımSayısı; Loop_Dizin++) yığın_değer[dönenDeğer + 2 + Loop_Dizin] = geçiciEkranMetni[Loop_Dizin]; return dönenDeğer;
    }
    /* Türkçe 객체를 직접 만들고 çekirdek_değer ekran 기능에 연결한다. Swing nesne_değer/어댑터를 만들지 않는다. */
    static void koreceEkranıÇağır(int sahip, int ad_sabit, int tanımlayıcı_sabit, int komut_KOD) {
        if (Word_SMS(sahip, "Türkçe/Öz/olay_sıra")) {
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "sonraÇağır") && Word_SMS(tanımlayıcı_sabit, "(LTürkçe/Öz/ÇalıştırılabilirGörev;)V")) {
                int Görev_Eylem = eksi(2); if (!bilgi_teknolojisi_geçerli_nesne(Görev_Eylem)) return;
                if (sonrakiSayı == 8) { hata_değer("ekran göreviYap 대기열이 가득 찼습니다"); return; }
                sonrakiKoreceDeğer[sonrakiSayı] = 1; sonraZamanla[sonrakiSayı++] = Görev_Eylem; return;
            }
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "olayDağıtılıyorMu") && Word_SMS(tanımlayıcı_sabit, "()Z")) { değerYaz(olayİşleniyorMu ? 1 : 0, 1); return; }
            hata_değer("지원하지 않는 Türkçe ekran 일정 çağrıYap"); return;
        }
        if (Word_SMS(sahip, "Türkçe/Öz/Eylem_uyarı")) {
            int uyarı = eksi(2); if (!nesne_değer(uyarı, 29) || yığın_değer[uyarı + 3] == 0) return;
            if (Word_SMS(ad_sabit, "olay_kaynağı") && Word_SMS(tanımlayıcı_sabit, "()LTürkçe/Öz/EkranÖgesi;")) değerYaz(yığın_değer[uyarı + 2], 2);
            else if (Word_SMS(ad_sabit, "komut_SMS") && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/String;")) değerYaz(ekranKarakteriniOku(yığın_değer[uyarı + 2]), 2);
            else if (Word_SMS(ad_sabit, "Dizin") && Word_SMS(tanımlayıcı_sabit, "()I")) değerYaz(1001, 1);
            else hata_değer("지원하지 않는 Türkçe Eylem uyarı çağrıYap"); return;
        }
        if (komut_KOD == 183 && Word_SMS(ad_sabit, "<init>")) {
            int Tip_değer = koreceEkranSınıfı(sahip), alıcıDeğeri = 0, yatayKonum = 0, Dikey_konum = 0, genişlikAralığı = 0, boyu = 0;
            if (Tip_değer == 24 && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;II)V")) {
                boyu = eksi(1); genişlikAralığı = eksi(1); yatayKonum = (kullanıcı_alanı.ekranGenişliği() - genişlikAralığı) / 2; Dikey_konum = (kullanıcı_alanı.ekranYüksekliği() - boyu) / 2;
            } else if ((Tip_değer == 26 || Tip_değer == 28) && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;IIII)V") || Tip_değer == 27 && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;IIIILTürkçe/Öz/EylemAlıcısı;)V")) {
                if (Tip_değer == 27) alıcıDeğeri = eksi(2);
                boyu = eksi(1); genişlikAralığı = eksi(1); Dikey_konum = eksi(1); yatayKonum = eksi(1);
            } else { hata_değer("지원하지 않는 Türkçe ekran 생성자"); return; }
            int metin = eksi(2), öğe_değer = eksi(2); if (!ekranNesnesi(öğe_değer)) return;
            if (genişlikAralığı < 1 || boyu < 1 || yatayKonum < 0 || Dikey_konum < 0 || genişlikAralığı > kullanıcı_alanı.ekranGenişliği() - yatayKonum || boyu > kullanıcı_alanı.ekranYüksekliği() - Dikey_konum) { istisnaFırlat(27, "ekran 영역을 벗어난 크기입니다"); return; }
            int Dizin = kullanıcı_alanı.ekranBağlantısı(0, Tip_değer - 23, 0, 0, 0, 0);
            if (Dizin < 1 || Dizin > 32) { hata_değer("ekran öğe_değer 자리가 가득 찼습니다"); return; }
            yığın_değer[öğe_değer + 2] = Dizin; ekranBaşvurusu[Dizin - 1] = öğe_değer;
            yığın_değer[öğe_değer + 5] = yatayKonum; yığın_değer[öğe_değer + 6] = Dikey_konum; yığın_değer[öğe_değer + 7] = genişlikAralığı; yığın_değer[öğe_değer + 8] = boyu; yığın_değer[öğe_değer + 10] = 2;
            yığın_değer[öğe_değer + 4] = alıcıDeğeri; yığın_Başvuru[öğe_değer + 4] = 1; yığın_değer[öğe_değer + 12] = 1;
            kullanıcı_alanı.ekranBağlantısı(1, Dizin, yatayKonum, Dikey_konum, genişlikAralığı, boyu);
            if (Tip_değer == 24) kullanıcı_alanı.ekranBağlantısı(7, Dizin, 2, 0, 0, 0);
            ekranKarakteriniAyarla(öğe_değer, metin); return;
        }
        if (komut_KOD != 182) { hata_değer("잘못된 Türkçe ekran çağrıYap komut"); return; }
        if (Word_SMS(ad_sabit, "yazma_SMS") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;)V")) {
            int metin = eksi(2), öğe_değer = eksi(2); if (ekranNesnesi(öğe_değer)) ekranKarakteriniAyarla(öğe_değer, metin); return;
        }
        if (Word_SMS(ad_sabit, "metniOku") && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/String;")) {
            int öğe_değer = eksi(2); if (ekranNesnesi(öğe_değer)) değerYaz(ekranKarakteriniOku(öğe_değer), 2); return;
        }
        if (Word_SMS(ad_sabit, "eylemAlıcısınıAyarla") && Word_SMS(tanımlayıcı_sabit, "(LTürkçe/Öz/EylemAlıcısı;)V")) {
            int alıcıDeğeri = eksi(2), öğe_değer = eksi(2);
            if (ekranNesnesi(öğe_değer)) { yığın_değer[öğe_değer + 4] = alıcıDeğeri; yığın_Başvuru[öğe_değer + 4] = 1; yığın_değer[öğe_değer + 12] = 1; } return;
        }
        if (Word_SMS(ad_sabit, "Ekle_öğe") && Word_SMS(tanımlayıcı_sabit, "(LTürkçe/Öz/EkranÖgesi;)V")) {
            int alt_değer = eksi(2), ana_değer = eksi(2); if (!ekranNesnesi(alt_değer) || !ekranNesnesi(ana_değer)) return;
            if (kullanıcı_alanı.ekranBağlantısı(2, yığın_değer[ana_değer + 2], yığın_değer[alt_değer + 2], 0, 0, 0) < 0) { istisnaFırlat(27, "잘못된 ekran 부모입니다"); return; }
            yığın_değer[alt_değer + 11] = ana_değer; yığın_Başvuru[alt_değer + 11] = 1; return;
        }
        if (Word_SMS(ad_sabit, "sınırlarıAyarla") && Word_SMS(tanımlayıcı_sabit, "(IIII)V")) {
            int boyu = eksi(1), genişlikAralığı = eksi(1), Dikey_konum = eksi(1), yatayKonum = eksi(1), öğe_değer = eksi(2); if (!ekranNesnesi(öğe_değer)) return;
            if (kullanıcı_alanı.ekranBağlantısı(1, yığın_değer[öğe_değer + 2], yatayKonum, Dikey_konum, genişlikAralığı, boyu) < 0) { istisnaFırlat(27, "ekran 영역을 벗어난 자리입니다"); return; }
            yığın_değer[öğe_değer + 5] = yatayKonum; yığın_değer[öğe_değer + 6] = Dikey_konum; yığın_değer[öğe_değer + 7] = genişlikAralığı; yığın_değer[öğe_değer + 8] = boyu; return;
        }
        if ((Word_SMS(ad_sabit, "şov_pencere") || Word_SMS(ad_sabit, "Kapat")) && Word_SMS(tanımlayıcı_sabit, "()V")) {
            boolean Görünürlük_değer = Word_SMS(ad_sabit, "şov_pencere"); int öğe_değer = eksi(2); if (!ekranNesnesi(öğe_değer)) return;
            if (kullanıcı_alanı.ekranBağlantısı(Görünürlük_değer ? 3 : 4, yığın_değer[öğe_değer + 2], Görünürlük_değer ? 1 : 0, 0, 0, 0) < 0) { hata_değer("화면은 devralmak 명령에서 실행해야 합니다"); return; }
            yığın_değer[öğe_değer + 9] = Görünürlük_değer ? 1 : 0; return;
        }
        if (Word_SMS(ad_sabit, "görünürMü") && Word_SMS(tanımlayıcı_sabit, "()Z")) { int öğe_değer = eksi(2); if (ekranNesnesi(öğe_değer)) değerYaz(yığın_değer[öğe_değer + 9], 1); return; }
        hata_değer("지원하지 않는 Türkçe ekran metot_değer");
    }
    static void ekranıÇağır(int sahip, int ad_sabit, int tanımlayıcı_sabit, int komut_KOD) {
        if (Word_SMS(sahip, "javax/swing/SwingUtilities")) {
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "invokeLater") && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/Runnable;)V")) { int nesne_Başvuru = eksi(2); if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return; if (sonrakiSayı == 8) { hata_değer("invokeLater queue full"); return; } sonraZamanla[sonrakiSayı++] = nesne_Başvuru; return; }
            if (komut_KOD == 184 && Word_SMS(ad_sabit, "isEventDispatchThread") && Word_SMS(tanımlayıcı_sabit, "()Z")) { değerYaz(olayİşleniyorMu ? 1 : 0, 1); return; }
            hata_değer("unsupported SwingUtilities method"); return;
        }
        if (Word_SMS(sahip, "java/awt/event/ActionEvent")) {
            int nesne_Başvuru = eksi(2); if (!nesne_değer(nesne_Başvuru, 29)) return;
            if (Word_SMS(ad_sabit, "getSource") && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/Object;")) değerYaz(yığın_değer[nesne_Başvuru + 2], 2);
            else if (Word_SMS(ad_sabit, "getActionCommand") && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/String;")) değerYaz(ekranKarakteriniOku(yığın_değer[nesne_Başvuru + 2]), 2);
            else if (Word_SMS(ad_sabit, "getID") && Word_SMS(tanımlayıcı_sabit, "()I")) değerYaz(1001, 1);
            else hata_değer("unsupported ActionEvent method"); return;
        }
        if (komut_KOD == 183 && Word_SMS(ad_sabit, "<init>")) {
            int SÜTUNSAY = 0, SMS_Başvuru = 0;
            if (Word_SMS(tanımlayıcı_sabit, "(I)V")) SÜTUNSAY = eksi(1);
            else if (Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;I)V")) { SÜTUNSAY = eksi(1); SMS_Başvuru = eksi(2); }
            else if (Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;)V")) SMS_Başvuru = eksi(2);
            else if (Word_SMS(tanımlayıcı_sabit, "(Ljava/awt/LayoutManager;)V")) eksi(2);
            else if (!Word_SMS(tanımlayıcı_sabit, "()V")) { hata_değer("unsupported Swing constructor"); return; }
            int nesne_Başvuru = eksi(2); if (!bilgi_teknolojisi_geçerli_nesne(nesne_Başvuru)) return;
            if (yığın_değer[nesne_Başvuru] == 30) { hata_değer("FlowLayout is not implemented; use setLayout(null) and bounds"); return; }
            if (!ekranNesnesi(nesne_Başvuru) || SÜTUNSAY < 0) return;
            int hesap_değer = kullanıcı_alanı.ekranBağlantısı(0, yığın_değer[nesne_Başvuru] - 23, 0, 0, 0, 0);
            if (hesap_değer < 1 || hesap_değer > 32) { hata_değer("GUI widget slots exhausted"); return; }
            yığın_değer[nesne_Başvuru + 2] = hesap_değer; ekranBaşvurusu[hesap_değer - 1] = nesne_Başvuru; yığın_değer[nesne_Başvuru + 5] = yığın_değer[nesne_Başvuru] == 24 ? 130 : 16; yığın_değer[nesne_Başvuru + 6] = yığın_değer[nesne_Başvuru] == 24 ? 110 : 16;
            yığın_değer[nesne_Başvuru + 7] = yığın_değer[nesne_Başvuru] == 24 ? 380 : 220; yığın_değer[nesne_Başvuru + 8] = yığın_değer[nesne_Başvuru] == 24 ? 240 : 28; yığın_değer[nesne_Başvuru + 10] = 1;
            ekranKarakteriniAyarla(nesne_Başvuru, SMS_Başvuru); return;
        }
        if (Word_SMS(ad_sabit, "setText") || Word_SMS(ad_sabit, "setTitle")) { int SMS_Başvuru = eksi(2), nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru) && Word_SMS(tanımlayıcı_sabit, "(Ljava/lang/String;)V")) ekranKarakteriniAyarla(nesne_Başvuru, SMS_Başvuru); return; }
        if (Word_SMS(ad_sabit, "getText") || Word_SMS(ad_sabit, "getTitle")) { int nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru) && Word_SMS(tanımlayıcı_sabit, "()Ljava/lang/String;")) değerYaz(ekranKarakteriniOku(nesne_Başvuru), 2); return; }
        if (Word_SMS(ad_sabit, "addActionListener") && Word_SMS(tanımlayıcı_sabit, "(Ljava/awt/event/ActionListener;)V")) { int almak_Başvuru = eksi(2), nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru)) { yığın_değer[nesne_Başvuru + 4] = almak_Başvuru; yığın_Başvuru[nesne_Başvuru + 4] = 1; } return; }
        if (Word_SMS(ad_sabit, "getContentPane") && Word_SMS(tanımlayıcı_sabit, "()Ljava/awt/Container;")) { int nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru)) değerYaz(nesne_Başvuru, 2); return; }
        if (Word_SMS(ad_sabit, "setLayout") && Word_SMS(tanımlayıcı_sabit, "(Ljava/awt/LayoutManager;)V")) { int Düzen_Başvuru = eksi(2), nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru) && Düzen_Başvuru != 0) hata_değer("only absolute layout (null) is supported"); return; }
        if (Word_SMS(ad_sabit, "add") && (Word_SMS(tanımlayıcı_sabit, "(Ljava/awt/Component;)Ljava/awt/Component;") || Word_SMS(tanımlayıcı_sabit, "(Ljava/awt/Component;Ljava/lang/Object;)V"))) {
            boolean Düzen_koşul = Word_SMS(tanımlayıcı_sabit, "(Ljava/awt/Component;Ljava/lang/Object;)V"); if (Düzen_koşul) eksi(2);
            int alt_Başvuru = eksi(2), nesne_Başvuru = eksi(2); if (!ekranNesnesi(alt_Başvuru) || !ekranNesnesi(nesne_Başvuru)) return;
            if (kullanıcı_alanı.ekranBağlantısı(2, yığın_değer[nesne_Başvuru + 2], yığın_değer[alt_Başvuru + 2], 0, 0, 0) < 0) { istisnaFırlat(9, "invalid GUI parent"); return; }
            yığın_değer[alt_Başvuru + 11] = nesne_Başvuru; yığın_Başvuru[alt_Başvuru + 11] = 1; if (!Düzen_koşul) değerYaz(alt_Başvuru, 2); return;
        }
        if (Word_SMS(ad_sabit, "setBounds") && Word_SMS(tanımlayıcı_sabit, "(IIII)V")) {
            int boyu = eksi(1), genişliği = eksi(1), Y_koordinat = eksi(1), x_koordinatı = eksi(1), nesne_Başvuru = eksi(2); if (!ekranNesnesi(nesne_Başvuru)) return;
            if (kullanıcı_alanı.ekranBağlantısı(1, yığın_değer[nesne_Başvuru + 2], x_koordinatı, Y_koordinat, genişliği, boyu) < 0) { istisnaFırlat(9, "GUI bounds"); return; }
            yığın_değer[nesne_Başvuru + 5] = x_koordinatı; yığın_değer[nesne_Başvuru + 6] = Y_koordinat; yığın_değer[nesne_Başvuru + 7] = genişliği; yığın_değer[nesne_Başvuru + 8] = boyu; return;
        }
        if (Word_SMS(ad_sabit, "setSize") && Word_SMS(tanımlayıcı_sabit, "(II)V")) {
            int boyu = eksi(1), genişliği = eksi(1), nesne_Başvuru = eksi(2); if (!ekranNesnesi(nesne_Başvuru)) return;
            if (kullanıcı_alanı.ekranBağlantısı(1, yığın_değer[nesne_Başvuru + 2], yığın_değer[nesne_Başvuru + 5], yığın_değer[nesne_Başvuru + 6], genişliği, boyu) < 0) istisnaFırlat(9, "GUI size"); else { yığın_değer[nesne_Başvuru + 7] = genişliği; yığın_değer[nesne_Başvuru + 8] = boyu; } return;
        }
        if (Word_SMS(ad_sabit, "setLocationRelativeTo") && Word_SMS(tanımlayıcı_sabit, "(Ljava/awt/Component;)V")) { int göreliDeğer = eksi(2), nesne_Başvuru = eksi(2); if (!ekranNesnesi(nesne_Başvuru)) return; if (göreliDeğer != 0) { hata_değer("only screen centering supported"); return; } yığın_değer[nesne_Başvuru + 5] = (kullanıcı_alanı.ekranGenişliği() - yığın_değer[nesne_Başvuru + 7]) / 2; yığın_değer[nesne_Başvuru + 6] = (kullanıcı_alanı.ekranYüksekliği() - yığın_değer[nesne_Başvuru + 8]) / 2; kullanıcı_alanı.ekranBağlantısı(1, yığın_değer[nesne_Başvuru + 2], yığın_değer[nesne_Başvuru + 5], yığın_değer[nesne_Başvuru + 6], yığın_değer[nesne_Başvuru + 7], yığın_değer[nesne_Başvuru + 8]); return; }
        if (Word_SMS(ad_sabit, "setDefaultCloseOperation") && Word_SMS(tanımlayıcı_sabit, "(I)V")) { int ilke = eksi(1), nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru)) { if (ilke < 0 || ilke > 3) istisnaFırlat(9, "close policy"); else { yığın_değer[nesne_Başvuru + 10] = ilke; kullanıcı_alanı.ekranBağlantısı(7, yığın_değer[nesne_Başvuru + 2], ilke, 0, 0, 0); } } return; }
        if (Word_SMS(ad_sabit, "setVisible") && Word_SMS(tanımlayıcı_sabit, "(Z)V")) { int veri_değer = eksi(1), nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru)) { int işlenenDeğer = kullanıcı_alanı.ekranBağlantısı(3, yığın_değer[nesne_Başvuru + 2], veri_değer, 0, 0, 0); if (işlenenDeğer < 0) hata_değer("Swing requires a standalone interactive command"); else yığın_değer[nesne_Başvuru + 9] = veri_değer; } return; }
        if (Word_SMS(ad_sabit, "dispose") && Word_SMS(tanımlayıcı_sabit, "()V")) { int nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru)) { kullanıcı_alanı.ekranBağlantısı(4, yığın_değer[nesne_Başvuru + 2], 0, 0, 0, 0); yığın_değer[nesne_Başvuru + 9] = 0; } return; }
        if (Word_SMS(ad_sabit, "repaint") || Word_SMS(ad_sabit, "validate")) { int nesne_Başvuru = eksi(2); if (!ekranNesnesi(nesne_Başvuru) || !Word_SMS(tanımlayıcı_sabit, "()V")) return; kullanıcı_alanı.ekranBağlantısı(1, yığın_değer[nesne_Başvuru + 2], yığın_değer[nesne_Başvuru + 5], yığın_değer[nesne_Başvuru + 6], yığın_değer[nesne_Başvuru + 7], yığın_değer[nesne_Başvuru + 8]); return; }
        if (Word_SMS(ad_sabit, "isVisible") && Word_SMS(tanımlayıcı_sabit, "()Z")) { int nesne_Başvuru = eksi(2); if (ekranNesnesi(nesne_Başvuru)) değerYaz(yığın_değer[nesne_Başvuru + 9], 1); return; }
        hata_değer("unsupported Swing method (native subset)");
    }
    static void göndermek_olay(int hedef_ADRES, int olayNumarası, boolean Türkçe) {
        if (hedef_ADRES < 1 || yığın_değer[hedef_ADRES] < 32) { hata_değer("Java event listener required"); return; }
        int Dosya_Dizin = ad_metot(yığın_değer[hedef_ADRES] - 32, olayNumarası == 0 ? (Türkçe ? "Çalıştır" : "run") : (Türkçe ? "almak_Eylem" : "actionPerformed"), olayNumarası == 0 ? "()V" : (Türkçe ? "(LTürkçe/Öz/Eylem_uyarı;)V" : "(Ljava/awt/event/ActionEvent;)V"));
        if (Dosya_Dizin < 0) { hata_değer("event callback missing"); return; }
        geçerli_yazışma = 0; yazışma_BAĞ_DEĞ_SAY = 1; kare_Dizin = 0; yazışma_Durum[0] = 1; kare_Yığın[0] = 0; kare_kilit[0] = çerçeveyiBaşlat[0] = 0; değişiklik_isteği = false;
        for (int Loop_Dizin = 0; Loop_Dizin < 128; Loop_Dizin++) { yerel_değer[Loop_Dizin] = yerel_TÜR[Loop_Dizin] = 0; }
        kare_metot[0] = Dosya_Dizin; kare_konum[0] = metot_Start[Dosya_Dizin]; yerel_değer[0] = hedef_ADRES; yerel_TÜR[0] = 2;
        if (olayNumarası != 0) { yerel_değer[1] = olayNumarası; yerel_TÜR[1] = 2; }
        olayİşleniyorMu = true; yürütmek_komut(); olayİşleniyorMu = false;
    }
    static void ekranOlayları() {
        while (!hata) {
            if (sonrakiSayı > 0) { int hedef_ADRES = sonraZamanla[0], Türkçe = sonrakiKoreceDeğer[0]; for (int Loop_Dizin = 1; Loop_Dizin < sonrakiSayı; Loop_Dizin++) { sonraZamanla[Loop_Dizin - 1] = sonraZamanla[Loop_Dizin]; sonrakiKoreceDeğer[Loop_Dizin - 1] = sonrakiKoreceDeğer[Loop_Dizin]; } sonraZamanla[--sonrakiSayı] = 0; sonrakiKoreceDeğer[sonrakiSayı] = 0; göndermek_olay(hedef_ADRES, 0, Türkçe != 0); continue; }
            if (kullanıcı_alanı.ekranBağlantısı(6, 0, 0, 0, 0, 0) == 0) return;
            int olayNumarası = kullanıcı_alanı.ekranBağlantısı(5, 0, 0, 0, 0, 0); if (olayNumarası == 0) continue;
            if (olayNumarası < 0) { hata_değer("GUI event I/O failed"); return; }
            int hesap_değer = olayNumarası & 65535; if (hesap_değer < 1 || hesap_değer > 32) continue; int nesne_Başvuru = ekranBaşvurusu[hesap_değer - 1]; if (nesne_Başvuru == 0) continue;
            if ((olayNumarası & 65536) != 0) {
                if (yığın_değer[nesne_Başvuru + 10] != 0) yığın_değer[nesne_Başvuru + 9] = 0;
                if (yığın_değer[nesne_Başvuru + 10] == 3) for (int Loop_Dizin = 0; Loop_Dizin < 32; Loop_Dizin++) if (ekranBaşvurusu[Loop_Dizin] != 0 && yığın_değer[ekranBaşvurusu[Loop_Dizin]] == 24) kullanıcı_alanı.ekranBağlantısı(4, Loop_Dizin + 1, 0, 0, 0, 0);
            } else if (yığın_değer[nesne_Başvuru + 4] != 0) {
                int beniOkuBaşvurusu = ayırmak_Depolama(29, 2); if (hata) return; yığın_değer[beniOkuBaşvurusu + 2] = nesne_Başvuru; yığın_değer[beniOkuBaşvurusu + 3] = yığın_değer[nesne_Başvuru + 12]; yığın_Başvuru[beniOkuBaşvurusu + 2] = 1; göndermek_olay(yığın_değer[nesne_Başvuru + 4], beniOkuBaşvurusu, yığın_değer[nesne_Başvuru + 12] != 0);
            }
        }
    }
    public static int çalıştır() {
        if (kullanıcı_alanı.argümanAdedi() == 1 && JavaAraçları.eşitMetin(kullanıcı_alanı.bağımsız_değişkenler(0), "-version")) {
            kullanıcı_alanı.Yazma("jkoros JVM 0.4 (class/JAR subset; IPv4 TCP/UDP; not OpenJDK)\n"); return 0;
        }
        if (kullanıcı_alanı.argümanAdedi() < 1) { kullanıcı_alanı.Yazma("Usage: java CLASS [ARGS]\n"); return 2; }
        girdi_Sınıf_Tanım = yük_Sınıf_Tanım(konak_karakter(kullanıcı_alanı.bağımsız_değişkenler(0))); if (hata || girdi_Sınıf_Tanım < 0) return 1;
        int giriş_noktası_değer = ad_metot(girdi_Sınıf_Tanım, "çalıştır", "()V");
        boolean koreceGirdi = giriş_noktası_değer >= 0 && (metot_erişim[giriş_noktası_değer] & 9) == 9;
        if (!koreceGirdi) giriş_noktası_değer = ad_metot(girdi_Sınıf_Tanım, "main", "([Ljava/lang/String;)V");
        if (giriş_noktası_değer < 0 || (metot_erişim[giriş_noktası_değer] & 9) != 9) hata_değer("public static void çalıştır() or main(String[] args) required");
        if (hata) return 1;
        int bağımsız_değişkenler = ayırmak_Depolama(3, kullanıcı_alanı.argümanAdedi() - 1); dizi_öğesi[bağımsız_değişkenler] = -1;
        for (int sayı = 1; sayı < kullanıcı_alanı.argümanAdedi() && !hata; sayı++) yığın_değer[bağımsız_değişkenler + 1 + sayı] = konak_karakter(kullanıcı_alanı.bağımsız_değişkenler(sayı));
        kare_Dizin = 0; kare_metot[0] = giriş_noktası_değer; kare_konum[0] = metot_Start[giriş_noktası_değer]; yerel_değer[0] = koreceGirdi ? 0 : bağımsız_değişkenler; yerel_TÜR[0] = koreceGirdi ? 0 : 2;
        yazışma_Durum[0] = 1; yazışma_nesne[0] = ayırmak_Depolama(13, 2);
        yürütmek_komut(); if (!hata) ekranOlayları(); return hata ? 1 : 0;
    }
}
