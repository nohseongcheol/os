// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** 한국어로 dichiarazione·던지기·잡기를 할 numero 있는 EccezioneIndiceStringa. */
public class EccezioneIndiceStringa extends EccezioneDiIntervallo {
    public EccezioneIndiceStringa() { super(); }
    public EccezioneIndiceStringa(String Descrizione) { super(Descrizione); }
    public String Descrizione() { return getMessage(); }
}
