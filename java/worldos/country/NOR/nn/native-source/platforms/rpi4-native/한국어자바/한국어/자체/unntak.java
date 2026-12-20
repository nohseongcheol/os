// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 erklæring·던지기·잡기를 할 수 있는 unntak. */
public class unntak extends java.lang.Exception {
    public unntak() { super(); }
    public unntak(String Skildring) { super(Skildring); }
    public String Skildring() { return getMessage(); }
}
