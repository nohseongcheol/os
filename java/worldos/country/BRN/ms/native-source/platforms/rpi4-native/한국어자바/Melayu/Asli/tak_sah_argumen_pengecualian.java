// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Melayu.Asli;

/** 한국어로 pengisytiharan_4f4f026b·던지기·잡기를 할 수 있는 tak_sah_argumen_pengecualian. */
public class tak_sah_argumen_pengecualian extends java.lang.IllegalArgumentException {
    public tak_sah_argumen_pengecualian() { super(); }
    public tak_sah_argumen_pengecualian(String Keterangan) { super(Keterangan); }
    public String Keterangan() { return getMessage(); }
}
