// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Cymraeg.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 eithriad. */
public class eithriad extends java.lang.Exception {
    public eithriad() { super(); }
    public eithriad(String Disgrifiad) { super(Disgrifiad); }
    public String Disgrifiad() { return getMessage(); }
}
