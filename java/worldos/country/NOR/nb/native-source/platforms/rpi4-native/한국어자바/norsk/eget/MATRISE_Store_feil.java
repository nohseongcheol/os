// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package norsk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 nummer 있는 MATRISE_Store_feil. */
public class MATRISE_Store_feil extends java.lang.ArrayStoreException {
    public MATRISE_Store_feil() { super(); }
    public MATRISE_Store_feil(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
