// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;
/** Öz JVM이 연결하는 고정 ABI. JNI 또는 임의의 native metot_değer 로더가 아니다. */
public final class çekirdek_değer {
    private çekirdek_değer() {}
    public static native int milisaniye();
    public static native int görüntüyüBekle();
    public static native int ekranGenişliği();
    public static native int ekranYüksekliği();
    public static native int dikdörtgen(int yatayKonum, int Dikey_konum, int genişlikAralığı, int boyu, int renk);
}
