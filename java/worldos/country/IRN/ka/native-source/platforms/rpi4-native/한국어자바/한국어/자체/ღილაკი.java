// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 자체 화면에서 ქმედება 알림을 보내는 ღილაკი. */
public final class ღილაკი extends 화면구성요소 {
    public ღილაკი(String ტექსტი, int 가로, int ვერტიკალური_პოზიცია, int 폭, int სიმაღლე, 동작받이 받이) {
        throw new 상태예외("자체 JVM의 한국어 ღილაკი დაგენერირება 기능이 필요합니다.");
    }
    public native void 동작맡기기(동작받이 받이);
}
