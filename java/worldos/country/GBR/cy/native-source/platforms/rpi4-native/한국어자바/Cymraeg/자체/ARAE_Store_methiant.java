// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Cymraeg.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 ARAE_Store_methiant. */
public class ARAE_Store_methiant extends java.lang.ArrayStoreException {
    public ARAE_Store_methiant() { super(); }
    public ARAE_Store_methiant(String Disgrifiad) { super(Disgrifiad); }
    public String Disgrifiad() { return getMessage(); }
}
