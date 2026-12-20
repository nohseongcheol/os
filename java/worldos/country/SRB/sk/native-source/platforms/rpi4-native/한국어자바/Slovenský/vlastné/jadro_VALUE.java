// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenský.vlastné;
/** vlastné JVM이 연결하는 고정 ABI. JNI 또는 임의의 native metóda_VALUE 로더가 아니다. */
public final class jadro_VALUE {
    private jadro_VALUE() {}
    public static native int milisekunda();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int obdĺžnik(int 가로, int vertikála_pozícia, int 폭, int výška_VALUE, int farba);
}
