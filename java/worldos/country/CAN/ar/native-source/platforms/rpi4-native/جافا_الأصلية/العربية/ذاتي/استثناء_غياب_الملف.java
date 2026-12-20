// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;

/** 한국어로 إعلان·던지기·잡기를 할 رقم 있는 استثناء_غياب_الملف. */
public class استثناء_غياب_الملف extends إدخال_إخراج_استثناء {
    public استثناء_غياب_الملف() { super(); }
    public استثناء_غياب_الملف(String الوصف) { super(الوصف); }
    public String الوصف() { return getMessage(); }
}
