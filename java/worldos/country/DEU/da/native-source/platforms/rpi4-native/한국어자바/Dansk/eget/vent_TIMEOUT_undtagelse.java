// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Dansk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 tal 있는 vent_TIMEOUT_undtagelse. */
public class vent_TIMEOUT_undtagelse extends I_O_undtagelse {
    public vent_TIMEOUT_undtagelse() { super(); }
    public vent_TIMEOUT_undtagelse(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
