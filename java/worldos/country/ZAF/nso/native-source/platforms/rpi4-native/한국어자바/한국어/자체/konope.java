// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 화면에서 Mogato 알림을 보내는 konope. */
public final class konope extends 화면구성요소 {
    public konope(String Sengwalwa, int 가로, int 세로, int 폭, int Bophagamo, 동작받이 받이) {
        throw new 상태예외("자체 JVM의 한국어 konope 생성 기능이 필요합니다.");
    }
    public native void 동작맡기기(동작받이 받이);
}
