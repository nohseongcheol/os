// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Cymraeg.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 annilys_arg_eithriad. */
public class annilys_arg_eithriad extends java.lang.IllegalArgumentException {
    public annilys_arg_eithriad() { super(); }
    public annilys_arg_eithriad(String Disgrifiad) { super(Disgrifiad); }
    public String Disgrifiad() { return getMessage(); }
}
