// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Dansk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 tal 있는 파일없음예외. */
public class 파일없음예외 extends I_O_undtagelse {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
