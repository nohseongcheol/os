// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Euskara.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native 메서드 로더가 아니다. */
public final class nukleo_balio {
    private nukleo_balio() {}
    public static native int milisegundo();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int laukizuzen(int 가로, int Bertikala_kargu, int 폭, int altuera, int kolore);
}
