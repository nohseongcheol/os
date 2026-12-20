// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package اردو.اپنا;

/** 한국어로 선언·던지기·잡기를 할 수 있는 خالی_حوالہ_جات_استثنا. */
public class خالی_حوالہ_جات_استثنا extends java.lang.NullPointerException {
    public خالی_حوالہ_جات_استثنا() { super(); }
    public خالی_حوالہ_جات_استثنا(String وضاحت) { super(وضاحت); }
    public String وضاحت() { return getMessage(); }
}
