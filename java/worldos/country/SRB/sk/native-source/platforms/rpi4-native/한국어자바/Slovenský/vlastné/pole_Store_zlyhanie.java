// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenský.vlastné;

/** 한국어로 deklarácia·던지기·잡기를 할 číslo 있는 pole_Store_zlyhanie. */
public class pole_Store_zlyhanie extends java.lang.ArrayStoreException {
    public pole_Store_zlyhanie() { super(); }
    public pole_Store_zlyhanie(String Popis) { super(Popis); }
    public String Popis() { return getMessage(); }
}
