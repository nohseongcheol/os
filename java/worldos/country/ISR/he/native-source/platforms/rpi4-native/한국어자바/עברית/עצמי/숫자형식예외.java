// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package עברית.עצמי;

/** 한국어로 הצהרה·던지기·잡기를 할 수 있는 숫자형식예외. */
public class 숫자형식예외 extends לא_חוקי_ארגומנט_חריגה {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String תיאור) { super(תיאור); }
    public String תיאור() { return getMessage(); }
}
