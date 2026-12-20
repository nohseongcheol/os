// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Euskara.자체;

/** 한국어로 deklarazio·던지기·잡기를 할 수 있는 hari_Egoera_salbuespen. */
public class hari_Egoera_salbuespen extends java.lang.IllegalThreadStateException {
    public hari_Egoera_salbuespen() { super(); }
    public hari_Egoera_salbuespen(String Deskribapena) { super(Deskribapena); }
    public String Deskribapena() { return getMessage(); }
}
