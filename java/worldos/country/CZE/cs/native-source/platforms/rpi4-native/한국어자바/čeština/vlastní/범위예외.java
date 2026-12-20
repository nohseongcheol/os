// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package čeština.vlastní;

/** 한국어로 deklarace_4f4f026b·던지기·잡기를 할 číslo 있는 범위예외. */
public class 범위예외 extends java.lang.IndexOutOfBoundsException {
    public 범위예외() { super(); }
    public 범위예외(String Popis) { super(Popis); }
    public String Popis() { return getMessage(); }
}
