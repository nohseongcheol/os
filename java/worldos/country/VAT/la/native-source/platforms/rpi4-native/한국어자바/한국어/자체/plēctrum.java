// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 화면에서 āctiō 알림을 보내는 plēctrum. */
public final class plēctrum extends 화면구성요소 {
    public plēctrum(String 글, int 가로, int 세로, int 폭, int altitudo, 동작받이 받이) {
        throw new 상태예외("자체 JVM의 한국어 plēctrum 생성 기능이 필요합니다.");
    }
    public native void 동작맡기기(동작받이 받이);
}
