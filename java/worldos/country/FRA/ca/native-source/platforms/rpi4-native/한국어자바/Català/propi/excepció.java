// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Català.propi;

/** 한국어로 declaració·던지기·잡기를 할 수 있는 excepció. */
public class excepció extends java.lang.Exception {
    public excepció() { super(); }
    public excepció(String Descripció) { super(Descripció); }
    public String Descripció() { return getMessage(); }
}
