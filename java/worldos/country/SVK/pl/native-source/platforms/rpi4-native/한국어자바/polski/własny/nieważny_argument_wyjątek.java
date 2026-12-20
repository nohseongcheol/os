// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package polski.własny;

/** 한국어로 deklaracja·던지기·잡기를 할 identyfikator 있는 nieważny_argument_wyjątek. */
public class nieważny_argument_wyjątek extends java.lang.IllegalArgumentException {
    public nieważny_argument_wyjątek() { super(); }
    public nieważny_argument_wyjątek(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
