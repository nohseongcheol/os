// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package עברית.עצמי;

/** 한국어로 הצהרה·던지기·잡기를 할 수 있는 파일없음예외. */
public class 파일없음예외 extends קלט_פלט_חריגה {
    public 파일없음예외() { super(); }
    public 파일없음예외(String תיאור) { super(תיאור); }
    public String תיאור() { return getMessage(); }
}
