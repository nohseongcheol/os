// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 단일 kullanıcı_alanı 과정의 파일서술자와 열린 dosya 기술을 분리한다. çağrıYap 번호는 POSIX ABI 문서에 기록한다. */
public final class Dosya_tanımlayıcı_yönetici {
    static final int tanımlayıcıSınırı = 32;
    static final int R_W_bayrak = 2, açmak_girdi = 64, yalnızcaYoksaOluştur = 128, takas_içindekiler = 512;
    static final int devamBaytıEkle = 1024, beklemedenGeç = 2048, çalıştırmadaKapat = 524288;
    static int[] açık_sap = new int[tanımlayıcıSınırı], küme_tanımlayıcı = new int[tanımlayıcıSınırı];
    static int[] Tip_değer = new int[tanımlayıcıSınırı], hedef = new int[tanımlayıcıSınırı];
    static int[] Dosya_konum = new int[tanımlayıcıSınırı], açık_Ayarlar = new int[tanımlayıcıSınırı], Başvuru_BAĞ_DEĞ_SAY = new int[tanımlayıcıSınırı];
    static int[] ağ_sap = new int[tanımlayıcıSınırı], alımZamanAşımıMilisaniye = new int[tanımlayıcıSınırı];
    static int[] yol_ad = new int[64], devir_veri = new int[1024];

