// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Svenska.eget;

/** 한국어로 deklaration·던지기·잡기를 할 nummer 있는 ADRESS_LETAUPP_fel. */
public class ADRESS_LETAUPP_fel extends indata_utleverans_fel {
    public ADRESS_LETAUPP_fel() { super(); }
    public ADRESS_LETAUPP_fel(String Beskrivning) { super(Beskrivning); }
    public String Beskrivning() { return getMessage(); }
}
