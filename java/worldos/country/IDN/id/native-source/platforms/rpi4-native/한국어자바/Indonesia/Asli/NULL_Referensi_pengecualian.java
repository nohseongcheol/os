// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Indonesia.Asli;

/** 한국어로 deklarasi_4f4f026b·던지기·잡기를 할 수 있는 NULL_Referensi_pengecualian. */
public class NULL_Referensi_pengecualian extends java.lang.NullPointerException {
    public NULL_Referensi_pengecualian() { super(); }
    public NULL_Referensi_pengecualian(String Deskripsi) { super(Deskripsi); }
    public String Deskripsi() { return getMessage(); }
}
