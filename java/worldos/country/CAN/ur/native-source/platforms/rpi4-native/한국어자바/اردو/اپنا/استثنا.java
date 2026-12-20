// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package اردو.اپنا;

/** 한국어로 선언·던지기·잡기를 할 수 있는 استثنا. */
public class استثنا extends java.lang.Exception {
    public استثنا() { super(); }
    public استثنا(String وضاحت) { super(وضاحت); }
    public String وضاحت() { return getMessage(); }
}
