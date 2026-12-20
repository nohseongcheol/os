// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 가닥상태예외. */
public class 가닥상태예외 extends java.lang.IllegalThreadStateException {
    public 가닥상태예외() { super(); }
    public 가닥상태예외(String Wat_en_dä_Dattei_dren_schtisch) { super(Wat_en_dä_Dattei_dren_schtisch); }
    public String Wat_en_dä_Dattei_dren_schtisch() { return getMessage(); }
}
