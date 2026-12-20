// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;

/** 한국어로 aangifte·던지기·잡기를 할 nummer 있는 uitzondering. */
public class uitzondering extends java.lang.Exception {
    public uitzondering() { super(); }
    public uitzondering(String Beschrijving) { super(Beschrijving); }
    public String Beschrijving() { return getMessage(); }
}
