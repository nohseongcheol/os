// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package नेपाली.निज;

/** 한국어로 घोषणा·던지기·잡기를 할 수 있는 가닥상태예외. */
public class 가닥상태예외 extends java.lang.IllegalThreadStateException {
    public 가닥상태예외() { super(); }
    public 가닥상태예외(String वर्णन) { super(वर्णन); }
    public String वर्णन() { return getMessage(); }
}
