// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package हिंदी.निज;

/** 한국어로 घोषणा·던지기·잡기를 할 संख्या 있는 अपवाद. */
public class अपवाद extends java.lang.Exception {
    public अपवाद() { super(); }
    public अपवाद(String विवरण) { super(विवरण); }
    public String विवरण() { return getMessage(); }
}
