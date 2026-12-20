// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;

/** 한국어로 إعلان·던지기·잡기를 할 رقم 있는 استثناء_انقضاء_المهلة. */
public class استثناء_انقضاء_المهلة extends إدخال_إخراج_استثناء {
    public استثناء_انقضاء_المهلة() { super(); }
    public استثناء_انقضاء_المهلة(String الوصف) { super(الوصف); }
    public String الوصف() { return getMessage(); }
}
