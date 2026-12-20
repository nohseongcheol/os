// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM과 커널의 fenestra 관리 기능에 직접 연결되는 fenestra. */
public final class fenestra extends 화면구성요소 {
    public fenestra(String 제목, int 폭, int altitudo) {
        throw new 상태예외("자체 JVM의 한국어 fenestra 생성 기능이 필요합니다.");
    }
    public native void 담기(화면구성요소 요소);
    public native void 보이기();
    public native void 닫기();
    public native boolean 보이는가();
}
