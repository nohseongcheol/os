// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Melayu.Asli;

/** 한국어로 pengisytiharan_4f4f026b·던지기·잡기를 할 수 있는 음수배열크기예외. */
public class 음수배열크기예외 extends java.lang.NegativeArraySizeException {
    public 음수배열크기예외() { super(); }
    public 음수배열크기예외(String Keterangan) { super(Keterangan); }
    public String Keterangan() { return getMessage(); }
}
