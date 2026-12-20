// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM과 커널의 視窗 관리 기능에 직접 연결되는 視窗. */
public final class 視窗 extends 화면구성요소 {
    public 視窗(String 제목, int 폭, int 高度) {
        throw new 상태예외("자체 JVM의 한국어 視窗 생성 기능이 필요합니다.");
    }
    public native void 담기(화면구성요소 요소);
    public native void 보이기();
    public native void 닫기();
    public native boolean 보이는가();
}
