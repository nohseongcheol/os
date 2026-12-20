// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ગુજરાતી.자체;
/** 자체 JVM이 연결하는 고정 ABI. JNI 또는 임의의 native પદ્ધતિ_મૂલ્ય 로더가 아니다. */
public final class કર્નેલ_મૂલ્ય {
    private કર્નેલ_મૂલ્ય() {}
    public static native int મિલિસેકન્ડ();
    public static native int 그림대기();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native int લંબચોરસ(int 가로, int ઊભી_સ્થિતિ, int 폭, int ઉંચાઈ, int રંગ);
}
