// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package עברית.עצמי;

/** 한국어로 הצהרה·던지기·잡기를 할 수 있는 לא_חוקי_ארגומנט_חריגה. */
public class לא_חוקי_ארגומנט_חריגה extends java.lang.IllegalArgumentException {
    public לא_חוקי_ארגומנט_חריגה() { super(); }
    public לא_חוקי_ארגומנט_חריגה(String תיאור) { super(תיאור); }
    public String תיאור() { return getMessage(); }
}
