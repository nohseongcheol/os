// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package suomi.oma;

/** 한국어로 esittely·던지기·잡기를 할 numero 있는 파일없음예외. */
public class 파일없음예외 extends I_O_poikkeus {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Kuvaus) { super(Kuvaus); }
    public String Kuvaus() { return getMessage(); }
}
