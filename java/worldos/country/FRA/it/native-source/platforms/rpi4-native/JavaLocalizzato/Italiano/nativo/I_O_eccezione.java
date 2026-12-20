// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** 한국어로 dichiarazione·던지기·잡기를 할 numero 있는 I_O_eccezione. */
public class I_O_eccezione extends java.io.IOException {
    public I_O_eccezione() { super(); }
    public I_O_eccezione(String Descrizione) { super(Descrizione); }
    public String Descrizione() { return getMessage(); }
}
