// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 nevažeće_argument_izuzetak. */
public class nevažeće_argument_izuzetak extends java.lang.IllegalArgumentException {
    public nevažeće_argument_izuzetak() { super(); }
    public nevažeće_argument_izuzetak(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
