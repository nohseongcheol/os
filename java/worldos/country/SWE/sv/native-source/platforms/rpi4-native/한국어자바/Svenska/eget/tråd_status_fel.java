// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Svenska.eget;

/** 한국어로 deklaration·던지기·잡기를 할 nummer 있는 tråd_status_fel. */
public class tråd_status_fel extends java.lang.IllegalThreadStateException {
    public tråd_status_fel() { super(); }
    public tråd_status_fel(String Beskrivning) { super(Beskrivning); }
    public String Beskrivning() { return getMessage(); }
}
