// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 화면에서 مەشغۇلات 알림을 보내는 كۇنۇپكا. */
public final class كۇنۇپكا extends 화면구성요소 {
    public كۇنۇپكا(String تېكىست, int 가로, int تىك_ئورۇنلاشتۇرۇش, int 폭, int ئېگىزلىك, 동작받이 받이) {
        throw new 상태예외("자체 JVM의 한국어 كۇنۇپكا ھاسىل_قىلىش 기능이 필요합니다.");
    }
    public native void 동작맡기기(동작받이 받이);
}
