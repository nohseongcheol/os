// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package norsk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 nummer 있는 ugyldig_argument_unntak. */
public class ugyldig_argument_unntak extends java.lang.IllegalArgumentException {
    public ugyldig_argument_unntak() { super(); }
    public ugyldig_argument_unntak(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
