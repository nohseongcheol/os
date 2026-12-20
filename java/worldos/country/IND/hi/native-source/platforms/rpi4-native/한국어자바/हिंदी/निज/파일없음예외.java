// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package हिंदी.निज;

/** 한국어로 घोषणा·던지기·잡기를 할 संख्या 있는 파일없음예외. */
public class 파일없음예외 extends इनपुट_आउटपुट_अपवाद {
    public 파일없음예외() { super(); }
    public 파일없음예외(String विवरण) { super(विवरण); }
    public String विवरण() { return getMessage(); }
}
