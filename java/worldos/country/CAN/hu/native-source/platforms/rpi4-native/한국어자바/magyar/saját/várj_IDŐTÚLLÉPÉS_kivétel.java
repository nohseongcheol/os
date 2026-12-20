// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package magyar.saját;

/** 한국어로 bevallás·던지기·잡기를 할 szám 있는 várj_IDŐTÚLLÉPÉS_kivétel. */
public class várj_IDŐTÚLLÉPÉS_kivétel extends I_O_kivétel {
    public várj_IDŐTÚLLÉPÉS_kivétel() { super(); }
    public várj_IDŐTÚLLÉPÉS_kivétel(String Leírás) { super(Leírás); }
    public String Leírás() { return getMessage(); }
}
