// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;
/** Öz JVM ekran 객체의 ortakDeğer 계약. 표준 Swing 객체를 보관하지 않는다. */
public abstract class EkranÖgesi {
    public native String metniOku();
    public native void yazma_SMS(String metin);
    public native void sınırlarıAyarla(int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu);
}
