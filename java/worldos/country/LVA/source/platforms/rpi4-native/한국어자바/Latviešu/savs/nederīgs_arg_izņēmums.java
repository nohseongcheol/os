// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latviešu.savs;

/** 한국어로 deklarācija·던지기·잡기를 할 numurs 있는 nederīgs_arg_izņēmums. */
public class nederīgs_arg_izņēmums extends java.lang.IllegalArgumentException {
    public nederīgs_arg_izņēmums() { super(); }
    public nederīgs_arg_izņēmums(String Apraksts) { super(Apraksts); }
    public String Apraksts() { return getMessage(); }
}
