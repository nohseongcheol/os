// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** UART UTF-8 komut_satırı. Alıntı, Backspace, Ctrl-U, Ctrl-C와 RAM 편집기를 제공한다. */
public final class KomutYorumlayıcı {
    static int[] girdi_satırı = new int[4096], belirteç_değer = new int[4096], başlangıçNoktası = new int[32], süre_değer = new int[32];
    static int[] Düzenlenen_içindekiler = new int[16384], Düzenle_ad = new int[63];
    static int belirteç_BAĞ_DEĞ_SAY, Düzenle_ad_süre, sonuç;
    static boolean Önceki_hat;
    static void özgünBayt(int değer) { Pano.seriYaz(değer); }
    static int girdi_satırını_oku() { return satır_düzenleyicisi.Okuma(); }
    static boolean bölü_işareti(int Boyut) {
        int konum = 0, sonlanış = 0; belirteç_BAĞ_DEĞ_SAY = 0;
        while (konum < Boyut) {
            while (konum < Boyut && (girdi_satırı[konum] == 32 || girdi_satırı[konum] == 9)) konum++;
            if (konum == Boyut) break;
            if (belirteç_BAĞ_DEĞ_SAY == 16) { UçbirimGirdiÇıktısı.Yazma("komut ayrıştırmak_değer: 인수가 너무 많습니다\n"); return false; }
            başlangıçNoktası[belirteç_BAĞ_DEĞ_SAY] = sonlanış; int Alıntı_değer = 0;
            while (konum < Boyut) {
                int değer = girdi_satırı[konum++];
                if (Alıntı_değer == 0 && (değer == 32 || değer == 9)) break;
                if (değer == Alıntı_değer) { Alıntı_değer = 0; continue; }
                if (Alıntı_değer == 0 && (değer == 39 || değer == 34)) { Alıntı_değer = değer; continue; }
                belirteç_değer[sonlanış++] = değer;
            }
            if (Alıntı_değer != 0) { UçbirimGirdiÇıktısı.Yazma("komut ayrıştırmak_değer: 따옴표가 닫히지 않았습니다\n"); return false; }
            süre_değer[belirteç_BAĞ_DEĞ_SAY] = sonlanış - başlangıçNoktası[belirteç_BAĞ_DEĞ_SAY]; belirteç_BAĞ_DEĞ_SAY++;
        }
        return true;
    }
    static boolean eşitMetin(int Dizin, String Word_SMS) {
        if (Dizin >= belirteç_BAĞ_DEĞ_SAY) return false;
        int konum_dizini=0;
        for (int sıraDizini=0; sıraDizini<Word_SMS.length(); sıraDizini++) {
            int kod_noktası=Word_SMS.charAt(sıraDizini);
            if (kod_noktası>=0xd800 && kod_noktası<=0xdbff && sıraDizini+1<Word_SMS.length()) kod_noktası=0x10000+((kod_noktası-0xd800)<<10)+Word_SMS.charAt(++sıraDizini)-0xdc00;
            int bayt_BAĞ_DEĞ_SAY=kod_noktası<128?1:kod_noktası<2048?2:kod_noktası<65536?3:4;
            for (int dizi_değer=bayt_BAĞ_DEĞ_SAY-1; dizi_değer>=0; dizi_değer--) {
                int değer=bayt_BAĞ_DEĞ_SAY==1?kod_noktası:dizi_değer==bayt_BAĞ_DEĞ_SAY-1?(bayt_BAĞ_DEĞ_SAY==2?0xc0:bayt_BAĞ_DEĞ_SAY==3?0xe0:0xf0)|(kod_noktası>>(6*dizi_değer)):0x80|((kod_noktası>>(6*dizi_değer))&63);
                if (konum_dizini>=süre_değer[Dizin] || belirteç_değer[başlangıçNoktası[Dizin]+konum_dizini++]!=değer) return false;
            }
        }
        return konum_dizini==süre_değer[Dizin];
    }
    static int yol(int Dizin) {
        if (Dizin >= belirteç_BAĞ_DEĞ_SAY) return -22;
        int sonuç = BellekDosyaları.yol_Start(süre_değer[Dizin]); if (sonuç < 0) return sonuç;
        for (int Loop_Dizin = 0; Loop_Dizin < süre_değer[Dizin]; Loop_Dizin++) {
            sonuç = BellekDosyaları.yol_bayt(Loop_Dizin, belirteç_değer[başlangıçNoktası[Dizin] + Loop_Dizin]); if (sonuç < 0) return sonuç;
        }
        return 0;
    }
    static void hata(int Dizin) { sonuç = 1; UçbirimGirdiÇıktısı.Yazma("hata "); UçbirimGirdiÇıktısı.sayı(Dizin); UçbirimGirdiÇıktısı.Karakterler(10); }
    static void Görünüm_değer() {
        if (belirteç_BAĞ_DEĞ_SAY != 2) { UçbirimGirdiÇıktısı.Yazma("사용법: cat dosya\n"); return; }
        int sonuç = yol(1); if (sonuç < 0) { hata(sonuç); return; }
        int dosya = BellekDosyaları.Aç(0); if (dosya < 0) { hata(dosya); return; }
        while (true) { int değer = BellekDosyaları.Okuma(dosya); if (değer == 256) break; if (değer < 0) { hata(değer); break; } özgünBayt(değer); }
        BellekDosyaları.Kapat(dosya); UçbirimGirdiÇıktısı.Karakterler(10);
    }
    static void Düzenle_değer() {
        if (belirteç_BAĞ_DEĞ_SAY != 2) { UçbirimGirdiÇıktısı.Yazma("사용법: edit dosya\n"); return; }
        int sonuç = yol(1); if (sonuç < 0) { hata(sonuç); return; }
        Düzenle_ad_süre = süre_değer[1];
        for (int Loop_Dizin = 0; Loop_Dizin < Düzenle_ad_süre; Loop_Dizin++) Düzenle_ad[Loop_Dizin] = belirteç_değer[başlangıçNoktası[1] + Loop_Dizin];
        UçbirimGirdiÇıktısı.Yazma("EDIT: dosya 내용을 바꿉니다. .은 보존, Ctrl-C는 취소합니다(enBüyükDeğer 16384바이트)\n");
        int Boyut = 0;
        while (true) {
            UçbirimGirdiÇıktısı.Yazma("edit> "); int artış_değer = girdi_satırını_oku();
            if (artış_değer < 0) { UçbirimGirdiÇıktısı.Yazma("EDIT CANCELLED\n"); return; }
            if (artış_değer == 1 && girdi_satırı[0] == '.') break;
            if (artış_değer + 1 > Düzenlenen_içindekiler.length - Boyut) { UçbirimGirdiÇıktısı.Yazma("EDIT CANCELLED: file too large\n"); return; }
            for (int Loop_Dizin = 0; Loop_Dizin < artış_değer; Loop_Dizin++) Düzenlenen_içindekiler[Boyut++] = girdi_satırı[Loop_Dizin];
            Düzenlenen_içindekiler[Boyut++] = 10;
        }
        BellekDosyaları.yol_Start(Düzenle_ad_süre);
        for (int Loop_Dizin = 0; Loop_Dizin < Düzenle_ad_süre; Loop_Dizin++) BellekDosyaları.yol_bayt(Loop_Dizin, Düzenle_ad[Loop_Dizin]);
        int dosya = BellekDosyaları.Aç(577); if (dosya < 0) { hata(dosya); return; }
        for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) BellekDosyaları.Yazma(dosya, Düzenlenen_içindekiler[Loop_Dizin]);
        BellekDosyaları.Kapat(dosya); UçbirimGirdiÇıktısı.Yazma("SAVED "); UçbirimGirdiÇıktısı.sayı(Boyut); UçbirimGirdiÇıktısı.Yazma("bayt_değer(주기억 dosya)\n");
    }
    static int onaltılık_değer(int değer) {
        if (değer >= '0' && değer <= '9') return değer - '0';
        if (değer >= 'a' && değer <= 'f') return değer - 'a' + 10;
        if (değer >= 'A' && değer <= 'F') return değer - 'A' + 10;
        return -1;
    }
    static void ikiliGirdiÇıktı(boolean değerYaz) {
        if (belirteç_BAĞ_DEĞ_SAY != 2) { UçbirimGirdiÇıktısı.Yazma("사용법: load dosya | hex dosya\n"); return; }
        int sonuç = yol(1); if (sonuç < 0) { hata(sonuç); return; }
        if (!değerYaz) {
            int dosya = BellekDosyaları.Aç(0); if (dosya < 0) { hata(dosya); return; }
            UçbirimGirdiÇıktısı.Yazma("HEX BEGIN "); UçbirimGirdiÇıktısı.sayı(BellekDosyaları.Boyut(dosya)); UçbirimGirdiÇıktısı.Karakterler(10);
            int girdi_BAĞ_DEĞ_SAY = 0;
            while (true) {
                int değer = BellekDosyaları.Okuma(dosya); if (değer < 0 || değer == 256) break;
                UçbirimGirdiÇıktısı.Karakterler("0123456789abcdef".charAt(değer >> 4)); UçbirimGirdiÇıktısı.Karakterler("0123456789abcdef".charAt(değer & 15));
                if (++girdi_BAĞ_DEĞ_SAY % 32 == 0) UçbirimGirdiÇıktısı.Karakterler(10);
            }
            if (girdi_BAĞ_DEĞ_SAY % 32 != 0) UçbirimGirdiÇıktısı.Karakterler(10);
            BellekDosyaları.Kapat(dosya); UçbirimGirdiÇıktısı.Yazma("HEX END\n"); return;
        }
        Düzenle_ad_süre = süre_değer[1];
        for (int Loop_Dizin = 0; Loop_Dizin < Düzenle_ad_süre; Loop_Dizin++) Düzenle_ad[Loop_Dizin] = belirteç_değer[başlangıçNoktası[1] + Loop_Dizin];
        UçbirimGirdiÇıktısı.Yazma("LOAD: 두 자리씩 십육진수를 입력하세요. .은 보존, Ctrl-C는 취소합니다\n");
        int Boyut = 0;
        while (true) {
            UçbirimGirdiÇıktısı.Yazma("hex> "); int artış_değer = girdi_satırını_oku();
            if (artış_değer < 0) { UçbirimGirdiÇıktısı.Yazma("LOAD CANCELLED\n"); return; }
            if (artış_değer == 1 && girdi_satırı[0] == '.') break;
            int ön_kamera_değer = -1;
            for (int Loop_Dizin = 0; Loop_Dizin < artış_değer; Loop_Dizin++) {
                if (girdi_satırı[Loop_Dizin] == 32 || girdi_satırı[Loop_Dizin] == 9) continue;
                int değer = onaltılık_değer(girdi_satırı[Loop_Dizin]);
                if (değer < 0 || Boyut >= Düzenlenen_içindekiler.length) { UçbirimGirdiÇıktısı.Yazma("LOAD CANCELLED: 십육진수가 잘못되었거나 파일이 너무 큽니다\n"); return; }
                if (ön_kamera_değer < 0) ön_kamera_değer = değer; else { Düzenlenen_içindekiler[Boyut++] = ön_kamera_değer * 16 + değer; ön_kamera_değer = -1; }
            }
            if (ön_kamera_değer >= 0) { UçbirimGirdiÇıktısı.Yazma("LOAD CANCELLED: 한 바이트를 이루는 두 자리가 필요합니다\n"); return; }
        }
        BellekDosyaları.yol_Start(Düzenle_ad_süre);
        for (int Loop_Dizin = 0; Loop_Dizin < Düzenle_ad_süre; Loop_Dizin++) BellekDosyaları.yol_bayt(Loop_Dizin, Düzenle_ad[Loop_Dizin]);
        int dosya = BellekDosyaları.Aç(577); if (dosya < 0) { hata(dosya); return; }
        for (int Loop_Dizin = 0; Loop_Dizin < Boyut; Loop_Dizin++) BellekDosyaları.Yazma(dosya, Düzenlenen_içindekiler[Loop_Dizin]);
        BellekDosyaları.Kapat(dosya); UçbirimGirdiÇıktısı.Yazma("LOADED "); UçbirimGirdiÇıktısı.sayı(Boyut); UçbirimGirdiÇıktısı.Yazma("bayt_değer(주기억 dosya)\n");
    }
    static int araçlar(int Dizin) {
        return araç_girdi(Dizin, 1);
    }
    static int araç_girdi(int Dizin, int çalıştır) {
        if (belirteç_BAĞ_DEĞ_SAY - çalıştır > 8) return -22;
        Pano.argümanlarıHazırla(belirteç_BAĞ_DEĞ_SAY - çalıştır);
        for (int ilkVeri = çalıştır; ilkVeri < belirteç_BAĞ_DEĞ_SAY; ilkVeri++) {
            if (süre_değer[ilkVeri] > 255) return -36;
            for (int Loop_Dizin = 0; Loop_Dizin < süre_değer[ilkVeri]; Loop_Dizin++) Pano.bağımsız_değişken_bayt(ilkVeri - çalıştır, Loop_Dizin, belirteç_değer[başlangıçNoktası[ilkVeri] + Loop_Dizin]);
        }
        return Dizin == -2 ? Pano.linuxDosyasınıÇalıştır() : Dizin < 0 ? Pano.yürütmek_kullanıcı_Dosya() : Pano.çalıştırma_kullanıcı_program(Dizin);
    }
    static int PYTHON_paket_iş() {
        if (belirteç_BAĞ_DEĞ_SAY > 8) return -22;
        Pano.argümanlarıHazırla(belirteç_BAĞ_DEĞ_SAY);
        String yol = "/lib/paket_iş.py";
        // Java 문자열을 셸의 UTF-8 bağımsız_değişkenler 버퍼에 기록한다.
        int konum_dizini = 0;
        for (int sıraDizini = 0; sıraDizini < yol.length(); sıraDizini++) {
            int karakter_değer = yol.charAt(sıraDizini);
            if (karakter_değer < 128) Pano.bağımsız_değişken_bayt(0, konum_dizini++, karakter_değer);
            else { Pano.bağımsız_değişken_bayt(0, konum_dizini++, 0xe0 | (karakter_değer >> 12)); Pano.bağımsız_değişken_bayt(0, konum_dizini++, 0x80 | ((karakter_değer >> 6) & 63)); Pano.bağımsız_değişken_bayt(0, konum_dizini++, 0x80 | (karakter_değer & 63)); }
        }
        for (int sıraDizini = 1; sıraDizini < belirteç_BAĞ_DEĞ_SAY; sıraDizini++) {
            if (süre_değer[sıraDizini] > 255) return -36;
            for (int karakter_değer = 0; karakter_değer < süre_değer[sıraDizini]; karakter_değer++) Pano.bağımsız_değişken_bayt(sıraDizini, karakter_değer, belirteç_değer[başlangıçNoktası[sıraDizini] + karakter_değer]);
        }
        return Pano.çalıştırma_kullanıcı_program(12);
    }
    static int yürütme_biçim() {
        int işlenenDeğer = yol(0); if (işlenenDeğer < 0) return işlenenDeğer;
        int dosya = BellekDosyaları.Aç(0); if (dosya < 0) return dosya;
        int ilkVeri = BellekDosyaları.Okuma(dosya), bayt_veri = BellekDosyaları.Okuma(dosya), kod_noktası = BellekDosyaları.Okuma(dosya), sondakiDeğer = BellekDosyaları.Okuma(dosya);
        BellekDosyaları.Kapat(dosya);
        if (ilkVeri == 127 && bayt_veri == 'E' && kod_noktası == 'L' && sondakiDeğer == 'F') return 1;
        if (ilkVeri == 'P' && bayt_veri == 'K' && kod_noktası == 3 && sondakiDeğer == 4) return 2;
        return 0;
    }
    static int örneğiÇalıştır(int Dizin, String bağımsız_değişkenler) {
        Pano.argümanlarıHazırla(1);
        for (int Loop_Dizin = 0; Loop_Dizin < bağımsız_değişkenler.length(); Loop_Dizin++) Pano.bağımsız_değişken_bayt(0, Loop_Dizin, bağımsız_değişkenler.charAt(Loop_Dizin));
        return Pano.çalıştırma_kullanıcı_program(Dizin);
    }
    static void SMS_bayt(int dosya, int değer) { BellekDosyaları.Yazma(dosya, değer); }
    static void statik_Dosya(String İsim, String içerik_değer) {
        // paket_iş 파일명은 ASCII. dosya 내용은 UTF-8로 저장한다.
        BellekDosyaları.yol_Start(İsim.length());
        for (int Loop_Dizin = 0; Loop_Dizin < İsim.length(); Loop_Dizin++) BellekDosyaları.yol_bayt(Loop_Dizin, İsim.charAt(Loop_Dizin));
        int dosya = BellekDosyaları.Aç(193); if (dosya < 0) return;
        for (int Loop_Dizin = 0; Loop_Dizin < içerik_değer.length(); Loop_Dizin++) {
            int kod_noktası = içerik_değer.charAt(Loop_Dizin);
            if (kod_noktası >= 0xd800 && kod_noktası <= 0xdbff && Loop_Dizin + 1 < içerik_değer.length()) kod_noktası = 0x10000 + ((kod_noktası - 0xd800) << 10) + içerik_değer.charAt(++Loop_Dizin) - 0xdc00;
            if (kod_noktası < 128) SMS_bayt(dosya, kod_noktası);
            else {
                int sayı = kod_noktası < 2048 ? 2 : kod_noktası < 65536 ? 3 : 4;
                SMS_bayt(dosya, (sayı == 2 ? 0xc0 : sayı == 3 ? 0xe0 : 0xf0) | (kod_noktası >> (6 * (sayı - 1))));
                for (int girdi_BAĞ_DEĞ_SAY = sayı - 1; girdi_BAĞ_DEĞ_SAY > 0; girdi_BAĞ_DEĞ_SAY--) SMS_bayt(dosya, 0x80 | ((kod_noktası >> (6 * (girdi_BAĞ_DEĞ_SAY - 1))) & 63));
            }
        }
        BellekDosyaları.Kapat(dosya);
    }
    static void hangılYardımı() {
        UçbirimGirdiÇıktısı.Yazma("F9 veya Shift+Space ile Türkçe girişe geçebilirsiniz.\n");
        UçbirimGirdiÇıktısı.Yazma("  [TR] keyboard; [EN] ASCII\n");
        UçbirimGirdiÇıktısı.Yazma("  i → ı\n");
        UçbirimGirdiÇıktısı.Yazma("  F9: EN ↔ tr | Ctrl+Shift+V: UTF-8\n");
        UçbirimGirdiÇıktısı.Yazma("  Ctrl+Shift+U: Unicode hex → Enter | Right Alt: AltGr\n");
        UçbirimGirdiÇıktısı.Yazma("  help input | vi: i ... Esc :wq | Ctrl+Shift+T: + terminal\n");
    }
    static int örnekYolu(String İsim) {
        int bayt_BAĞ_DEĞ_SAY = 0;
        for (int Loop_Dizin = 0; Loop_Dizin < İsim.length(); Loop_Dizin++) { int kod_noktası = İsim.charAt(Loop_Dizin); if (kod_noktası >= 0xd800 && kod_noktası <= 0xdfff) return -22; bayt_BAĞ_DEĞ_SAY += kod_noktası < 128 ? 1 : kod_noktası < 2048 ? 2 : 3; }
        int işlenenDeğer = BellekDosyaları.yol_Start(bayt_BAĞ_DEĞ_SAY); if (işlenenDeğer < 0) return işlenenDeğer;
        int konum_dizini = 0;
        for (int Loop_Dizin = 0; Loop_Dizin < İsim.length(); Loop_Dizin++) {
            int kod_noktası = İsim.charAt(Loop_Dizin);
            if (kod_noktası < 128) BellekDosyaları.yol_bayt(konum_dizini++, kod_noktası);
            else if (kod_noktası < 2048) { BellekDosyaları.yol_bayt(konum_dizini++, 0xc0 | (kod_noktası >> 6)); BellekDosyaları.yol_bayt(konum_dizini++, 0x80 | (kod_noktası & 63)); }
            else { BellekDosyaları.yol_bayt(konum_dizini++, 0xe0 | (kod_noktası >> 12)); BellekDosyaları.yol_bayt(konum_dizini++, 0x80 | ((kod_noktası >> 6) & 63)); BellekDosyaları.yol_bayt(konum_dizini++, 0x80 | (kod_noktası & 63)); }
        }
        return 0;
    }
    static int örnekDizin(String İsim) {
        int işlenenDeğer = örnekYolu(İsim); if (işlenenDeğer < 0) return işlenenDeğer;
        işlenenDeğer = BellekDosyaları.açmak_dizin(); return işlenenDeğer == -17 ? 0 : işlenenDeğer;
    }
    static int örnekDosya(String İsim, String veri) {
        int işlenenDeğer = örnekYolu(İsim); if (işlenenDeğer < 0) return işlenenDeğer;
        int dosya = BellekDosyaları.Aç(193); if (dosya == -17) return 0; if (dosya < 0) return dosya;
        for (int Loop_Dizin = 0; Loop_Dizin < veri.length(); Loop_Dizin += 2) {
            işlenenDeğer = BellekDosyaları.Yazma(dosya, onaltılık_değer(veri.charAt(Loop_Dizin)) * 16 + onaltılık_değer(veri.charAt(Loop_Dizin + 1)));
            if (işlenenDeğer < 0) { BellekDosyaları.Kapat(dosya); return işlenenDeğer; }
        }
        return BellekDosyaları.Kapat(dosya);
    }
    static void yardım_göster() {
        Sistem_araç.yardım_göster();
        UçbirimGirdiÇıktısı.Yazma("sshd / SSH start|stop|status: SSH :22 (user, 장치별 parola_değer)\n");
        UçbirimGirdiÇıktısı.Yazma("vncd / uzak_monitör start|stop|status: VNC :5900 (장치별 parola_değer)\n");
        UçbirimGirdiÇıktısı.Yazma("SSH는 기존 콘솔 공유. RDP 서버는 아직 지원하지 않습니다.\n");
        UçbirimGirdiÇıktısı.Yazma("help info pwd cd ls mkdir rmdir touch cp mv rm cat edit vi echo clear\n");
        UçbirimGirdiÇıktısı.Yazma("wc grep head tail tee env export unset history sh source true false exit\n");
        UçbirimGirdiÇıktısı.Yazma("Syntax: quotes, backslash, $NAME ${NAME} $? ; && || | < > >>\n");
        UçbirimGirdiÇıktısı.Yazma("terminal / F12: GUI terminal; arrows/history/Tab; pipes <= 16384 bytes\n");
        UçbirimGirdiÇıktısı.Yazma("köşeDeğeri + sol 버튼 sürüklemek_değer: uçbirim Boyut değiştirmek_değer; terminal size: SÜTUN_değer/SATIR_değer\n");
        UçbirimGirdiÇıktısı.Yazma("Ctrl+Shift+T: new terminal (max 4); F6: switch; drag title / X: close\n");
        UçbirimGirdiÇıktısı.Yazma("vi FILE: i to insert; Esc then :wq to save and quit\n");
        UçbirimGirdiÇıktısı.Yazma("load FILE | hex FILE | run FILE [ARGS] | ./FILE [ARGS] (ELF header, no suffix needed)\n");
        UçbirimGirdiÇıktısı.Yazma("run --linux FILE [ARGS]: limited static ARM64 Linux syscall ABI\n");
        UçbirimGirdiÇıktısı.Yazma("javac FILE.java | java CLASS [ARGS] (jkoros Java subset, not OpenJDK)\n");
        UçbirimGirdiÇıktısı.Yazma("java -jar FILE.jar | ./FILE.jar [ARGS] (JVM subset)\n");
        UçbirimGirdiÇıktısı.Yazma("jaot FILE.class|FILE.jar -o FILE.elf (static Java subset to native ARM64)\n");
        UçbirimGirdiÇıktısı.Yazma("cc FILE.c -o FILE.elf | ftpd start|stop|status (TCP/SLIP)\n");
        UçbirimGirdiÇıktısı.Yazma("python FILE.py | python -c 'CODE' (MicroPython)\n");
        UçbirimGirdiÇıktısı.Yazma("pip install NAME[==VERSION] | pip list | pip uninstall NAME\n");
        UçbirimGirdiÇıktısı.Yazma("pip: MicroPython kaynak_ağaç yükle_değer; konak --network --pip gerekenDeğer; /lib는 RAM\n");
        UçbirimGirdiÇıktısı.Yazma("gui | run cpp | net test | tasks | selftest | samples\n");
        UçbirimGirdiÇıktısı.Yazma("C: guest TinyCC; C++: host SDK. RAM files disappear on reboot.\n");
        UçbirimGirdiÇıktısı.Yazma("/example/java /example/c /example/python: examples ready at boot\n");
        UçbirimGirdiÇıktısı.Yazma("example java|c|python: restore missing examples (keeps existing files)\n");
        hangılYardımı();
    }
    static void uçbirim(boolean geçişYapıldıMı) {
        if (geçişYapıldıMı && Pano.uçbirim(2) != 0) { Pano.uçbirim(0); UçbirimGirdiÇıktısı.Yazma("TERMINAL CLOSED\n"); }
        else if (Pano.uçbirim(1) < 0) hata(-19);
        else UçbirimGirdiÇıktısı.Yazma("TERMINAL READY — tr terminal\nhelp: commands; F12: close; PgUp/PgDn: scroll\n");
    }
    static void komut() {
        if (belirteç_BAĞ_DEĞ_SAY == 0) return;
        if (Sistem_araç.yürütmek_komut()) return;
        if (eşitMetin(0,"sshd") || eşitMetin(0,"SSH") || eşitMetin(0,"vncd") || eşitMetin(0,"uzak_monitör")) {
            int Tip_değer=eşitMetin(0,"vncd")||eşitMetin(0,"uzak_monitör")?1:0;
            int Eylem=eşitMetin(1,"start")||eşitMetin(1,"çalıştır")?1:eşitMetin(1,"stop")||eşitMetin(1,"Durdur")?0:2;
            int Durum_değer=Pano.gölge_kullanım(Tip_değer,Eylem);
            if(Durum_değer<0)hata(Durum_değer);else UçbirimGirdiÇıktısı.Yazma(Pano.gölge_kullanım(Tip_değer,2)>0?"RUNNING\n":"STOPPED\n");return;
        }
        if (eşitMetin(0, "help") || eşitMetin(0, "h")) { if (eşitMetin(1, "ko") || eşitMetin(1, "input")) hangılYardımı(); else yardım_göster(); }
        else if (eşitMetin(0, "info") || eşitMetin(0, "i")) Çekirdek.msinfo32_exe();
        else if (eşitMetin(0, "pwd")) { BellekDosyaları.geçerli_yazma(); UçbirimGirdiÇıktısı.Karakterler(10); }
        else if (eşitMetin(0, "cd")) {
            int işlenenDeğer;
            if (belirteç_BAĞ_DEĞ_SAY == 1) { BellekDosyaları.yol_Start(1); işlenenDeğer = BellekDosyaları.yol_bayt(0, '/'); } else işlenenDeğer = belirteç_BAĞ_DEĞ_SAY == 2 ? yol(1) : -22;
            if (işlenenDeğer >= 0) işlenenDeğer = BellekDosyaları.değiştirmek_dizin(); if (işlenenDeğer < 0) hata(işlenenDeğer);
        }
        else if (eşitMetin(0, "ls") || eşitMetin(0, "f")) {
            int bağımsız_değişken_Dizin = eşitMetin(1, "-l") ? 2 : 1, işlenenDeğer;
            if (belirteç_BAĞ_DEĞ_SAY == bağımsız_değişken_Dizin) { BellekDosyaları.yol_Start(1); işlenenDeğer = BellekDosyaları.yol_bayt(0, '.'); } else işlenenDeğer = belirteç_BAĞ_DEĞ_SAY == bağımsız_değişken_Dizin + 1 ? yol(bağımsız_değişken_Dizin) : -22;
            if (işlenenDeğer >= 0) işlenenDeğer = BellekDosyaları.yolGirdileri(); if (işlenenDeğer < 0) hata(işlenenDeğer);
        }
        else if (eşitMetin(0, "mkdir") || eşitMetin(0, "rmdir") || eşitMetin(0, "touch")) kabuk_Araçlar.Dosya_iş(eşitMetin(0, "mkdir") ? "mkdir" : eşitMetin(0, "rmdir") ? "rmdir" : "touch");
        else if (eşitMetin(0, "cp") || eşitMetin(0, "mv")) kabuk_Araçlar.örnek_değer(eşitMetin(0, "mv"));
        else if (eşitMetin(0, "cat")) kabuk_Araçlar.Görünüm_değer();
        else if (eşitMetin(0, "wc")) kabuk_Araçlar.sayımDeğeri();
        else if (eşitMetin(0, "grep")) kabuk_Araçlar.BUL_girdi();
        else if (eşitMetin(0, "head") || eşitMetin(0, "tail")) kabuk_Araçlar.başDeğeri(eşitMetin(0, "tail"));
        else if (eşitMetin(0, "tee")) kabuk_Araçlar.yazma_Birlikte();
        else if (eşitMetin(0, "env")) kabuk_söz_dizimi.şov_ortam();
        else if (eşitMetin(0, "export") || eşitMetin(0, "unset")) {
            if (belirteç_BAĞ_DEĞ_SAY == 1) kabuk_söz_dizimi.şov_ortam();
            for (int Loop_Dizin = 1; Loop_Dizin < belirteç_BAĞ_DEĞ_SAY; Loop_Dizin++) { int işlenenDeğer = kabuk_söz_dizimi.ortam_Ayarlar(Loop_Dizin, eşitMetin(0, "unset")); if (işlenenDeğer != 0) { sonuç = işlenenDeğer; UçbirimGirdiÇıktısı.Yazma("komut ayrıştırmak_değer: değişken_değer 이름이 잘못되었거나 예약된 이름이거나 ortam 공간이 가득 찼습니다\n"); } }
        }
        else if (eşitMetin(0, "sh") || eşitMetin(0, "source")) kabuk_söz_dizimi.yürütmek_Dosya();
        else if (eşitMetin(0, "true")) sonuç = 0;
        else if (eşitMetin(0, "false")) sonuç = 1;
        else if (eşitMetin(0, "history")) satır_düzenleyicisi.şov_LOG();
        else if (eşitMetin(0, "exit")) {
            if (kabuk_söz_dizimi.derinlikDeğeri > 0) { sonuç = belirteç_BAĞ_DEĞ_SAY == 1 ? kabuk_söz_dizimi.Durum_değer : kabuk_Araçlar.rakam_değer(1); if (sonuç < 0 || sonuç > 255) sonuç = 2; kabuk_söz_dizimi.betik_Bitiş = true; }
            else if (Pano.uçbirim(2) != 0) uçbirim(true);
            else UçbirimGirdiÇıktısı.Yazma("Use Ctrl+A then X to stop QEMU.\n");
        }
        else if (eşitMetin(0, "edit")) Düzenle_değer();
        else if (eşitMetin(0, "load") || eşitMetin(0, "hex")) ikiliGirdiÇıktı(eşitMetin(0, "load"));
        else if (eşitMetin(0, "rm")) {
            if (belirteç_BAĞ_DEĞ_SAY < 2) { sonuç = 2; UçbirimGirdiÇıktısı.Yazma("사용법: rm dosya...\n"); }
            for (int Loop_Dizin = 1; Loop_Dizin < belirteç_BAĞ_DEĞ_SAY; Loop_Dizin++) { int işlenenDeğer = yol(Loop_Dizin); if (işlenenDeğer == 0) işlenenDeğer = BellekDosyaları.silmek_girdi(); if (işlenenDeğer < 0) hata(işlenenDeğer); }
        }
        else if (eşitMetin(0, "echo")) {
            int Start_konum = eşitMetin(1, "-n") ? 2 : 1;
            for (int ilkVeri = Start_konum; ilkVeri < belirteç_BAĞ_DEĞ_SAY; ilkVeri++) { if (ilkVeri > Start_konum) UçbirimGirdiÇıktısı.Karakterler(32); for (int Loop_Dizin = 0; Loop_Dizin < süre_değer[ilkVeri]; Loop_Dizin++) Pano.seriYaz(belirteç_değer[başlangıçNoktası[ilkVeri] + Loop_Dizin]); }
            if (Start_konum == 1) UçbirimGirdiÇıktısı.Karakterler(10);
        }
        else if (eşitMetin(0, "clear")) UçbirimGirdiÇıktısı.Yazma("\u001b[2J\u001b[H");
        else if (eşitMetin(0, "javac") || eşitMetin(0, "java") || eşitMetin(0, "python") || eşitMetin(0, "pip")) {
            int işlenenDeğer = eşitMetin(0, "pip") ? PYTHON_paket_iş() : araçlar(eşitMetin(0, "javac") ? 10 : eşitMetin(0, "java") ? 11 : 12); sonuç = işlenenDeğer == -1005 ? -1005 : işlenenDeğer < 0 ? 126 : işlenenDeğer;
            if (işlenenDeğer != -1005 && !kabuk_söz_dizimi.bağlanıyorMu) { UçbirimGirdiÇıktısı.Yazma("exit "); UçbirimGirdiÇıktısı.sayı(işlenenDeğer); UçbirimGirdiÇıktısı.Karakterler(10); }
        }
        else if (eşitMetin(0, "vi")) { int işlenenDeğer = araçlar(13); sonuç = işlenenDeğer == -1005 ? -1005 : işlenenDeğer < 0 ? 126 : işlenenDeğer; }
        else if (eşitMetin(0, "cc") || eşitMetin(0, "tcc")) { int işlenenDeğer = araçlar(15); sonuç = işlenenDeğer < 0 ? 126 : işlenenDeğer; if (!kabuk_söz_dizimi.bağlanıyorMu) { UçbirimGirdiÇıktısı.Yazma("exit "); UçbirimGirdiÇıktısı.sayı(işlenenDeğer); UçbirimGirdiÇıktısı.Karakterler(10); } }
        else if (eşitMetin(0, "jaot")) { int işlenenDeğer = araçlar(16); sonuç = işlenenDeğer < 0 ? 126 : işlenenDeğer; if (!kabuk_söz_dizimi.bağlanıyorMu) { UçbirimGirdiÇıktısı.Yazma("exit "); UçbirimGirdiÇıktısı.sayı(işlenenDeğer); UçbirimGirdiÇıktısı.Karakterler(10); } }
        else if (eşitMetin(0, "terminal")) {
            if (eşitMetin(1, "size")) { int Boyut = Pano.uçbirim(13); UçbirimGirdiÇıktısı.Yazma("TERMINAL SIZE "); UçbirimGirdiÇıktısı.sayı(Boyut & 65535); UçbirimGirdiÇıktısı.Karakterler('x'); UçbirimGirdiÇıktısı.sayı(Boyut >>> 16); UçbirimGirdiÇıktısı.Karakterler(10); }
            else uçbirim(false);
        }
        else if (eşitMetin(0, "gui") || eşitMetin(0, "v")) { Pano.uçbirim(9); Masaüstü.yürütmek_komut(); }
        else if (eşitMetin(0, "c")) Çekirdek.test_C();
        else if (eşitMetin(0, "tasks") || eşitMetin(0, "t")) Çekirdek.test_Tasks();
        else if (eşitMetin(0, "g")) Çekirdek.ekran();
        else if (eşitMetin(0, "selftest") || eşitMetin(0, "u")) Çekirdek.kullanıcıProgramlarınıSına();
        else if (eşitMetin(0, "e") || (eşitMetin(0, "run") && eşitMetin(1, "cpp"))) {
            int işlenenDeğer = Pano.çalıştırma_kullanıcı_program(0); if (işlenenDeğer == 0) UçbirimGirdiÇıktısı.Yazma("ELF DEMO PASS\n"); else hata(işlenenDeğer);
        }
        else if (eşitMetin(0, "run")) { int işlenenDeğer = eşitMetin(1, "--linux") ? araç_girdi(-2, 2) : araçlar(-1); sonuç = işlenenDeğer == -1005 ? -1005 : işlenenDeğer < 0 ? 126 : işlenenDeğer; if (işlenenDeğer != -1005 && !kabuk_söz_dizimi.bağlanıyorMu) { UçbirimGirdiÇıktısı.Yazma("exit "); UçbirimGirdiÇıktısı.sayı(işlenenDeğer); UçbirimGirdiÇıktısı.Karakterler(10); } }
        else if (eşitMetin(0, "n") || (eşitMetin(0, "net") && eşitMetin(1, "test"))) Çekirdek.test_Ağ();
        else if (eşitMetin(0, "ftpd")) {
            if (eşitMetin(1, "start")) { int işlenenDeğer = Pano.dosya_aktarımı_hizmet(1); if (işlenenDeğer < 0) hata(işlenenDeğer); else { UçbirimGirdiÇıktısı.Yazma("FTP listening "); Sistem_araç.yazma_ADRES(Pano.ağ_Durum(0,0)); UçbirimGirdiÇıktısı.Yazma(":21 (SLIP / anonymous / RAM)\n"); } }
            else if (eşitMetin(1, "stop")) { Pano.dosya_aktarımı_hizmet(0); UçbirimGirdiÇıktısı.Yazma("FTP stopped\n"); }
            else UçbirimGirdiÇıktısı.Yazma(Pano.dosya_aktarımı_hizmet(2) != 0 ? "FTP running\n" : "FTP stopped; ftpd start | stop | status\n");
        }
        else if (eşitMetin(0, "samples")) { paket_iş.Hazırlan(); UçbirimGirdiÇıktısı.Yazma("SAMPLES READY (existing files kept)\n"); }
        else if (eşitMetin(0, "example")) {
            int Dil = eşitMetin(1, "java") ? 0 : eşitMetin(1, "c") ? 1 : eşitMetin(1, "python") ? 2 : -1;
            if (belirteç_BAĞ_DEĞ_SAY != 2 || Dil < 0) UçbirimGirdiÇıktısı.Yazma("example java|c|python: metinÇıktısı, dosya, 네트워크, 그래픽, Java Swing Pencere örnek\n");
            else { int işlenenDeğer = ÖrnekPaketi.yükle_değer(Dil); if (işlenenDeğer < 0) { hata(işlenenDeğer); if (işlenenDeğer == -28) UçbirimGirdiÇıktısı.Yazma("RAM full: remove unused files, then retry example\n"); } else UçbirimGirdiÇıktısı.Yazma("EXAMPLES READY /example (existing files kept)\n"); }
        }
        else {
            int biçim_değer = yürütme_biçim();
            if (biçim_değer == 1 || biçim_değer == 2) {
                int işlenenDeğer = araç_girdi(biçim_değer == 1 ? -1 : 14, 0); sonuç = işlenenDeğer == -1005 ? -1005 : işlenenDeğer < 0 ? 126 : işlenenDeğer;
                if (işlenenDeğer != -1005 && !kabuk_söz_dizimi.bağlanıyorMu) { UçbirimGirdiÇıktısı.Yazma("exit "); UçbirimGirdiÇıktısı.sayı(işlenenDeğer); UçbirimGirdiÇıktısı.Karakterler(10); }
            } else if (biçim_değer == 0) { sonuç = 126; UçbirimGirdiÇıktısı.Yazma("실행할 sayı 없습니다: ELF 또는 JAR 머리부가 필요합니다\n"); }
            else { sonuç = 127; UçbirimGirdiÇıktısı.Yazma("Unknown command. help: commands\n"); }
        }
    }
    public static void yürütmek_komut() {
        paket_iş.Hazırlan();
        for (int Dil = 0; Dil < 3; Dil++) { int işlenenDeğer = ÖrnekPaketi.yükle_değer(Dil); if (işlenenDeğer < 0) hata(işlenenDeğer); }
        yardım_göster();
        while (true) {
            pencere_oturum.işlem_değer_girdi(); if (pencere_oturum.özgeçmiş_yürütme()) continue;
            if (!pencere_oturum.devamBaytınıOku) UçbirimGirdiÇıktısı.Yazma("jkoros-native> "); satır_düzenleyicisi.komut_satırı = true; Pano.uzak_bekle(1); int Boyut = girdi_satırını_oku(); Pano.uzak_bekle(0); satır_düzenleyicisi.komut_satırı = false;
            if (Boyut == -3) continue;
            if (Boyut == -2) UçbirimGirdiÇıktısı.Yazma("komut ayrıştırmak_değer: 명령줄이 너무 깁니다\n");
            if (Boyut >= 0) { kabuk_söz_dizimi.betik_Bitiş = false; kabuk_söz_dizimi.yürütmek_komut(girdi_satırı, 0, Boyut, 0); } else kabuk_söz_dizimi.Durum_değer = 130;
            Pano.Bitiş_uzak_komut(kabuk_söz_dizimi.Durum_değer);
            satır_düzenleyicisi.Boyut = satır_düzenleyicisi.imleç_değer = satır_düzenleyicisi.Start_pencere = 0;
        }
    }
}
