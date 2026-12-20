// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Euskara.자체;

/** 한국어로 deklarazio·던지기·잡기를 할 수 있는 파일없음예외. */
public class 파일없음예외 extends S_I_salbuespen {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Deskribapena) { super(Deskribapena); }
    public String Deskribapena() { return getMessage(); }
}
