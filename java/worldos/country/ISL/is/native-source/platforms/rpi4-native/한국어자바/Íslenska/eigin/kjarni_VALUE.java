// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Íslenska.eigin;
/** eigin JVM이 연결하는 고정 ABI. JNI 또는 임의의 native aðferð_VALUE 로더가 아니다. */
public final class kjarni_VALUE {
    private kjarni_VALUE() {}
    public static native int millisekúnda();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int rétthyrningur(int 가로, int Lóðrétt_staða, int 폭, int hæð, int litur);
}
