// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 декларација·던지기·잡기를 할 број 있는 파일없음예외. */
public class 파일없음예외 extends У_И_изузетак {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Опис) { super(Опис); }
    public String Опис() { return getMessage(); }
}
