// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package norsk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 nummer 있는 통신예외. */
public class 통신예외 extends I_U_unntak {
    public 통신예외() { super(); }
    public 통신예외(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
