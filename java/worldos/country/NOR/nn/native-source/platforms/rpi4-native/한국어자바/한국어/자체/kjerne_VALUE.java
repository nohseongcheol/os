// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native metode_VALUE 로더가 아니다. */
public final class kjerne_VALUE {
    private kjerne_VALUE() {}
    public static native int millisekund();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int rektangel(int 가로, int vertikalvising_plassere, int 폭, int høgd, int farge);
}
