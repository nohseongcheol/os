// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ekran kesmek_değer·띠 합성·işaretçi 밑그림을 관리한다. fiili_veri ekran Bellek_veri 접근은 보드가 담당한다. */
public final class EkranArabelleğiBirleştiricisi {
    static int genişliği, boyu, bileşimSürüyorMu, SOLDAN_sınır_değer, BÜYÜKHARF_sınır, hak_sınır_değer, KÜÇÜKHARF_sınır_değer;
    static int işaretçi_X, işaretçi_Y, işaretçi_şekil;
    static int sayacınAltYarısı, sayacınÜstYarısı;
    static int[] birleştirilmişPikseller = new int[32 * 1920];
    static int[] işaretçi_Arka_Plan = new int[21 * 21];
    static int[] kırpılmışSınırlar = new int[4];
    public static void Hazırlan(int genişlikAralığı, int süre_değer) {
        genişliği = genişlikAralığı; boyu = süre_değer; bileşimSürüyorMu = 0; işaretçi_şekil = 0;
        sayacınAltYarısı = 0; sayacınÜstYarısı = 0;
    }
    public static int genişliğiAl() { return genişliği; }
    public static int yüksekliğiAl() { return boyu; }
    public static int sayacınAltYarısınıAl() { return sayacınAltYarısı; }
    public static int sayacınÜstYarısınıAl() { return sayacınÜstYarısı; }
    public static int klip_değer(int sıraDizini) { return kırpılmışSınırlar[sıraDizini]; }
    static int pozitifUzunlukEkle(int Start_değer, int süre_değer) {
        if (Start_değer > 2147483647 - süre_değer) return 2147483647;
        return Start_değer + süre_değer;
    }
    public static int klip(int yatayKonum, int Dikey_konum, int genişlikAralığı, int süre_değer) {
        if (genişliği == 0 || genişlikAralığı <= 0 || süre_değer <= 0) return 0;
        int hak = pozitifUzunlukEkle(yatayKonum, genişlikAralığı), altTaraf = pozitifUzunlukEkle(Dikey_konum, süre_değer);
        int sol = bileşimSürüyorMu != 0 ? SOLDAN_sınır_değer : 0, üstTaraf = bileşimSürüyorMu != 0 ? BÜYÜKHARF_sınır : 0;
        int enBüyükYatayKonum = bileşimSürüyorMu != 0 ? hak_sınır_değer : genişliği, enBüyükDikeyKonum = bileşimSürüyorMu != 0 ? KÜÇÜKHARF_sınır_değer : boyu;
        if (yatayKonum < sol) yatayKonum = sol;
        if (Dikey_konum < üstTaraf) Dikey_konum = üstTaraf;
        if (hak > enBüyükYatayKonum) hak = enBüyükYatayKonum;
        if (altTaraf > enBüyükDikeyKonum) altTaraf = enBüyükDikeyKonum;
        if (hak <= yatayKonum || altTaraf <= Dikey_konum) return 0;
        kırpılmışSınırlar[0] = yatayKonum; kırpılmışSınırlar[1] = Dikey_konum;
        kırpılmışSınırlar[2] = hak - yatayKonum; kırpılmışSınırlar[3] = altTaraf - Dikey_konum;
        return 1;
    }
    public static int çalıştır(int yatayKonum, int Dikey_konum, int genişlikAralığı, int süre_değer) {
        if (bileşimSürüyorMu != 0 || süre_değer > 32 || klip(yatayKonum, Dikey_konum, genişlikAralığı, süre_değer) == 0) return 0;
        SOLDAN_sınır_değer = kırpılmışSınırlar[0]; BÜYÜKHARF_sınır = kırpılmışSınırlar[1];
        hak_sınır_değer = SOLDAN_sınır_değer + kırpılmışSınırlar[2]; KÜÇÜKHARF_sınır_değer = BÜYÜKHARF_sınır + kırpılmışSınırlar[3];
        bileşimSürüyorMu = 1; return 1;
    }
    static boolean işaretçi_bit(int yatayKonum, int Dikey_konum, int şekil_değer) {
        if (şekil_değer == 1) return yatayKonum >= 0 && yatayKonum <= Dikey_konum / 2 && Dikey_konum < 16;
        if (şekil_değer == 3) yatayKonum = 20 - yatayKonum;
        int fark = yatayKonum - Dikey_konum; if (fark < 0) fark = -fark;
        return (fark <= 1 && yatayKonum >= 3 && yatayKonum <= 17) ||
            (yatayKonum >= 2 && yatayKonum <= 8 && Dikey_konum >= 2 && Dikey_konum <= 8 && (yatayKonum <= 3 || Dikey_konum <= 3)) ||
            (yatayKonum >= 12 && yatayKonum <= 18 && Dikey_konum >= 12 && Dikey_konum <= 18 && (yatayKonum >= 17 || Dikey_konum >= 17));
    }
    static int işaretçi_piksel(int yatayKonum, int Dikey_konum) {
        if (işaretçi_bit(yatayKonum, Dikey_konum, işaretçi_şekil)) return 2;
        for (int girdi_satırı = -1; girdi_satırı <= 1; girdi_satırı++) for (int yuva_girdi = -1; yuva_girdi <= 1; yuva_girdi++)
            if (işaretçi_bit(yatayKonum + yuva_girdi, Dikey_konum + girdi_satırı, işaretçi_şekil)) return 1;
        return 0;
    }
    static void monitör_piksel(int yatayKonum, int Dikey_konum, int renk) {
        int yuva_girdi = yatayKonum - işaretçi_X, girdi_satırı = Dikey_konum - işaretçi_Y;
        if (işaretçi_şekil != 0 && yuva_girdi >= 0 && girdi_satırı >= 0 && yuva_girdi < 21 && girdi_satırı < 21) {
            işaretçi_Arka_Plan[girdi_satırı * 21 + yuva_girdi] = renk;
            int puan_değer = işaretçi_piksel(yuva_girdi, girdi_satırı); if (puan_değer != 0) renk = puan_değer == 2 ? 0xffffff : 0x101010;
        }
        if (Pano.ekranPikseliniOku(yatayKonum, Dikey_konum) != renk) {
            Pano.yazma_monitör_piksel(yatayKonum, Dikey_konum, renk);
            sayacınAltYarısı++; if (sayacınAltYarısı == 0) sayacınÜstYarısı++;
        }
    }
    public static void Son() {
        if (bileşimSürüyorMu == 0) return;
        for (int girdi_satırı = BÜYÜKHARF_sınır; girdi_satırı < KÜÇÜKHARF_sınır_değer; girdi_satırı++) for (int yuva_girdi = SOLDAN_sınır_değer; yuva_girdi < hak_sınır_değer; yuva_girdi++)
            monitör_piksel(yuva_girdi, girdi_satırı, birleştirilmişPikseller[(girdi_satırı - BÜYÜKHARF_sınır) * 1920 + yuva_girdi]);
        bileşimSürüyorMu = 0;
    }
    public static int piksel(int yatayKonum, int Dikey_konum, int renk) {
        if (yatayKonum < 0 || Dikey_konum < 0 || yatayKonum >= genişliği || Dikey_konum >= boyu) return 0;
        if (bileşimSürüyorMu != 0) {
            if (yatayKonum >= SOLDAN_sınır_değer && yatayKonum < hak_sınır_değer && Dikey_konum >= BÜYÜKHARF_sınır && Dikey_konum < KÜÇÜKHARF_sınır_değer)
                birleştirilmişPikseller[(Dikey_konum - BÜYÜKHARF_sınır) * 1920 + yatayKonum] = renk;
        } else monitör_piksel(yatayKonum, Dikey_konum, renk);
        return 0;
    }
    public static void dikdörtgen_dolgu(int yatayKonum, int Dikey_konum, int genişlikAralığı, int süre_değer, int renk) {
        if (klip(yatayKonum, Dikey_konum, genişlikAralığı, süre_değer) == 0) return;
        yatayKonum = kırpılmışSınırlar[0]; Dikey_konum = kırpılmışSınırlar[1]; genişlikAralığı = kırpılmışSınırlar[2]; süre_değer = kırpılmışSınırlar[3];
        for (int girdi_satırı = Dikey_konum; girdi_satırı < Dikey_konum + süre_değer; girdi_satırı++) for (int yuva_girdi = yatayKonum; yuva_girdi < yatayKonum + genişlikAralığı; yuva_girdi++) {
            if (bileşimSürüyorMu != 0) birleştirilmişPikseller[(girdi_satırı - BÜYÜKHARF_sınır) * 1920 + yuva_girdi] = renk;
            else monitör_piksel(yuva_girdi, girdi_satırı, renk);
        }
    }
    public static void işaretçi(int yatayKonum, int Dikey_konum, int şekil_değer) {
        if (genişliği == 0) return;
        int yeniYatayKonum = yatayKonum - (şekil_değer >= 2 ? 10 : 0), yeniDikeyKonum = Dikey_konum - (şekil_değer >= 2 ? 10 : 0);
        if (işaretçi_şekil == şekil_değer && işaretçi_X == yeniYatayKonum && işaretçi_Y == yeniDikeyKonum) return;
        if (işaretçi_şekil != 0) for (int girdi_satırı = 0; girdi_satırı < 21; girdi_satırı++) for (int yuva_girdi = 0; yuva_girdi < 21; yuva_girdi++) {
            int birinciİşlenen = işaretçi_X + yuva_girdi, üçDeğeri = işaretçi_Y + girdi_satırı;
            if (birinciİşlenen >= 0 && üçDeğeri >= 0 && birinciİşlenen < genişliği && üçDeğeri < boyu) Pano.yazma_monitör_piksel(birinciİşlenen, üçDeğeri, işaretçi_Arka_Plan[girdi_satırı * 21 + yuva_girdi]);
        }
        işaretçi_şekil = şekil_değer; işaretçi_X = yeniYatayKonum; işaretçi_Y = yeniDikeyKonum;
        if (şekil_değer != 0) for (int girdi_satırı = 0; girdi_satırı < 21; girdi_satırı++) for (int yuva_girdi = 0; yuva_girdi < 21; yuva_girdi++) {
            int birinciİşlenen = işaretçi_X + yuva_girdi, üçDeğeri = işaretçi_Y + girdi_satırı;
            if (birinciİşlenen >= 0 && üçDeğeri >= 0 && birinciİşlenen < genişliği && üçDeğeri < boyu) {
                işaretçi_Arka_Plan[girdi_satırı * 21 + yuva_girdi] = Pano.ekranPikseliniOku(birinciİşlenen, üçDeğeri);
                int puan_değer = işaretçi_piksel(yuva_girdi, girdi_satırı); if (puan_değer != 0) Pano.yazma_monitör_piksel(birinciİşlenen, üçDeğeri, puan_değer == 2 ? 0xffffff : 0x101010);
            }
        }
    }
}
