// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Melayu.Asli;

/** 한국어로 pengisytiharan_4f4f026b·던지기·잡기를 할 수 있는 숫자형식예외. */
public class 숫자형식예외 extends tak_sah_argumen_pengecualian {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String Keterangan) { super(Keterangan); }
    public String Keterangan() { return getMessage(); }
}
