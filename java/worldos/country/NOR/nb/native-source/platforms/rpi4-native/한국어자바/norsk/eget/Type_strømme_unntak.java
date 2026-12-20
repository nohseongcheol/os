// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package norsk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 nummer 있는 Type_strømme_unntak. */
public class Type_strømme_unntak extends java.lang.ClassCastException {
    public Type_strømme_unntak() { super(); }
    public Type_strømme_unntak(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