    static int BUL_tanımlayıcı(int Dosya_tanımlayıcı) {
        if (Dosya_tanımlayıcı < 0 || Dosya_tanımlayıcı >= tanımlayıcıSınırı) return -9;
        return açık_sap[Dosya_tanımlayıcı] - 1;
    }
    static int boş_tanımlayıcı(int çalıştır) {
        for (int Dizin = çalıştır; Dizin < tanımlayıcıSınırı; Dizin++) if (açık_sap[Dizin] == 0) return Dizin;
        return -24;
    }
    static int boş_sap() {
        for (int Dizin = 0; Dizin < tanımlayıcıSınırı; Dizin++) if (Başvuru_BAĞ_DEĞ_SAY[Dizin] == 0) return Dizin;
        return -24;
    }
    static int Bağlan(int tanımlayıcı_girdi, int tanımlayıcı_değer_a78cee47, int Dosya_Tip, int Dosya_hedef, int Ayarlar) {
        açık_sap[tanımlayıcı_girdi] = tanımlayıcı_değer_a78cee47 + 1; küme_tanımlayıcı[tanımlayıcı_girdi] = (Ayarlar & çalıştırmadaKapat) != 0 ? 1 : 0;
        Tip_değer[tanımlayıcı_değer_a78cee47] = Dosya_Tip; hedef[tanımlayıcı_değer_a78cee47] = Dosya_hedef; Başvuru_BAĞ_DEĞ_SAY[tanımlayıcı_değer_a78cee47] = 1;
        açık_Ayarlar[tanımlayıcı_değer_a78cee47] = Ayarlar & (3 | devamBaytıEkle | beklemedenGeç); Dosya_konum[tanımlayıcı_değer_a78cee47] = 0;
        ağ_sap[tanımlayıcı_değer_a78cee47] = 0; alımZamanAşımıMilisaniye[tanımlayıcı_değer_a78cee47] = 0;
        return tanımlayıcı_girdi;
    }
    static void Start_işlem() {
        TEMİZ_işlem();
        for (int Dizin = 0; Dizin < 3; Dizin++) Bağlan(Dizin, Dizin, 1, Dizin, Dizin == 0 ? 0 : 1);
    }
    static void TEMİZ_işlem() {
        for (int Dizin = 0; Dizin < tanımlayıcıSınırı; Dizin++) if (açık_sap[Dizin] != 0) Kapat_Dosya(Dizin);
    }
    static int Kapat_Dosya(int tanımlayıcı_girdi) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return -9;
        açık_sap[tanımlayıcı_girdi] = 0; küme_tanımlayıcı[tanımlayıcı_girdi] = 0;
        Başvuru_BAĞ_DEĞ_SAY[tanımlayıcı_değer_a78cee47]--;
        if (Başvuru_BAĞ_DEĞ_SAY[tanımlayıcı_değer_a78cee47] == 0) {
            if (Tip_değer[tanımlayıcı_değer_a78cee47] == 2) Bellek_dosya_sistemi.açık_BAĞ_DEĞ_SAY[hedef[tanımlayıcı_değer_a78cee47]]--;
            if (Tip_değer[tanımlayıcı_değer_a78cee47] == 3 && ağ_sap[tanımlayıcı_değer_a78cee47] != 0) ağ_Yığın.Kapat(ağ_sap[tanımlayıcı_değer_a78cee47]);
            Tip_değer[tanımlayıcı_değer_a78cee47] = 0;
        }
        return 0;
    }
    // C 경로는 NUL sonlanış bayt_değer 문자열이다. 루트의 한 이름만 지원한다.
    static int yoluOku(int ADRES) {
        if (!yürütme_yönetici.klip(ADRES, 1)) return -14;
        int konum = cihaz_değer.belleğiOku(ADRES) == '/' ? 1 : 0;
        for (int süre_değer = 0; süre_değer < 64; süre_değer++) {
            if (!yürütme_yönetici.klip(ADRES + konum + süre_değer, 1)) return -14;
            int değer = cihaz_değer.belleğiOku(ADRES + konum + süre_değer);
            yol_ad[süre_değer] = değer;
            if (değer == 0) return süre_değer == 0 ? -2 : (Bellek_dosya_sistemi.çek_ad(yol_ad, süre_değer) ? süre_değer : -22);
            if (değer == '/') return -20;
        }
        return -36;
    }
    static int açık_Dosya(int ad_ADRES, int Ayarlar, int izin_verme_izin) {
        int süre_değer = yoluOku(ad_ADRES);
        if (süre_değer < 0) return süre_değer;
        if ((Ayarlar & ~(3 | açmak_girdi | yalnızcaYoksaOluştur | takas_içindekiler | devamBaytıEkle | beklemedenGeç | çalıştırmadaKapat)) != 0) return -95;
        if ((Ayarlar & 3) == 3 || ((Ayarlar & takas_içindekiler) != 0 && (Ayarlar & 3) == 0)) return -22;
        int dosya = Bellek_dosya_sistemi.BUL_girdi(yol_ad, süre_değer);
        if (dosya >= 0 && (Ayarlar & (açmak_girdi | yalnızcaYoksaOluştur)) == (açmak_girdi | yalnızcaYoksaOluştur)) return -17;
        if (dosya == -2 && (Ayarlar & açmak_girdi) == 0) return -2;
        int tanımlayıcı_girdi = boş_tanımlayıcı(0), tanımlayıcı_değer_a78cee47 = boş_sap();
        if (tanımlayıcı_girdi < 0 || tanımlayıcı_değer_a78cee47 < 0) return -24;
        if (dosya == -2) {
            int sonuç = Bellek_dosya_sistemi.depo_değer(yol_ad, süre_değer, yol_ad, 0);
            if (sonuç < 0) return sonuç;
            dosya = Bellek_dosya_sistemi.BUL_girdi(yol_ad, süre_değer);
            Bellek_dosya_sistemi.verilenİzinler[dosya] = izin_verme_izin & 511;
        }
        if (dosya < 0) return dosya;
        if ((Ayarlar & takas_içindekiler) != 0) Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya] = 0;
        Bellek_dosya_sistemi.açık_BAĞ_DEĞ_SAY[dosya]++;
        return Bağlan(tanımlayıcı_girdi, tanımlayıcı_değer_a78cee47, 2, dosya, Ayarlar);
    }
    static int dosyayıOku(int tanımlayıcı_girdi, int veri_ADRES, int süre_değer) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0 || (açık_Ayarlar[tanımlayıcı_değer_a78cee47] & 3) == 1) return -9;
        if (süre_değer < 0) return -22;
        if (süre_değer == 0) return 0;
        if (!yürütme_yönetici.klip(veri_ADRES, süre_değer)) return -14;
        if (Tip_değer[tanımlayıcı_değer_a78cee47] == 3) return almak_veri_birimi_veri(tanımlayıcı_girdi, veri_ADRES, süre_değer, 0, 0);
        if (Tip_değer[tanımlayıcı_değer_a78cee47] == 1) {
            int GETİRİ_BAĞ_DEĞ_SAY = 0;
            while (GETİRİ_BAĞ_DEĞ_SAY < süre_değer) {
                int değer = SMS_Terminal.seriOku();
                if (değer < 0) değer = klavye.Okuma();
                if (değer < 0) {
                    if (GETİRİ_BAĞ_DEĞ_SAY > 0) return GETİRİ_BAĞ_DEĞ_SAY;
                    if ((açık_Ayarlar[tanımlayıcı_değer_a78cee47] & beklemedenGeç) != 0) return -11;
                    if (cihaz_değer.kullanıcınınKalanMilisaniyesi() <= 10) return -11;
                    ağ_Yığın.doğrulamak(); cihaz_değer.kısaSüreİşlemciyiBırak();
                } else {
                    cihaz_değer.yazma_Bellek(veri_ADRES + GETİRİ_BAĞ_DEĞ_SAY, değer); GETİRİ_BAĞ_DEĞ_SAY++;
                }
            }
            return GETİRİ_BAĞ_DEĞ_SAY;
        }
        int dosya = hedef[tanımlayıcı_değer_a78cee47], konum = Dosya_konum[tanımlayıcı_değer_a78cee47];
        if (konum >= Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya]) return 0;
        if (süre_değer > Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya] - konum) süre_değer = Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya] - konum;
        int özgünAdres = cihaz_değer.Dosya_Bellek() + dosya * Bellek_dosya_sistemi.enBüyükBoyut + konum;
        for (int Dizin = 0; Dizin < süre_değer; Dizin++) cihaz_değer.yazma_Bellek(veri_ADRES + Dizin, cihaz_değer.belleğiOku(özgünAdres + Dizin));
        Dosya_konum[tanımlayıcı_değer_a78cee47] += süre_değer;
        return süre_değer;
    }
    static int yazma_Dosya(int tanımlayıcı_girdi, int veri_ADRES, int süre_değer) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0 || (açık_Ayarlar[tanımlayıcı_değer_a78cee47] & 3) == 0) return -9;
        if (süre_değer < 0) return -22;
        if (süre_değer == 0) return 0;
        if (!yürütme_yönetici.klip(veri_ADRES, süre_değer)) return -14;
        if (Tip_değer[tanımlayıcı_değer_a78cee47] == 3) return -89; // 연결하지 않은 자료전문 종단점에는 hedef_değer 주소가 필요하다.
        if (Tip_değer[tanımlayıcı_değer_a78cee47] == 1) {
            if (süre_değer > 16384) süre_değer = 16384;
            for (int Dizin = 0; Dizin < süre_değer; Dizin++) {
                int değer = cihaz_değer.belleğiOku(veri_ADRES + Dizin);
                SMS_Terminal.seriBayt(değer); SMS_Terminal.ekranKarakteri(değer);
            }
            return süre_değer;
        }
        int dosya = hedef[tanımlayıcı_değer_a78cee47], Boyut = Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya];
        int konum = (açık_Ayarlar[tanımlayıcı_değer_a78cee47] & devamBaytıEkle) != 0 ? Boyut : Dosya_konum[tanımlayıcı_değer_a78cee47];
        if (konum >= Bellek_dosya_sistemi.enBüyükBoyut) return -27;
        if (süre_değer > Bellek_dosya_sistemi.enBüyükBoyut - konum) süre_değer = Bellek_dosya_sistemi.enBüyükBoyut - konum;
        int hedef_ADRES_08bbd577 = cihaz_değer.Dosya_Bellek() + dosya * Bellek_dosya_sistemi.enBüyükBoyut;
        for (int Dizin = Boyut; Dizin < konum; Dizin++) cihaz_değer.yazma_Bellek(hedef_ADRES_08bbd577 + Dizin, 0);
        for (int Dizin = 0; Dizin < süre_değer; Dizin++) cihaz_değer.yazma_Bellek(hedef_ADRES_08bbd577 + konum + Dizin, cihaz_değer.belleğiOku(veri_ADRES + Dizin));
        Dosya_konum[tanımlayıcı_değer_a78cee47] = konum + süre_değer;
        if (konum + süre_değer > Boyut) Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya] = konum + süre_değer;
        return süre_değer;
    }
    static int arama_Dosya(int tanımlayıcı_girdi, int Ofset_değer, int işlem_kök) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return -9;
        if (Tip_değer[tanımlayıcı_değer_a78cee47] != 2) return -29;
        if (işlem_kök < 0 || işlem_kök > 2) return -22;
        int Arka_Plan_değer = işlem_kök == 0 ? 0 : (işlem_kök == 1 ? Dosya_konum[tanımlayıcı_değer_a78cee47] : Bellek_dosya_sistemi.boyutlandırmak_Liste[hedef[tanımlayıcı_değer_a78cee47]]);
        if (Ofset_değer > 0 && Arka_Plan_değer > 2147483647 - Ofset_değer) return -75;
        if (Ofset_değer < 0 && Ofset_değer < -Arka_Plan_değer) return -22;
        Dosya_konum[tanımlayıcı_değer_a78cee47] = Arka_Plan_değer + Ofset_değer;
        return Dosya_konum[tanımlayıcı_değer_a78cee47];
    }
    static int kopya_tanımlayıcı(int tanımlayıcı_girdi, int yeniTanımlayıcı, boolean Ata_değer, int Ayarlar) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return -9;
        if (yeniTanımlayıcı < 0 || yeniTanımlayıcı >= tanımlayıcıSınırı) return Ata_değer ? -9 : -22;
        if (Ata_değer && tanımlayıcı_girdi == yeniTanımlayıcı) return yeniTanımlayıcı;
        if (Ata_değer) { if (açık_sap[yeniTanımlayıcı] != 0) Kapat_Dosya(yeniTanımlayıcı); }
        else { yeniTanımlayıcı = boş_tanımlayıcı(yeniTanımlayıcı); if (yeniTanımlayıcı < 0) return yeniTanımlayıcı; }
        açık_sap[yeniTanımlayıcı] = tanımlayıcı_değer_a78cee47 + 1; küme_tanımlayıcı[yeniTanımlayıcı] = Ayarlar; Başvuru_BAĞ_DEĞ_SAY[tanımlayıcı_değer_a78cee47]++;
        return yeniTanımlayıcı;
    }
    static int kaldırmak_Dosya_girdi_ad(int ad_ADRES) {
        int süre_değer = yoluOku(ad_ADRES);
        if (süre_değer < 0) return süre_değer;
        int dosya = Bellek_dosya_sistemi.BUL_girdi(yol_ad, süre_değer);
        if (dosya < 0) return dosya;
        Bellek_dosya_sistemi.adListesi[dosya * 64] = 0;
        return 0;
    }
    static int küme_Dosya_süre(int tanımlayıcı_girdi, int süre_değer) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return -9;
        if (Tip_değer[tanımlayıcı_değer_a78cee47] != 2 || (açık_Ayarlar[tanımlayıcı_değer_a78cee47] & 3) == 0 || süre_değer < 0) return -22;
        if (süre_değer > Bellek_dosya_sistemi.enBüyükBoyut) return -27;
        int dosya = hedef[tanımlayıcı_değer_a78cee47], ADRES = cihaz_değer.Dosya_Bellek() + dosya * Bellek_dosya_sistemi.enBüyükBoyut;
        for (int Dizin = Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya]; Dizin < süre_değer; Dizin++) cihaz_değer.yazma_Bellek(ADRES + Dizin, 0);
        Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya] = süre_değer;
        return 0;
    }
    static int dosyaDurumunuOku(int tanımlayıcı_girdi, int ADRES) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return -9;
        if (!yürütme_yönetici.klip(ADRES, 48)) return -14;
        for (int Dizin = 0; Dizin < 12; Dizin++) yürütme_yönetici.sayıYaz(ADRES + Dizin * 4, 0);
        int dosya = hedef[tanımlayıcı_değer_a78cee47], Boyut = Tip_değer[tanımlayıcı_değer_a78cee47] == 2 ? Bellek_dosya_sistemi.boyutlandırmak_Liste[dosya] : 0;
        int izin_verme_izin = Tip_değer[tanımlayıcı_değer_a78cee47] == 2 ? Bellek_dosya_sistemi.verilenİzinler[dosya] : 438;
        yürütme_yönetici.sayıYaz(ADRES, 1);
        yürütme_yönetici.sayıYaz(ADRES + 4, Tip_değer[tanımlayıcı_değer_a78cee47] == 2 ? dosya + 1 : 100 + tanımlayıcı_değer_a78cee47);
        yürütme_yönetici.sayıYaz(ADRES + 8, (Tip_değer[tanımlayıcı_değer_a78cee47] == 2 ? 32768 : (Tip_değer[tanımlayıcı_değer_a78cee47] == 1 ? 8192 : 49152)) | izin_verme_izin);
        yürütme_yönetici.sayıYaz(ADRES + 12, Tip_değer[tanımlayıcı_değer_a78cee47] == 2 && Bellek_dosya_sistemi.adListesi[dosya * 64] == 0 ? 0 : 1);
        yürütme_yönetici.sayıYaz(ADRES + 28, Boyut); yürütme_yönetici.sayıYaz(ADRES + 32, 512);
        yürütme_yönetici.sayıYaz(ADRES + 36, (Boyut + 511) / 512);
        return 0;
    }
    static int denetim_tanımlayıcı(int tanımlayıcı_girdi, int komut, int değer) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return -9;
        if (komut == 0 || komut == 1030) return kopya_tanımlayıcı(tanımlayıcı_girdi, değer, false, komut == 1030 ? 1 : 0);
        if (komut == 1) return küme_tanımlayıcı[tanımlayıcı_girdi];
        if (komut == 2) { if ((değer & ~1) != 0) return -22; küme_tanımlayıcı[tanımlayıcı_girdi] = değer; return 0; }
        if (komut == 3) return açık_Ayarlar[tanımlayıcı_değer_a78cee47];
        if (komut == 4) {
            if ((değer & ~(3 | devamBaytıEkle | beklemedenGeç)) != 0) return -95;
            açık_Ayarlar[tanımlayıcı_değer_a78cee47] = (açık_Ayarlar[tanımlayıcı_değer_a78cee47] & 3) | (değer & (devamBaytıEkle | beklemedenGeç)); return 0;
        }
        return -95;
    }
    static int açmak_uç_nokta(int adreslemeDüzeni, int ağ_Tip, int sözleşmeNumarası) {
        if (adreslemeDüzeni != 2) return -97;
        if (ağ_Tip != 2) return -93;
        if (sözleşmeNumarası != 0 && sözleşmeNumarası != 17) return -93;
        int tanımlayıcı_girdi = boş_tanımlayıcı(0), tanımlayıcı_değer_a78cee47 = boş_sap();
        if (tanımlayıcı_girdi < 0 || tanımlayıcı_değer_a78cee47 < 0) return -24;
        return Bağlan(tanımlayıcı_girdi, tanımlayıcı_değer_a78cee47, 3, 0, R_W_bayrak);
    }
    static int uç_nokta_tanımlayıcı(int tanımlayıcı_girdi) {
        int tanımlayıcı_değer_a78cee47 = BUL_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return -9;
        return Tip_değer[tanımlayıcı_değer_a78cee47] == 3 ? tanımlayıcı_değer_a78cee47 : -88;
    }
    static int ADRES_32(int ADRES) {
        return cihaz_değer.belleğiOku(ADRES) << 24 | cihaz_değer.belleğiOku(ADRES + 1) << 16
            | cihaz_değer.belleğiOku(ADRES + 2) << 8 | cihaz_değer.belleğiOku(ADRES + 3);
    }
    static int çek_ADRES(int ADRES, int süre_değer) {
        if (süre_değer < 16) return -22;
        if (!yürütme_yönetici.klip(ADRES, 16)) return -14;
        return yürütme_yönetici.kısaTamsayıDeğeri(ADRES) == 2 ? 0 : -97;
    }
    static int BIND_ADRES(int tanımlayıcı_girdi, int ADRES, int süre_değer) {
        int tanımlayıcı_değer_a78cee47 = uç_nokta_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return tanımlayıcı_değer_a78cee47;
        int sonuç = çek_ADRES(ADRES, süre_değer);
        if (sonuç < 0) return sonuç;
        if (ağ_sap[tanımlayıcı_değer_a78cee47] != 0) return -22;
        int ağ_kimliği = ADRES_32(ADRES + 4);
        if (ağ_kimliği != 0 && ağ_kimliği != ağ_Yığın.kendiAdresi) return -99;
        int bağlantı_noktası_numarası = cihaz_değer.belleğiOku(ADRES + 2) << 8 | cihaz_değer.belleğiOku(ADRES + 3);
        sonuç = ağ_Yığın.Aç(bağlantı_noktası_numarası);
        if (sonuç < 0) return sonuç;
        ağ_sap[tanımlayıcı_değer_a78cee47] = sonuç; hedef[tanımlayıcı_değer_a78cee47] = ağ_kimliği;
        return 0;
    }
    static int Otomatik_BIND(int tanımlayıcı_değer_a78cee47) {
        if (ağ_sap[tanımlayıcı_değer_a78cee47] != 0) return 0;
        int sonuç = ağ_Yığın.Aç(0);
        if (sonuç < 0) return sonuç;
        ağ_sap[tanımlayıcı_değer_a78cee47] = sonuç;
        return 0;
    }
    // sendto/recvfrom의 sonÖge 두 인자는 8바이트 istek 구조체로 전달한다.
    static int göndermek_veri_birimi_veri(int tanımlayıcı_girdi, int veri_ADRES, int süre_değer, int Ayarlar, int istendi_ADRES) {
        int tanımlayıcı_değer_a78cee47 = uç_nokta_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return tanımlayıcı_değer_a78cee47;
        if (Ayarlar != 0) return -95;
        if (süre_değer < 0 || süre_değer > 1024) return -90;
        if (süre_değer != 0 && !yürütme_yönetici.klip(veri_ADRES, süre_değer)) return -14;
        if (!yürütme_yönetici.klip(istendi_ADRES, 8)) return -14;
        int ADRES = yürütme_yönetici.sayı(istendi_ADRES);
        int sonuç = çek_ADRES(ADRES, yürütme_yönetici.sayı(istendi_ADRES + 4));
        if (sonuç < 0) return sonuç;
        int bağlantı_noktası_numarası = cihaz_değer.belleğiOku(ADRES + 2) << 8 | cihaz_değer.belleğiOku(ADRES + 3);
        if (bağlantı_noktası_numarası == 0) return -22;
        sonuç = Otomatik_BIND(tanımlayıcı_değer_a78cee47);
        if (sonuç < 0) return sonuç;
        for (int Dizin = 0; Dizin < süre_değer; Dizin++) devir_veri[Dizin] = cihaz_değer.belleğiOku(veri_ADRES + Dizin);
        return ağ_Yığın.göndermek(ağ_sap[tanımlayıcı_değer_a78cee47], ADRES_32(ADRES + 4), bağlantı_noktası_numarası, devir_veri, süre_değer);
    }
    static void yazma_ADRES(int ADRES, int süre_değer, int ağ_kimliği, int bağlantı_noktası_numarası) {
        for (int Dizin = 0; Dizin < süre_değer && Dizin < 16; Dizin++) {
            int değer = 0;
            if (Dizin == 0) değer = 2;
            if (Dizin == 2) değer = bağlantı_noktası_numarası >>> 8;
            if (Dizin == 3) değer = bağlantı_noktası_numarası;
            if (Dizin >= 4 && Dizin < 8) değer = ağ_kimliği >>> (56 - Dizin * 8);
            cihaz_değer.yazma_Bellek(ADRES + Dizin, değer & 255);
        }
    }
    static int almak_veri_birimi_veri(int tanımlayıcı_girdi, int veri_ADRES, int süre_değer, int Ayarlar, int istendi_ADRES) {
        int tanımlayıcı_değer_a78cee47 = uç_nokta_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return tanımlayıcı_değer_a78cee47;
        if ((Ayarlar & ~64) != 0) return -95;
        if (süre_değer < 0) return -22;
        if (süre_değer != 0 && !yürütme_yönetici.klip(veri_ADRES, süre_değer)) return -14;
        int ADRES = 0, ADRES_süre_ADRES = 0, ADRES_süre = 0;
        if (istendi_ADRES != 0) {
            if (!yürütme_yönetici.klip(istendi_ADRES, 8)) return -14;
            ADRES = yürütme_yönetici.sayı(istendi_ADRES); ADRES_süre_ADRES = yürütme_yönetici.sayı(istendi_ADRES + 4);
            if (ADRES != 0) {
                if (!yürütme_yönetici.klip(ADRES_süre_ADRES, 4)) return -14;
                ADRES_süre = yürütme_yönetici.sayı(ADRES_süre_ADRES);
                if (ADRES_süre < 0) return -22;
                if (!yürütme_yönetici.klip(ADRES, ADRES_süre < 16 ? ADRES_süre : 16)) return -14;
            }
        }
        int sonuç = Otomatik_BIND(tanımlayıcı_değer_a78cee47);
        if (sonuç < 0) return sonuç;
        int çalıştır = cihaz_değer.milisaniye();
        while (true) {
            sonuç = ağ_Yığın.almak(ağ_sap[tanımlayıcı_değer_a78cee47], devir_veri, 1024, 0);
            if (sonuç != -11) break;
            if ((Ayarlar & 64) != 0 || (açık_Ayarlar[tanımlayıcı_değer_a78cee47] & beklemedenGeç) != 0) return -11;
            if (alımZamanAşımıMilisaniye[tanımlayıcı_değer_a78cee47] > 0 && cihaz_değer.milisaniye() - çalıştır >= alımZamanAşımıMilisaniye[tanımlayıcı_değer_a78cee47]) return -11;
            if (cihaz_değer.kullanıcınınKalanMilisaniyesi() <= 10) return -11;
            cihaz_değer.kısaSüreİşlemciyiBırak();
        }
        if (sonuç < 0) return sonuç;
        if (sonuç > süre_değer) sonuç = süre_değer;
        for (int Dizin = 0; Dizin < sonuç; Dizin++) cihaz_değer.yazma_Bellek(veri_ADRES + Dizin, devir_veri[Dizin]);
        if (ADRES != 0) {
            yazma_ADRES(ADRES, ADRES_süre, ağ_Yığın.eş_ADRES(ağ_sap[tanımlayıcı_değer_a78cee47]), ağ_Yığın.eş_bağlantı_noktası_numarası(ağ_sap[tanımlayıcı_değer_a78cee47]));
            yürütme_yönetici.sayıYaz(ADRES_süre_ADRES, 16);
        }
        return sonuç;
    }
    static int soketAdresiniOku(int tanımlayıcı_girdi, int ADRES, int süre_ADRES) {
        int tanımlayıcı_değer_a78cee47 = uç_nokta_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return tanımlayıcı_değer_a78cee47;
        if (!yürütme_yönetici.klip(süre_ADRES, 4)) return -14;
        int süre_değer = yürütme_yönetici.sayı(süre_ADRES);
        if (süre_değer < 0) return -22;
        if (!yürütme_yönetici.klip(ADRES, süre_değer < 16 ? süre_değer : 16)) return -14;
        int yuva_girdi = ağ_Yığın.Dizin(ağ_sap[tanımlayıcı_değer_a78cee47]);
        yazma_ADRES(ADRES, süre_değer, hedef[tanımlayıcı_değer_a78cee47], yuva_girdi < 0 ? 0 : ağ_Yığın.portlar[yuva_girdi]);
        yürütme_yönetici.sayıYaz(süre_ADRES, 16);
        return 0;
    }
    static int küme_almak_ZAMANAŞIMI(int tanımlayıcı_girdi, int milisaniye) {
        int tanımlayıcı_değer_a78cee47 = uç_nokta_tanımlayıcı(tanımlayıcı_girdi);
        if (tanımlayıcı_değer_a78cee47 < 0) return tanımlayıcı_değer_a78cee47;
        if (milisaniye < 0 || milisaniye > 2000) return -22;
        alımZamanAşımıMilisaniye[tanımlayıcı_değer_a78cee47] = milisaniye;
        return 0;
    }
}
