// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 tamko·던지기·잡기를 할 수 있는 vighairi. */
public class vighairi extends java.lang.Exception {
    public vighairi() { super(); }
    public vighairi(String Maelezo) { super(Maelezo); }
    public String Maelezo() { return getMessage(); }
}
