// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Català.propi;

/** 한국어로 declaració·던지기·잡기를 할 수 있는 E_S_excepció. */
public class E_S_excepció extends java.io.IOException {
    public E_S_excepció() { super(); }
    public E_S_excepció(String Descripció) { super(Descripció); }
    public String Descripció() { return getMessage(); }
}
