// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;

/** 한국어로 إعلان·던지기·잡기를 할 رقم 있는 استثناء_حدود_السلسلة. */
public class استثناء_حدود_السلسلة extends استثناء_تجاوز_الحدود {
    public استثناء_حدود_السلسلة() { super(); }
    public استثناء_حدود_السلسلة(String الوصف) { super(الوصف); }
    public String الوصف() { return getMessage(); }
}
