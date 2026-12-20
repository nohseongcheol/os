// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native спосаб_значэнне 로더가 아니다. */
public final class ядро_значэнне {
    private ядро_значэнне() {}
    public static native int мілісекунда();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int прамавугольнік(int 가로, int 세로, int 폭, int вышыня, int колер);
}
