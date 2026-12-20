// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package עברית.עצמי;

/** 한국어로 הצהרה·던지기·잡기를 할 수 있는 통신예외. */
public class 통신예외 extends קלט_פלט_חריגה {
    public 통신예외() { super(); }
    public 통신예외(String תיאור) { super(תיאור); }
    public String תיאור() { return getMessage(); }
}
