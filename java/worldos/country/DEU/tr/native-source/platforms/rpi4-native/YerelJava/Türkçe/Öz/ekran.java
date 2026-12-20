// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;
/** ekran(畫面): makine_başlatma 때 선택한 크기의 Öz çekirdek_değer RGB32 프레임버퍼. */
public final class ekran {
    private ekran() {}
    public static int genişliği() { int değer = çekirdek_değer.ekranGenişliği(); if (değer < 0) throw new Durum_özel_durum("프레임버퍼 없음"); return değer; }
    public static int boyu() { int değer = çekirdek_değer.ekranYüksekliği(); if (değer < 0) throw new Durum_özel_durum("프레임버퍼 없음"); return değer; }
    public static void dikdörtgen(int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu, int renk) {
        if (yatayKonum < 0 || Dikey_konum < 0 || genişlikAralığı < 0 || boyu < 0 || yatayKonum > genişliği() || Dikey_konum > boyu() || genişlikAralığı > genişliği() - yatayKonum || boyu > boyu() - Dikey_konum) throw new geçersiz_bağımsız_değişken_özel_durum("ekran klip");
        if (çekirdek_değer.dikdörtgen(yatayKonum, Dikey_konum, genişlikAralığı, boyu, renk) < 0) throw new Durum_özel_durum("프레임버퍼 없음");
    }
    public static void silmek_girdi(int renk) { dikdörtgen(0, 0, genişliği(), boyu(), renk); }
    public static void beklemeyeGeç() { if (çekirdek_değer.görüntüyüBekle() < 0) throw new Durum_özel_durum("devralmak artış_değer gerekenDeğer"); }
}
