// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 deklarata·던지기·잡기를 할 수 있는 status_përjashtim. */
public class status_përjashtim extends java.lang.IllegalStateException {
    public status_përjashtim() { super(); }
    public status_përjashtim(String Përshkrimi) { super(Përshkrimi); }
    public String Përshkrimi() { return getMessage(); }
}
