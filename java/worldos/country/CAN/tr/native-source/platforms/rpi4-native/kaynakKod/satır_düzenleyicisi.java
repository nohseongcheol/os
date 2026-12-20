// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UTF-8 bayt_değer 경계를 지키는 삽입/삭제, 방향키, komut LOG_KAYIT, Tab Bitenler_değer. */
public final class satır_düzenleyicisi {
    static boolean komut_satırı;
    static int[] LOG_KAYIT = new int[16 * 1024], LOG_süre = new int[16], depo_değer = new int[4096], aday = new int[64];
    static int LOG_BAĞ_DEĞ_SAY, LOG_KAYIT_Bitiş, Ara_değer, saklananUzunluk, Boyut, imleç_değer, aday_BAĞ_DEĞ_SAY, aday_süre, Start_pencere;
    static boolean yatayKonumuGöster;
    static String komutListesi = "help info pwd cd ls mkdir rmdir touch cp mv rm cat edit load hex echo clear wc grep head tail tee env export unset history sh source true false exit terminal gui vi javac java python pip jaot cc tcc ftpd sshd vncd SSH uzak_monitör run samples example tasks selftest ipconfig ip ifconfig ping route netstat ss ps top free df uptime poweroff";
    static int[] komut_aday = new int[128];
    static void Ekle_komut_aday(String girdi_Liste, int Start_konum, int Bitiş_konum, int artış_süre) {
        int bayt_BAĞ_DEĞ_SAY=0;
        for(int konum_dizini=Start_konum;konum_dizini<Bitiş_konum;konum_dizini++) {
            int kod_noktası=girdi_Liste.charAt(konum_dizini);
            if(kod_noktası>=0xd800 && kod_noktası<=0xdbff && konum_dizini+1<Bitiş_konum)kod_noktası=0x10000+((kod_noktası-0xd800)<<10)+girdi_Liste.charAt(++konum_dizini)-0xdc00;
            int sayı=kod_noktası<128?1:kod_noktası<2048?2:kod_noktası<65536?3:4;
            if(bayt_BAĞ_DEĞ_SAY+sayı>62)return;
            for(int dizi_değer=sayı-1;dizi_değer>=0;dizi_değer--)komut_aday[bayt_BAĞ_DEĞ_SAY++]=sayı==1?kod_noktası:dizi_değer==sayı-1?(sayı==2?0xc0:sayı==3?0xe0:0xf0)|(kod_noktası>>(6*dizi_değer)):0x80|((kod_noktası>>(6*dizi_değer))&63);
        }
        if(bayt_BAĞ_DEĞ_SAY<artış_süre)return;
        for(int konum_dizini=0;konum_dizini<artış_süre;konum_dizini++)if(komut_aday[konum_dizini]!=KomutYorumlayıcı.girdi_satırı[konum_dizini])return;
        aday_BAĞ_DEĞ_SAY++;aday_süre=bayt_BAĞ_DEĞ_SAY+1;
        for(int konum_dizini=0;konum_dizini<bayt_BAĞ_DEĞ_SAY;konum_dizini++)aday[konum_dizini]=komut_aday[konum_dizini];aday[bayt_BAĞ_DEĞ_SAY]=' ';
    }
    static int ön_kamera_değer(int okumaİmleci) { if (okumaİmleci > 0) { okumaİmleci--; while (okumaİmleci > 0 && (KomutYorumlayıcı.girdi_satırı[okumaİmleci] & 192) == 128) okumaİmleci--; } return okumaİmleci; }
    static int BACK_değer(int okumaİmleci) { if (okumaİmleci < Boyut) { okumaİmleci++; while (okumaİmleci < Boyut && (KomutYorumlayıcı.girdi_satırı[okumaİmleci] & 192) == 128) okumaİmleci++; } return okumaİmleci; }
    static int genişlikAralığı(int Start_konum, int hedef_değer_Dizin) {
        int hücreler = 0;
        for (int Loop_Dizin = Start_konum; Loop_Dizin < hedef_değer_Dizin; Loop_Dizin++) { int bayt_veri = KomutYorumlayıcı.girdi_satırı[Loop_Dizin]; if ((bayt_veri & 192) == 128) continue; hücreler += bayt_veri >= 196 ? 2 : 1; }
        return hücreler;
    }
    static void yeniden_denemek_değer() {
        UçbirimGirdiÇıktısı.Yazma("\r\u001b[2K");
        UçbirimGirdiÇıktısı.Yazma(komut_satırı ? "jkoros-native> " : "edit> ");
        görünürSatırlar();
    }
    // 한 물리 girdi_satırı 안에서 좌우로 이동한다. 긴 명령의 재표시가 üstTaraf 출력을 지우지 않는다.
    static int görünürGenişlik() { int SÜTUNSAY = Pano.uçbirim(13) & 65535; return SÜTUNSAY - (komut_satırı ? 18 : 9); }
    static void görünürSatırlar() {
        if (imleç_değer < Start_pencere) Start_pencere = imleç_değer;
        while (genişlikAralığı(Start_pencere, imleç_değer) > görünürGenişlik()) Start_pencere = BACK_değer(Start_pencere);
        int Bitiş_konum = Start_pencere;
        while (Bitiş_konum < Boyut && genişlikAralığı(Start_pencere, BACK_değer(Bitiş_konum)) <= görünürGenişlik()) Bitiş_konum = BACK_değer(Bitiş_konum);
        UçbirimGirdiÇıktısı.Yazma("\r\u001b["); UçbirimGirdiÇıktısı.sayı(komut_satırı ? 16 : 7); UçbirimGirdiÇıktısı.Yazma("G\u001b[K");
        if (Start_pencere > 0) UçbirimGirdiÇıktısı.Karakterler('<');
        for (int Loop_Dizin = Start_pencere; Loop_Dizin < Bitiş_konum; Loop_Dizin++) Pano.seriYaz(KomutYorumlayıcı.girdi_satırı[Loop_Dizin]);
        UçbirimGirdiÇıktısı.Karakterler(Bitiş_konum < Boyut ? '>' : ' ');
        UçbirimGirdiÇıktısı.Yazma("\u001b["); UçbirimGirdiÇıktısı.sayı(genişlikAralığı(imleç_değer, Bitiş_konum) + 1); UçbirimGirdiÇıktısı.Karakterler('D');
        yatayKonumuGöster = Start_pencere > 0 || Bitiş_konum < Boyut || genişlikAralığı(0, Boyut) > görünürGenişlik();
    }
    static void Ekleme_LOG() {
        if (!komut_satırı || Boyut == 0 || Boyut > 1024) return;
        if (LOG_BAĞ_DEĞ_SAY > 0) {
            int sonKonum = (LOG_KAYIT_Bitiş + 15) % 16; boolean aynıMı = LOG_süre[sonKonum] == Boyut;
            for (int Loop_Dizin = 0; aynıMı && Loop_Dizin < Boyut; Loop_Dizin++) if (LOG_KAYIT[sonKonum * 1024 + Loop_Dizin] != KomutYorumlayıcı.girdi_satırı[Loop_Dizin]) aynıMı = false;
            if (aynıMı) return;
        }
        LOG_süre[LOG_KAYIT_Bitiş] = Boyut; for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) LOG_KAYIT[LOG_KAYIT_Bitiş * 1024 + Loop_Dizin] = KomutYorumlayıcı.girdi_satırı[Loop_Dizin];
        LOG_KAYIT_Bitiş = (LOG_KAYIT_Bitiş + 1) % 16; if (LOG_BAĞ_DEĞ_SAY < 16) LOG_BAĞ_DEĞ_SAY++;
    }
    static void hareketiKaydet(int DELTA_değer) {
        if (!komut_satırı) return;
        if (Ara_değer == 0 && DELTA_değer > 0) { saklananUzunluk = Boyut; for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) depo_değer[Loop_Dizin] = KomutYorumlayıcı.girdi_satırı[Loop_Dizin]; }
        int Sonraki_konum = Ara_değer + DELTA_değer; if (Sonraki_konum < 0 || Sonraki_konum > LOG_BAĞ_DEĞ_SAY) return; Ara_değer = Sonraki_konum;
        if (Ara_değer == 0) { Boyut = saklananUzunluk; for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) KomutYorumlayıcı.girdi_satırı[Loop_Dizin] = depo_değer[Loop_Dizin]; }
        else { int korunanYuva = (LOG_KAYIT_Bitiş + 16 - Ara_değer) % 16; Boyut = LOG_süre[korunanYuva]; for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) KomutYorumlayıcı.girdi_satırı[Loop_Dizin] = LOG_KAYIT[korunanYuva * 1024 + Loop_Dizin]; }
        imleç_değer = Boyut; yeniden_denemek_değer();
    }
    static void şov_LOG() {
        for (int girdi_BAĞ_DEĞ_SAY = 0; girdi_BAĞ_DEĞ_SAY < LOG_BAĞ_DEĞ_SAY; girdi_BAĞ_DEĞ_SAY++) {
            int korunanYuva = (LOG_KAYIT_Bitiş + 16 - LOG_BAĞ_DEĞ_SAY + girdi_BAĞ_DEĞ_SAY) % 16; UçbirimGirdiÇıktısı.sayı(girdi_BAĞ_DEĞ_SAY + 1); UçbirimGirdiÇıktısı.Yazma("  ");
            for (int Loop_Dizin = 0; Loop_Dizin < LOG_süre[korunanYuva]; Loop_Dizin++) Pano.seriYaz(LOG_KAYIT[korunanYuva * 1024 + Loop_Dizin]); UçbirimGirdiÇıktısı.Karakterler(10);
        }
    }
    static void Ekle_aday(int[] veri_DİZİ, int Start_konum, int girdi_BAĞ_DEĞ_SAY, int önEk, int toplam_BAĞ_DEĞ_SAY, boolean dizinNumarası) {
        if (girdi_BAĞ_DEĞ_SAY < toplam_BAĞ_DEĞ_SAY || girdi_BAĞ_DEĞ_SAY > 62) return;
        for (int Loop_Dizin = 0; Loop_Dizin < toplam_BAĞ_DEĞ_SAY; Loop_Dizin++) if (veri_DİZİ[Start_konum + Loop_Dizin] != KomutYorumlayıcı.girdi_satırı[önEk + Loop_Dizin]) return;
        aday_BAĞ_DEĞ_SAY++; aday_süre = girdi_BAĞ_DEĞ_SAY + 1;
        for (int Loop_Dizin = 0; Loop_Dizin < girdi_BAĞ_DEĞ_SAY; Loop_Dizin++) aday[Loop_Dizin] = veri_DİZİ[Start_konum + Loop_Dizin]; aday[girdi_BAĞ_DEĞ_SAY] = dizinNumarası ? '/' : ' ';
    }
    static void Bitenler_değer() {
        if (!komut_satırı || imleç_değer != Boyut) return;
        int başlangıçNoktası = Boyut; while (başlangıçNoktası > 0 && KomutYorumlayıcı.girdi_satırı[başlangıçNoktası - 1] != ' ') başlangıçNoktası--;
        for (int Loop_Dizin = başlangıçNoktası; Loop_Dizin < Boyut; Loop_Dizin++) if (KomutYorumlayıcı.girdi_satırı[Loop_Dizin] == '/' || KomutYorumlayıcı.girdi_satırı[Loop_Dizin] == '"' || KomutYorumlayıcı.girdi_satırı[Loop_Dizin] == 39 || KomutYorumlayıcı.girdi_satırı[Loop_Dizin] == '\\') return;
        aday_BAĞ_DEĞ_SAY = 0; int girdi_BAĞ_DEĞ_SAY = Boyut - başlangıçNoktası;
        if (başlangıçNoktası == 0) {
            for(int liste_dizini=0;liste_dizini<2;liste_dizini++) {
                String girdi_Liste=liste_dizini==0?komutListesi:SistemKomutları.Bitenler_Word();
                int okumaİmleci=0;
                while(okumaİmleci<girdi_Liste.length()) {
                    int Bitiş_konum=okumaİmleci;while(Bitiş_konum<girdi_Liste.length() && girdi_Liste.charAt(Bitiş_konum)!=' ')Bitiş_konum++;
                    Ekle_komut_aday(girdi_Liste,okumaİmleci,Bitiş_konum,girdi_BAĞ_DEĞ_SAY);okumaİmleci=Bitiş_konum+1;
                }
            }
        } else {
            BellekDosyaları.yol_Start(1); BellekDosyaları.yol_bayt(0, '.'); BellekDosyaları.normalleştirmek_değer();
            for (int Loop_Dizin = 0; Loop_Dizin < BellekDosyaları.Dosya_BAĞ_DEĞ_SAY; Loop_Dizin++) {
                int Start_konum = BellekDosyaları.girdi_Start(BellekDosyaları.İsim, Loop_Dizin * 64, BellekDosyaları.adUzunluğu[Loop_Dizin]);
                if (Start_konum >= 0) Ekle_aday(BellekDosyaları.İsim, Loop_Dizin * 64 + Start_konum, BellekDosyaları.adUzunluğu[Loop_Dizin] - Start_konum, başlangıçNoktası, girdi_BAĞ_DEĞ_SAY, false);
            }
            for (int Loop_Dizin = 0; Loop_Dizin < 16; Loop_Dizin++) {
                int Start_konum = BellekDosyaları.girdi_Start(BellekDosyaları.dizin_ad, Loop_Dizin * 64, BellekDosyaları.dizin_süre[Loop_Dizin]);
                if (Start_konum >= 0) Ekle_aday(BellekDosyaları.dizin_ad, Loop_Dizin * 64 + Start_konum, BellekDosyaları.dizin_süre[Loop_Dizin] - Start_konum, başlangıçNoktası, girdi_BAĞ_DEĞ_SAY, true);
            }
        }
        if (aday_BAĞ_DEĞ_SAY != 1) { Pano.seriYaz(7); return; }
        for (int Loop_Dizin = girdi_BAĞ_DEĞ_SAY; Loop_Dizin < aday_süre && Boyut < KomutYorumlayıcı.girdi_satırı.length - 1; Loop_Dizin++) {
            if (aday[Loop_Dizin] == ' ' && Loop_Dizin != aday_süre - 1) KomutYorumlayıcı.girdi_satırı[Boyut++] = '\\';
            KomutYorumlayıcı.girdi_satırı[Boyut++] = aday[Loop_Dizin];
        }
        imleç_değer = Boyut; yeniden_denemek_değer();
    }
    static int kaçışıOku() {
        int başlangıçNoktası = Pano.milisaniye();
        while (Pano.milisaniye() - başlangıçNoktası < 80) { int bayt_veri = Pano.seriOku(); if (bayt_veri >= 0) return bayt_veri; Pano.ÖDEME_CPU(); }
        return -1;
    }
    static void kaçışDeğeri() {
        int ilkKonum = kaçışıOku(); if (ilkKonum != '[' && ilkKonum != 'O') return;
        int girdi_BAĞ_DEĞ_SAY = 0, Bitiş_konum = -1;
        for (int Loop_Dizin = 0; Loop_Dizin < 12; Loop_Dizin++) { int bayt_veri = kaçışıOku(); if (bayt_veri < 0) return; if (bayt_veri >= '0' && bayt_veri <= '9') girdi_BAĞ_DEĞ_SAY = girdi_BAĞ_DEĞ_SAY * 10 + bayt_veri - '0'; else { Bitiş_konum = bayt_veri; break; } }
        if (Bitiş_konum == 'A') hareketiKaydet(1);
        else if (Bitiş_konum == 'B') hareketiKaydet(-1);
        else if (Bitiş_konum == 'C') { imleç_değer = BACK_değer(imleç_değer); yeniden_denemek_değer(); }
        else if (Bitiş_konum == 'D') { imleç_değer = ön_kamera_değer(imleç_değer); yeniden_denemek_değer(); }
        else if (Bitiş_konum == 'H' || Bitiş_konum == '~' && (girdi_BAĞ_DEĞ_SAY == 1 || girdi_BAĞ_DEĞ_SAY == 7)) { imleç_değer = 0; yeniden_denemek_değer(); }
        else if (Bitiş_konum == 'F' || Bitiş_konum == '~' && (girdi_BAĞ_DEĞ_SAY == 4 || girdi_BAĞ_DEĞ_SAY == 8)) { imleç_değer = Boyut; yeniden_denemek_değer(); }
        else if (Bitiş_konum == '~' && girdi_BAĞ_DEĞ_SAY == 3 && imleç_değer < Boyut) {
            int Sonraki_konum = BACK_değer(imleç_değer); for (int Loop_Dizin = Sonraki_konum; Loop_Dizin < Boyut; Loop_Dizin++) KomutYorumlayıcı.girdi_satırı[Loop_Dizin - Sonraki_konum + imleç_değer] = KomutYorumlayıcı.girdi_satırı[Loop_Dizin]; Boyut -= Sonraki_konum - imleç_değer; yeniden_denemek_değer();
        }
        else if (Bitiş_konum == '~' && (girdi_BAĞ_DEĞ_SAY == 5 || girdi_BAĞ_DEĞ_SAY == 6)) Pano.uçbirim(girdi_BAĞ_DEĞ_SAY == 5 ? 5 : 6);
        else if (Bitiş_konum == '~' && girdi_BAĞ_DEĞ_SAY == 24 && komut_satırı) { KomutYorumlayıcı.uçbirim(true); }
    }
    static int Okuma() {
        if (!pencere_oturum.devamBaytınıOku) { Boyut = imleç_değer = Ara_değer = Start_pencere = 0; yatayKonumuGöster = false; }
        else { pencere_oturum.devamBaytınıOku = false; yeniden_denemek_değer(); } boolean Taşma = false;
        while (true) {
            int bayt_veri = Pano.seriOku(); if (bayt_veri == -4096) return -3;
            if (Pano.uçbirim(14) != 0) yeniden_denemek_değer(); if (bayt_veri < 0) { Pano.ÖDEME_CPU(); continue; }
            if (bayt_veri == 10 && KomutYorumlayıcı.Önceki_hat) { KomutYorumlayıcı.Önceki_hat = false; continue; } KomutYorumlayıcı.Önceki_hat = bayt_veri == 13;
            if (bayt_veri == 27) { kaçışDeğeri(); continue; }
            if (bayt_veri == 3) { UçbirimGirdiÇıktısı.Yazma("^C\n"); return -1; }
            if (bayt_veri == 4 && Boyut == 0 && komut_satırı) { if (Pano.uçbirim(2) != 0) KomutYorumlayıcı.uçbirim(true); return -1; }
            if (bayt_veri == 13 || bayt_veri == 10) { UçbirimGirdiÇıktısı.Karakterler(10); if (!Taşma) Ekleme_LOG(); return Taşma ? -2 : Boyut; }
            if (bayt_veri == 9 && komut_satırı) { Bitenler_değer(); continue; }
            if (bayt_veri == 1 || bayt_veri == 5) { imleç_değer = bayt_veri == 1 ? 0 : Boyut; yeniden_denemek_değer(); continue; }
            if (bayt_veri == 8 || bayt_veri == 127 || bayt_veri == 21) {
                if (bayt_veri == 21) { for (int Loop_Dizin = imleç_değer; Loop_Dizin < Boyut; Loop_Dizin++) KomutYorumlayıcı.girdi_satırı[Loop_Dizin - imleç_değer] = KomutYorumlayıcı.girdi_satırı[Loop_Dizin]; Boyut -= imleç_değer; imleç_değer = 0; }
                else if (imleç_değer > 0) { int değişiklikÖncesi = ön_kamera_değer(imleç_değer); for (int Loop_Dizin = imleç_değer; Loop_Dizin < Boyut; Loop_Dizin++) KomutYorumlayıcı.girdi_satırı[Loop_Dizin - imleç_değer + değişiklikÖncesi] = KomutYorumlayıcı.girdi_satırı[Loop_Dizin]; Boyut -= imleç_değer - değişiklikÖncesi; imleç_değer = değişiklikÖncesi; }
                yeniden_denemek_değer(); continue;
            }
            if (bayt_veri == 11) { Boyut = imleç_değer; yeniden_denemek_değer(); continue; }
            if (bayt_veri < 32 && bayt_veri != 9) continue;
            if (Boyut == KomutYorumlayıcı.girdi_satırı.length) { Taşma = true; continue; }
            for (int Loop_Dizin = Boyut; Loop_Dizin > imleç_değer; Loop_Dizin--) KomutYorumlayıcı.girdi_satırı[Loop_Dizin] = KomutYorumlayıcı.girdi_satırı[Loop_Dizin - 1];
            KomutYorumlayıcı.girdi_satırı[imleç_değer++] = bayt_veri; Boyut++;
            if (imleç_değer == Boyut && !yatayKonumuGöster && genişlikAralığı(0, Boyut) <= görünürGenişlik()) Pano.seriYaz(bayt_veri);
            else if (imleç_değer == Boyut) görünürSatırlar(); else yeniden_denemek_değer();
        }
    }
}
