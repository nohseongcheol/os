// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;

/** 한국어로 إعلان·던지기·잡기를 할 رقم 있는 إخفاق_حسابي. */
public class إخفاق_حسابي extends java.lang.ArithmeticException {
    public إخفاق_حسابي() { super(); }
    public إخفاق_حسابي(String الوصف) { super(الوصف); }
    public String الوصف() { return getMessage(); }
}
