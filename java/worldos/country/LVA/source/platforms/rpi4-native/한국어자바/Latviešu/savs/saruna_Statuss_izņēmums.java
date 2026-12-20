// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latviešu.savs;

/** 한국어로 deklarācija·던지기·잡기를 할 numurs 있는 saruna_Statuss_izņēmums. */
public class saruna_Statuss_izņēmums extends java.lang.IllegalThreadStateException {
    public saruna_Statuss_izņēmums() { super(); }
    public saruna_Statuss_izņēmums(String Apraksts) { super(Apraksts); }
    public String Apraksts() { return getMessage(); }
}
