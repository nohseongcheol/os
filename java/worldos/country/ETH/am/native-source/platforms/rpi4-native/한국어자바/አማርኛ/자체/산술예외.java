// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package አማርኛ.자체;

/** 한국어로 እወጃ·던지기·잡기를 할 ቁጥር 있는 산술예외. */
public class 산술예외 extends java.lang.ArithmeticException {
    public 산술예외() { super(); }
    public 산술예외(String ማጠቃለያ) { super(ማጠቃለያ); }
    public String ማጠቃለያ() { return getMessage(); }
}
