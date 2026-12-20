// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenský.vlastné;

/** 한국어로 deklarácia·던지기·잡기를 할 číslo 있는 vstup_a_výstup_výnimka. */
public class vstup_a_výstup_výnimka extends java.io.IOException {
    public vstup_a_výstup_výnimka() { super(); }
    public vstup_a_výstup_výnimka(String Popis) { super(Popis); }
    public String Popis() { return getMessage(); }
}
