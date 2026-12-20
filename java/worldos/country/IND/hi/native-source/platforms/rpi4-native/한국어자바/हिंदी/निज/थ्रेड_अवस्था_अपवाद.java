// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package हिंदी.निज;

/** 한국어로 घोषणा·던지기·잡기를 할 संख्या 있는 थ्रेड_अवस्था_अपवाद. */
public class थ्रेड_अवस्था_अपवाद extends java.lang.IllegalThreadStateException {
    public थ्रेड_अवस्था_अपवाद() { super(); }
    public थ्रेड_अवस्था_अपवाद(String विवरण) { super(विवरण); }
    public String विवरण() { return getMessage(); }
}
