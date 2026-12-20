// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;
/** Öz 화면에서 Eylem 알림을 보내는 düğme. */
public final class düğme extends EkranÖgesi {
    public düğme(String metin, int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu, EylemAlıcısı alıcıDeğeri) {
        throw new Durum_özel_durum("Öz JVM의 Türkçe düğme oluşturmak 기능이 필요합니다.");
    }
    public native void eylemAlıcısınıAyarla(EylemAlıcısı alıcıDeğeri);
}
