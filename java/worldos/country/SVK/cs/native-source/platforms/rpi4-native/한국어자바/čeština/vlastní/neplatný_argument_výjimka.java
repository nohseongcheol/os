// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package čeština.vlastní;

/** 한국어로 deklarace_4f4f026b·던지기·잡기를 할 číslo 있는 neplatný_argument_výjimka. */
public class neplatný_argument_výjimka extends java.lang.IllegalArgumentException {
    public neplatný_argument_výjimka() { super(); }
    public neplatný_argument_výjimka(String Popis) { super(Popis); }
    public String Popis() { return getMessage(); }
}
