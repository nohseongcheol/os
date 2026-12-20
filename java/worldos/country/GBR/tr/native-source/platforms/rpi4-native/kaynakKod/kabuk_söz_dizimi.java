// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 제한된 devralmak kabuk 문법. 파이프는 순차 yürütmek_komut, 환경은 같은 셸에서 공유한다. */
public final class kabuk_söz_dizimi {
    static int[] kaynakKod = new int[4 * 4096], Tip_değer = new int[4 * 128], çalıştır = new int[4 * 128], sonlanış = new int[4 * 128];
    static int[] değişken_ad = new int[16 * 32], değişken_veri = new int[16 * 256], adUzunluğu = new int[16], değer_süre = new int[16];
    static int[] betik_değer = new int[4 * 16384];
    static int Durum_değer, derinlikDeğeri, yazılmış;
    static boolean bağlanıyorMu, betik_Bitiş, uzantı_hata;
    static boolean ad_karakter(int kod_noktası) { return kod_noktası >= 'a' && kod_noktası <= 'z' || kod_noktası >= 'A' && kod_noktası <= 'Z' || kod_noktası == '_' || kod_noktası >= 128; }
    static boolean adSonEki(int kod_noktası) { return ad_karakter(kod_noktası) || kod_noktası >= '0' && kod_noktası <= '9'; }
    static void hata(String metin) { Pano.girdiÇıktıyıDeğiştir(0); UçbirimGirdiÇıktısı.Yazma("komut ayrıştırmak_değer: "); UçbirimGirdiÇıktısı.Yazma(metin); UçbirimGirdiÇıktısı.Karakterler(10); Durum_değer = 2; }
    static int Okuma(int girdi_BAĞ_DEĞ_SAY, int derinlik) {
        int geçerli_Dizin = 0, toplam_BAĞ_DEĞ_SAY = 0, TABAN_konum = derinlik * 4096, özel_karakter = derinlik * 128;
        while (geçerli_Dizin < girdi_BAĞ_DEĞ_SAY) {
            while (geçerli_Dizin < girdi_BAĞ_DEĞ_SAY && (kaynakKod[TABAN_konum + geçerli_Dizin] == 32 || kaynakKod[TABAN_konum + geçerli_Dizin] == 9)) geçerli_Dizin++;
            if (geçerli_Dizin == girdi_BAĞ_DEĞ_SAY || kaynakKod[TABAN_konum + geçerli_Dizin] == '#') break;
            if (toplam_BAĞ_DEĞ_SAY == 128) { hata("낱말이 너무 많습니다"); return -1; }
            int Start_konum = geçerli_Dizin, kod_noktası = kaynakKod[TABAN_konum + geçerli_Dizin], veri_Tip = 0;
            if (kod_noktası == ';') { veri_Tip = 1; geçerli_Dizin++; }
            else if (kod_noktası == '&') { if (geçerli_Dizin + 1 >= girdi_BAĞ_DEĞ_SAY || kaynakKod[TABAN_konum + geçerli_Dizin + 1] != '&') { hata("뒤에서 실행하는 작업은 지원하지 않습니다"); return -1; } veri_Tip = 2; geçerli_Dizin += 2; }
            else if (kod_noktası == '|') { geçerli_Dizin++; veri_Tip = geçerli_Dizin < girdi_BAĞ_DEĞ_SAY && kaynakKod[TABAN_konum + geçerli_Dizin] == '|' ? 3 : 4; if (veri_Tip == 3) geçerli_Dizin++; }
            else if (kod_noktası == '>') { geçerli_Dizin++; veri_Tip = geçerli_Dizin < girdi_BAĞ_DEĞ_SAY && kaynakKod[TABAN_konum + geçerli_Dizin] == '>' ? 6 : 5; if (veri_Tip == 6) geçerli_Dizin++; }
            else if (kod_noktası == '<') { veri_Tip = 7; geçerli_Dizin++; }
            else {
                int Alıntı = 0;
                while (geçerli_Dizin < girdi_BAĞ_DEĞ_SAY) {
                    kod_noktası = kaynakKod[TABAN_konum + geçerli_Dizin];
                    if (kod_noktası == '`' && Alıntı != 39 || kod_noktası == '$' && Alıntı != 39 && geçerli_Dizin + 1 < girdi_BAĞ_DEĞ_SAY && kaynakKod[TABAN_konum + geçerli_Dizin + 1] == '(') { hata("komut sonuç 치환은 지원하지 않습니다"); return -1; }
                    if (kod_noktası == '\\' && Alıntı != 39) { if (++geçerli_Dizin == girdi_BAĞ_DEĞ_SAY) { hata("girdi_satırı 끝의 역빗금 뒤에 문자가 필요합니다"); return -1; } geçerli_Dizin++; continue; }
                    if (kod_noktası == Alıntı) { Alıntı = 0; geçerli_Dizin++; continue; }
                    if (Alıntı == 0 && (kod_noktası == 39 || kod_noktası == 34)) { Alıntı = kod_noktası; geçerli_Dizin++; continue; }
                    if (Alıntı == 0 && (kod_noktası == 32 || kod_noktası == 9 || kod_noktası == ';' || kod_noktası == '&' || kod_noktası == '|' || kod_noktası == '<' || kod_noktası == '>')) break;
                    geçerli_Dizin++;
                }
                if (Alıntı != 0) { hata("따옴표가 닫히지 않았습니다"); return -1; }
                if (geçerli_Dizin < girdi_BAĞ_DEĞ_SAY && (kaynakKod[TABAN_konum + geçerli_Dizin] == '>' || kaynakKod[TABAN_konum + geçerli_Dizin] == '<')) {
                    boolean sayısalDeğer = geçerli_Dizin > Start_konum;
                    for (int Loop_Dizin = Start_konum; Loop_Dizin < geçerli_Dizin; Loop_Dizin++) if (kaynakKod[TABAN_konum + Loop_Dizin] < '0' || kaynakKod[TABAN_konum + Loop_Dizin] > '9') sayısalDeğer = false;
                    if (sayısalDeğer) { hata("번호를 지정한 dosya tanımlayıcı_girdi G_Ç 전환은 지원하지 않습니다"); return -1; }
                }
            }
            Tip_değer[özel_karakter + toplam_BAĞ_DEĞ_SAY] = veri_Tip; çalıştır[özel_karakter + toplam_BAĞ_DEĞ_SAY] = Start_konum; sonlanış[özel_karakter + toplam_BAĞ_DEĞ_SAY] = geçerli_Dizin; toplam_BAĞ_DEĞ_SAY++;
        }
        boolean sözBirimi = false;
        for (int Loop_Dizin = 0; Loop_Dizin < toplam_BAĞ_DEĞ_SAY; Loop_Dizin++) {
            int geçiciVeri = Tip_değer[özel_karakter + Loop_Dizin];
            if (geçiciVeri == 0) sözBirimi = true;
            else if (geçiciVeri >= 5) { if (++Loop_Dizin == toplam_BAĞ_DEĞ_SAY || Tip_değer[özel_karakter + Loop_Dizin] != 0) { hata("G_Ç 전환에 dosya 이름이 필요합니다"); return -1; } }
            else { if (!sözBirimi || Loop_Dizin == toplam_BAĞ_DEĞ_SAY - 1 && geçiciVeri != 1) { hata("명령이 빠졌습니다"); return -1; } sözBirimi = false; }
        }
        if (toplam_BAĞ_DEĞ_SAY > 0 && !sözBirimi && Tip_değer[özel_karakter + toplam_BAĞ_DEĞ_SAY - 1] != 1) { hata("명령이 빠졌습니다"); return -1; }
        return toplam_BAĞ_DEĞ_SAY;
    }
    static boolean aralık_SMS(int[] veri_DİZİ, int yerel_Start, int girdi_BAĞ_DEĞ_SAY, String karakter_konum) {
        if (girdi_BAĞ_DEĞ_SAY != karakter_konum.length()) return false; for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) if (veri_DİZİ[yerel_Start + Loop_Dizin] != karakter_konum.charAt(Loop_Dizin)) return false; return true;
    }
    static void değerYaz(int bayt_veri) {
        if (yazılmış >= KomutYorumlayıcı.belirteç_değer.length) { if (!uzantı_hata) hata("변수를 펼친 명령이 너무 깁니다"); uzantı_hata = true; return; }
        KomutYorumlayıcı.belirteç_değer[yazılmış++] = bayt_veri;
    }
    static void değişken_değer(int[] veri_DİZİ, int Start_konum, int girdi_BAĞ_DEĞ_SAY) {
        if (aralık_SMS(veri_DİZİ, Start_konum, girdi_BAĞ_DEĞ_SAY, "PWD")) { değerYaz('/'); for (int Loop_Dizin = 0; Loop_Dizin < BellekDosyaları.geçerli_süre_6ac7278b; Loop_Dizin++) değerYaz(BellekDosyaları.geçerli_öğe[Loop_Dizin]); return; }
        if (aralık_SMS(veri_DİZİ, Start_konum, girdi_BAĞ_DEĞ_SAY, "HOME")) { değerYaz('/'); return; }
        if (aralık_SMS(veri_DİZİ, Start_konum, girdi_BAĞ_DEĞ_SAY, "?")) {
            int veri_değer = Durum_değer, rakam = 100; boolean başladıMı = false;
            while (rakam > 0) { int sondakiDeğer = veri_değer / rakam; if (sondakiDeğer != 0 || başladıMı || rakam == 1) { değerYaz('0' + sondakiDeğer); başladıMı = true; } veri_değer %= rakam; rakam /= 10; } return;
        }
        for (int Loop_Dizin = 0; Loop_Dizin < 16; Loop_Dizin++) if (adUzunluğu[Loop_Dizin] == girdi_BAĞ_DEĞ_SAY) {
            boolean KAÇINCI = true; for (int iç_konum = 0; iç_konum < girdi_BAĞ_DEĞ_SAY; iç_konum++) if (değişken_ad[Loop_Dizin * 32 + iç_konum] != veri_DİZİ[Start_konum + iç_konum]) KAÇINCI = false;
            if (KAÇINCI) { for (int iç_konum = 0; iç_konum < değer_süre[Loop_Dizin]; iç_konum++) değerYaz(değişken_veri[Loop_Dizin * 256 + iç_konum]); return; }
        }
    }
    static boolean Word_değer(int sözBirimiDizini, int derinlik) {
        int okumaİmleci = çalıştır[derinlik * 128 + sözBirimiDizini], Bitiş_konum = sonlanış[derinlik * 128 + sözBirimiDizini], TABAN_konum = derinlik * 4096, Alıntı = 0;
        if (okumaİmleci < Bitiş_konum && kaynakKod[TABAN_konum + okumaİmleci] == '~' && (okumaİmleci + 1 == Bitiş_konum || kaynakKod[TABAN_konum + okumaİmleci + 1] == '/')) { değerYaz('/'); okumaİmleci++; }
        while (okumaİmleci < Bitiş_konum) {
            int kod_noktası = kaynakKod[TABAN_konum + okumaİmleci++];
            if (kod_noktası == Alıntı) { Alıntı = 0; continue; }
            if (Alıntı == 0 && (kod_noktası == 39 || kod_noktası == 34)) { Alıntı = kod_noktası; continue; }
            if (kod_noktası == '\\' && Alıntı != 39) { int Sonraki_konum = kaynakKod[TABAN_konum + okumaİmleci++]; if (Alıntı == 34 && Sonraki_konum != '$' && Sonraki_konum != '"' && Sonraki_konum != '\\') değerYaz('\\'); değerYaz(Sonraki_konum); continue; }
            if (kod_noktası == '$' && Alıntı != 39 && okumaİmleci < Bitiş_konum) {
                boolean süslüAyraç = kaynakKod[TABAN_konum + okumaİmleci] == '{'; if (süslüAyraç) okumaİmleci++;
                int başla = okumaİmleci;
                if (okumaİmleci < Bitiş_konum && kaynakKod[TABAN_konum + okumaİmleci] == '?') okumaİmleci++;
                else while (okumaİmleci < Bitiş_konum && adSonEki(kaynakKod[TABAN_konum + okumaİmleci])) okumaİmleci++;
                if (süslüAyraç && (okumaİmleci == Bitiş_konum || kaynakKod[TABAN_konum + okumaİmleci] != '}')) { hata("변수의 중괄호가 닫히지 않았습니다"); return false; }
                if (okumaİmleci == başla && !süslüAyraç) { değerYaz('$'); continue; }
                değişken_değer(kaynakKod, TABAN_konum + başla, okumaİmleci - başla); if (süslüAyraç) okumaİmleci++; continue;
            }
            değerYaz(kod_noktası);
        }
        return !uzantı_hata;
    }
    static int ortam_Ayarlar(int bağımsız_değişken_Dizin, boolean kaldırmak) {
        int yerel_Start = KomutYorumlayıcı.başlangıçNoktası[bağımsız_değişken_Dizin], Bitiş_konum = yerel_Start + KomutYorumlayıcı.süre_değer[bağımsız_değişken_Dizin], eşitlikKonumu = yerel_Start;
        while (eşitlikKonumu < Bitiş_konum && KomutYorumlayıcı.belirteç_değer[eşitlikKonumu] != '=') eşitlikKonumu++;
        int girdi_BAĞ_DEĞ_SAY = eşitlikKonumu - yerel_Start;
        if (girdi_BAĞ_DEĞ_SAY < 1 || girdi_BAĞ_DEĞ_SAY > 31 || !ad_karakter(KomutYorumlayıcı.belirteç_değer[yerel_Start]) || !kaldırmak && eşitlikKonumu == Bitiş_konum || Bitiş_konum - eşitlikKonumu - 1 > 255) return 2;
        for (int Loop_Dizin = yerel_Start; Loop_Dizin < eşitlikKonumu; Loop_Dizin++) if (!adSonEki(KomutYorumlayıcı.belirteç_değer[Loop_Dizin])) return 2;
        if (aralık_SMS(KomutYorumlayıcı.belirteç_değer, yerel_Start, girdi_BAĞ_DEĞ_SAY, "PWD") || aralık_SMS(KomutYorumlayıcı.belirteç_değer, yerel_Start, girdi_BAĞ_DEĞ_SAY, "HOME")) return 2;
        int bulunduMu = -1, bilgi_teknolojisi_boş_Durum = -1;
        for (int Loop_Dizin = 0; Loop_Dizin < 16; Loop_Dizin++) {
            if (adUzunluğu[Loop_Dizin] == 0) bilgi_teknolojisi_boş_Durum = Loop_Dizin;
            if (adUzunluğu[Loop_Dizin] != girdi_BAĞ_DEĞ_SAY) continue;
            boolean KAÇINCI = true; for (int iç_konum = 0; iç_konum < girdi_BAĞ_DEĞ_SAY; iç_konum++) if (değişken_ad[Loop_Dizin * 32 + iç_konum] != KomutYorumlayıcı.belirteç_değer[yerel_Start + iç_konum]) KAÇINCI = false;
            if (KAÇINCI) bulunduMu = Loop_Dizin;
        }
        if (kaldırmak) { if (bulunduMu >= 0) adUzunluğu[bulunduMu] = 0; return 0; }
        if (bulunduMu < 0) bulunduMu = bilgi_teknolojisi_boş_Durum; if (bulunduMu < 0) return 1;
        adUzunluğu[bulunduMu] = girdi_BAĞ_DEĞ_SAY; değer_süre[bulunduMu] = Bitiş_konum - eşitlikKonumu - 1;
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) değişken_ad[bulunduMu * 32 + Loop_Dizin] = KomutYorumlayıcı.belirteç_değer[yerel_Start + Loop_Dizin];
        for (int Loop_Dizin = eşitlikKonumu + 1; Loop_Dizin < Bitiş_konum; Loop_Dizin++) değişken_veri[bulunduMu * 256 + Loop_Dizin - eşitlikKonumu - 1] = KomutYorumlayıcı.belirteç_değer[Loop_Dizin];
        return 0;
    }
    static void şov_ortam() {
        UçbirimGirdiÇıktısı.Yazma("HOME=/\nPWD="); BellekDosyaları.geçerli_yazma(); UçbirimGirdiÇıktısı.Karakterler(10);
        for (int Loop_Dizin = 0; Loop_Dizin < 16; Loop_Dizin++) if (adUzunluğu[Loop_Dizin] > 0) {
            for (int iç_konum = 0; iç_konum < adUzunluğu[Loop_Dizin]; iç_konum++) Pano.seriYaz(değişken_ad[Loop_Dizin * 32 + iç_konum]); UçbirimGirdiÇıktısı.Karakterler('=');
            for (int iç_konum = 0; iç_konum < değer_süre[Loop_Dizin]; iç_konum++) Pano.seriYaz(değişken_veri[Loop_Dizin * 256 + iç_konum]); UçbirimGirdiÇıktısı.Karakterler(10);
        }
    }
    static void yürütmek_komut(int[] veri_DİZİ, int başlangıçÖtelemesi, int girdi_BAĞ_DEĞ_SAY, int derinlik) {
        if (derinlik >= 4 || girdi_BAĞ_DEĞ_SAY > 4096) { hata("komut 파일의 iç_içe_yerleştirme_değer 또는 girdi_satırı süre_değer 제한을 넘었습니다"); return; }
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) kaynakKod[derinlik * 4096 + Loop_Dizin] = veri_DİZİ[başlangıçÖtelemesi + Loop_Dizin];
        int toplam_BAĞ_DEĞ_SAY = Okuma(girdi_BAĞ_DEĞ_SAY, derinlik); if (toplam_BAĞ_DEĞ_SAY < 0) return;
        int okumaİmleci = 0, koşulSağlandı = 1;
        while (okumaİmleci < toplam_BAĞ_DEĞ_SAY) {
            int Grup_Bitiş = okumaİmleci;
            while (Grup_Bitiş < toplam_BAĞ_DEĞ_SAY && (Tip_değer[derinlik * 128 + Grup_Bitiş] == 0 || Tip_değer[derinlik * 128 + Grup_Bitiş] >= 4)) Grup_Bitiş++;
            boolean yürütmek = koşulSağlandı == 1 || koşulSağlandı == 2 && Durum_değer == 0 || koşulSağlandı == 3 && Durum_değer != 0;
            if (yürütmek) {
                boolean Önceki_öğe_Dizin = false;
                while (okumaİmleci < Grup_Bitiş) {
                    int Sonraki_konum = okumaİmleci; while (Sonraki_konum < Grup_Bitiş && Tip_değer[derinlik * 128 + Sonraki_konum] != 4) Sonraki_konum++;
                    boolean bağla_akış = Sonraki_konum < Grup_Bitiş; int artış_sayfa = -1, çıktı_sayfa = -1, çıktıKipi = 0;
                    KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY = 0; yazılmış = 0; uzantı_hata = false;
                    for (int Loop_Dizin = okumaİmleci; Loop_Dizin < Sonraki_konum; Loop_Dizin++) {
                        int veri_Tip = Tip_değer[derinlik * 128 + Loop_Dizin];
                        if (veri_Tip >= 5) { if (veri_Tip == 7) { if (artış_sayfa >= 0) { hata("artış_değer 전환이 겹쳤습니다"); return; } artış_sayfa = ++Loop_Dizin; } else { if (çıktı_sayfa >= 0) { hata("metinÇıktısı 전환이 겹쳤습니다"); return; } çıktı_sayfa = ++Loop_Dizin; çıktıKipi = veri_Tip; } continue; }
                        if (KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY == 32) { hata("인수가 너무 많습니다"); return; }
                        int bağımsız_değişken_Dizin = KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY++; KomutYorumlayıcı.başlangıçNoktası[bağımsız_değişken_Dizin] = yazılmış;
                        if (!Word_değer(Loop_Dizin, derinlik)) return;
                        KomutYorumlayıcı.süre_değer[bağımsız_değişken_Dizin] = yazılmış - KomutYorumlayıcı.başlangıçNoktası[bağımsız_değişken_Dizin];
                    }
                    bağlanıyorMu = Önceki_öğe_Dizin || bağla_akış || artış_sayfa >= 0 || çıktı_sayfa >= 0;
                    if (bağlanıyorMu && (KomutYorumlayıcı.eşitMetin(0, "vi") || KomutYorumlayıcı.eşitMetin(0, "edit") || KomutYorumlayıcı.eşitMetin(0, "load") || KomutYorumlayıcı.eşitMetin(0, "gui") || KomutYorumlayıcı.eşitMetin(0, "terminal") || KomutYorumlayıcı.eşitMetin(0, "sh") || KomutYorumlayıcı.eşitMetin(0, "source"))) { hata("devralmak 명령과 komut 파일은 G_Ç 전환이나 akış_değer 연결에 쓸 sayı 없습니다"); return; }
                    KabukGirdiÇıktısı.çalıştır(Önceki_öğe_Dizin, bağla_akış);
                    for (int yönlendirme = 0; yönlendirme < 2; yönlendirme++) {
                        int girdi_konum = yönlendirme == 0 ? artış_sayfa : çıktı_sayfa; if (girdi_konum < 0) continue;
                        int Start_konum = yazılmış; if (!Word_değer(girdi_konum, derinlik)) { KabukGirdiÇıktısı.sonlanış(); return; }
                        int işlenenDeğer = BellekDosyaları.yol_Start(yazılmış - Start_konum);
                        for (int iç_konum = Start_konum; işlenenDeğer >= 0 && iç_konum < yazılmış; iç_konum++) işlenenDeğer = BellekDosyaları.yol_bayt(iç_konum - Start_konum, KomutYorumlayıcı.belirteç_değer[iç_konum]);
                        if (işlenenDeğer >= 0) işlenenDeğer = BellekDosyaları.Aç(yönlendirme == 0 ? 0 : çıktıKipi == 6 ? 1089 : 577);
                        if (işlenenDeğer < 0) { KabukGirdiÇıktısı.sonlanış(); KomutYorumlayıcı.hata(işlenenDeğer); Durum_değer = 1; return; }
                        if (yönlendirme == 0) KabukGirdiÇıktısı.giriş_dosyası = işlenenDeğer; else KabukGirdiÇıktısı.çıkış_dosyası = işlenenDeğer;
                    }
                    KabukGirdiÇıktısı.İzin_Ver_devralmak = derinlik == 0 && okumaİmleci == 0 && Sonraki_konum == toplam_BAĞ_DEĞ_SAY;
                    derinlikDeğeri = derinlik; KomutYorumlayıcı.sonuç = 0; Pano.girdiÇıktıyıDeğiştir(1);
                    KomutYorumlayıcı.komut();
                    Pano.uçbirim(3);
                    int dönenDeğer = KomutYorumlayıcı.sonuç, akış_hata = KabukGirdiÇıktısı.hata_değer;
                    KabukGirdiÇıktısı.sonlanış(); bağlanıyorMu = false;
                    Durum_değer = akış_hata < 0 ? 1 : dönenDeğer;
                    if (akış_hata < 0) { KomutYorumlayıcı.hata(akış_hata); return; }
                    if (betik_Bitiş || dönenDeğer == -1005) return;
                    Önceki_öğe_Dizin = true; okumaİmleci = Sonraki_konum + 1;
                }
            }
            if (Grup_Bitiş < toplam_BAĞ_DEĞ_SAY) koşulSağlandı = Tip_değer[derinlik * 128 + Grup_Bitiş];
            okumaİmleci = Grup_Bitiş + 1;
        }
    }
    static void yürütmek_Dosya() {
        if (KomutYorumlayıcı.belirteç_BAĞ_DEĞ_SAY != 2 || derinlikDeğeri >= 3) { KomutYorumlayıcı.sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: sh dosya (iç_içe_yerleştirme_değer derinlikDeğeri <= 3)\n"); return; }
        int derinlik = derinlikDeğeri + 1, işlenenDeğer = KomutYorumlayıcı.yol(1); if (işlenenDeğer >= 0) işlenenDeğer = BellekDosyaları.Aç(0);
        if (işlenenDeğer < 0) { KomutYorumlayıcı.hata(işlenenDeğer); return; }
        int girdi_BAĞ_DEĞ_SAY = 0, bayt_veri;
        while ((bayt_veri = BellekDosyaları.Okuma(işlenenDeğer)) != 256 && bayt_veri >= 0 && girdi_BAĞ_DEĞ_SAY < 16384) betik_değer[derinlik * 16384 + girdi_BAĞ_DEĞ_SAY++] = bayt_veri;
        BellekDosyaları.Kapat(işlenenDeğer); Pano.girdiÇıktıyıDeğiştir(0);
        for (int okumaİmleci = 0; okumaİmleci < girdi_BAĞ_DEĞ_SAY && !betik_Bitiş;) {
            int Bitiş_konum = okumaİmleci; while (Bitiş_konum < girdi_BAĞ_DEĞ_SAY && betik_değer[derinlik * 16384 + Bitiş_konum] != 10) Bitiş_konum++;
            int geçerli_süre = Bitiş_konum - okumaİmleci; if (geçerli_süre > 0 && betik_değer[derinlik * 16384 + Bitiş_konum - 1] == 13) geçerli_süre--;
            yürütmek_komut(betik_değer, derinlik * 16384 + okumaİmleci, geçerli_süre, derinlik); okumaİmleci = Bitiş_konum + 1;
        }
        KomutYorumlayıcı.sonuç = Durum_değer; betik_Bitiş = false; derinlikDeğeri = derinlik - 1;
    }
}
