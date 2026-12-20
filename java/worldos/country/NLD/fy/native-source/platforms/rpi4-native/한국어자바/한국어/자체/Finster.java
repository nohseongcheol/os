// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 JVM과 커널의 Finster 관리 기능에 직접 연결되는 Finster. */
public final class Finster extends 화면구성요소 {
    public Finster(String 제목, int 폭, int hichte) {
        throw new 상태예외("자체 JVM의 한국어 Finster 생성 기능이 필요합니다.");
    }
    public native void 담기(화면구성요소 Elemint);
    public native void 보이기();
    public native void Slute();
    public native boolean 보이는가();
}
