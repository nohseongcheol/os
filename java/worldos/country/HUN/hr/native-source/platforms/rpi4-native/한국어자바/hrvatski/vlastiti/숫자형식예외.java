// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package hrvatski.vlastiti;

/** 한국어로 deklaracija·던지기·잡기를 할 broj 있는 숫자형식예외. */
public class 숫자형식예외 extends nevaljan_argument_iznimka {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
