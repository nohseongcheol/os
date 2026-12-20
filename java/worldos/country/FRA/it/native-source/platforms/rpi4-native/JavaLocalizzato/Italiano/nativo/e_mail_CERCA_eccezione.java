// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** 한국어로 dichiarazione·던지기·잡기를 할 numero 있는 e_mail_CERCA_eccezione. */
public class e_mail_CERCA_eccezione extends I_O_eccezione {
    public e_mail_CERCA_eccezione() { super(); }
    public e_mail_CERCA_eccezione(String Descrizione) { super(Descrizione); }
    public String Descrizione() { return getMessage(); }
}
