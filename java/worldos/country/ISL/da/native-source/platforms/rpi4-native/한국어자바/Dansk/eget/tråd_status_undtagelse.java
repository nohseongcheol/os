// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Dansk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 tal 있는 tråd_status_undtagelse. */
public class tråd_status_undtagelse extends java.lang.IllegalThreadStateException {
    public tråd_status_undtagelse() { super(); }
    public tråd_status_undtagelse(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
