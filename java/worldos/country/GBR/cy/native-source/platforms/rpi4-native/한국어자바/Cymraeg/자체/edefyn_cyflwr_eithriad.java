// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Cymraeg.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 edefyn_cyflwr_eithriad. */
public class edefyn_cyflwr_eithriad extends java.lang.IllegalThreadStateException {
    public edefyn_cyflwr_eithriad() { super(); }
    public edefyn_cyflwr_eithriad(String Disgrifiad) { super(Disgrifiad); }
    public String Disgrifiad() { return getMessage(); }
}
