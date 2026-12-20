// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** 한국어로 dichiarazione·던지기·잡기를 할 numero 있는 thread_Stato_eccezione. */
public class thread_Stato_eccezione extends java.lang.IllegalThreadStateException {
    public thread_Stato_eccezione() { super(); }
    public thread_Stato_eccezione(String Descrizione) { super(Descrizione); }
    public String Descrizione() { return getMessage(); }
}
