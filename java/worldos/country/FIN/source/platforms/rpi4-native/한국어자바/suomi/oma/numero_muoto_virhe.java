// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package suomi.oma;

/** 한국어로 esittely·던지기·잡기를 할 numero 있는 numero_muoto_virhe. */
public class numero_muoto_virhe extends pätemätön_argumentti_poikkeus {
    public numero_muoto_virhe() { super(); }
    public numero_muoto_virhe(String Kuvaus) { super(Kuvaus); }
    public String Kuvaus() { return getMessage(); }
}
