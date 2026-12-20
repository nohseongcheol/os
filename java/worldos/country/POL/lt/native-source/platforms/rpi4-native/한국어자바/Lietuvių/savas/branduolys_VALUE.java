// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Lietuvių.savas;
/** savas JVM이 연결하는 고정 ABI. JNI 또는 임의의 native metodas_VALUE 로더가 아니다. */
public final class branduolys_VALUE {
    private branduolys_VALUE() {}
    public static native int milisekundė();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int stačiakampis(int 가로, int segmentas_padėtis, int 폭, int aukštis, int spalva);
}
