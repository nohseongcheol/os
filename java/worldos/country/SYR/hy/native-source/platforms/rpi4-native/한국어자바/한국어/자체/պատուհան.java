// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM과 커널의 պատուհան 관리 기능에 직접 연결되는 պատուհան. */
public final class պատուհան extends 화면구성요소 {
    public պատուհան(String պատուհան_Անվանում, int 폭, int բարձրություն) {
        throw new 상태예외("자체 JVM의 한국어 պատուհան արտադրել 기능이 필요합니다.");
    }
    public native void հավելել_տարր(화면구성요소 տարր_արժեք);
    public native void ցուցադրել_պատուհան();
    public native void Փակ();
    public native boolean 보이는가();
}
