// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Català.propi;

/** 한국어로 declaració·던지기·잡기를 할 수 있는 ADREÇA_Cerca_excepció. */
public class ADREÇA_Cerca_excepció extends E_S_excepció {
    public ADREÇA_Cerca_excepció() { super(); }
    public ADREÇA_Cerca_excepció(String Descripció) { super(Descripció); }
    public String Descripció() { return getMessage(); }
}
