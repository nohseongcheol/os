// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** Attività 자체의 종료가 아니라, 가닥을 기다리던 동작의 중단을 나타낸다. */
public class EccezioneDiAttesaInterrotta extends java.lang.InterruptedException {
    public EccezioneDiAttesaInterrotta() { super(); }
    public EccezioneDiAttesaInterrotta(String Descrizione) { super(Descrizione); }
    public String Descrizione() { return getMessage(); }
}
