// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package magyar.saját;

/** 한국어로 bevallás·던지기·잡기를 할 szám 있는 Állapot_kivétel. */
public class Állapot_kivétel extends java.lang.IllegalStateException {
    public Állapot_kivétel() { super(); }
    public Állapot_kivétel(String Leírás) { super(Leírás); }
    public String Leírás() { return getMessage(); }
}
