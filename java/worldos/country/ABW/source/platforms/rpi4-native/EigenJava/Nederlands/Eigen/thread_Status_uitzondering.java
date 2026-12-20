// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;

/** 한국어로 aangifte·던지기·잡기를 할 nummer 있는 thread_Status_uitzondering. */
public class thread_Status_uitzondering extends java.lang.IllegalThreadStateException {
    public thread_Status_uitzondering() { super(); }
    public thread_Status_uitzondering(String Beschrijving) { super(Beschrijving); }
    public String Beschrijving() { return getMessage(); }
}
