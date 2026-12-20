// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Eesti.oma;
/** oma JVM이 연결하는 고정 ABI. JNI 또는 임의의 native meetod_VALUE 로더가 아니다. */
public final class tuum_VALUE {
    private tuum_VALUE() {}
    public static native int millisekund();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int ristkülik(int 가로, int vertikaal_ametikoht, int 폭, int kõrgus, int värvus);
}
