// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 선언·던지기·잡기를 할 номер 있는 파일없음예외. */
public class 파일없음예외 extends 입출력예외 {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Йоазонца_сурт_оттадар) { super(Йоазонца_сурт_оттадар); }
    public String Йоазонца_сурт_оттадар() { return getMessage(); }
}
