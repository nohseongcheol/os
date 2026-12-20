// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;
/** Türkçe ekran 구성요소를 만드는 편의 işlev_değer. */
public final class ekran_öğesi {
    private ekran_öğesi() {}
    public static void sonraÇağır(ÇalıştırılabilirGörev Görev_Eylem) { olay_sıra.sonraÇağır(Görev_Eylem); }
    public static Etiket etiket_değer(String metin, int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu) {
        return new Etiket(metin, yatayKonum, Dikey_konum, genişlikAralığı, boyu);
    }
    public static düğme düğme(String metin, int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu, EylemAlıcısı alıcıDeğeri) {
        return new düğme(metin, yatayKonum, Dikey_konum, genişlikAralığı, boyu, alıcıDeğeri);
    }
    public static metin_alanı metin_alanı(String metin, int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu) {
        return new metin_alanı(metin, yatayKonum, Dikey_konum, genişlikAralığı, boyu);
    }
}
