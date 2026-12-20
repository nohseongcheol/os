// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Català.propi;

/** 한국어로 declaració·던지기·잡기를 할 수 있는 통신예외. */
public class 통신예외 extends E_S_excepció {
    public 통신예외() { super(); }
    public 통신예외(String Descripció) { super(Descripció); }
    public String Descripció() { return getMessage(); }
}
