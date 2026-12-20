// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package አማርኛ.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native ስልት_እሴት 로더가 아니다. */
public final class ዓንኳር_እሴት {
    private ዓንኳር_እሴት() {}
    public static native int ሚሊሰከንድ();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int 사각형(int 가로, int ቋሚ_በቦታ_አስቀመጠ, int 폭, int ቁመት, int ቀለም);
}
