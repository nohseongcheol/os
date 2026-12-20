// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package magyar.saját;

/** 한국어로 bevallás·던지기·잡기를 할 szám 있는 CÍM_KERES_kivétel. */
public class CÍM_KERES_kivétel extends I_O_kivétel {
    public CÍM_KERES_kivétel() { super(); }
    public CÍM_KERES_kivétel(String Leírás) { super(Leírás); }
    public String Leírás() { return getMessage(); }
}
