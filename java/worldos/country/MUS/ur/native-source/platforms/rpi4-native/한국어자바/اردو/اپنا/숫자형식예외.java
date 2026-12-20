// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package اردو.اپنا;

/** 한국어로 선언·던지기·잡기를 할 수 있는 숫자형식예외. */
public class 숫자형식예외 extends بے_جواز_دلائل_استثنا {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String وضاحت) { super(وضاحت); }
    public String وضاحت() { return getMessage(); }
}
