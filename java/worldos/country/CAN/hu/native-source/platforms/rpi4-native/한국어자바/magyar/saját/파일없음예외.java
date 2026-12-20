// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package magyar.saját;

/** 한국어로 bevallás·던지기·잡기를 할 szám 있는 파일없음예외. */
public class 파일없음예외 extends I_O_kivétel {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Leírás) { super(Leírás); }
    public String Leírás() { return getMessage(); }
}
