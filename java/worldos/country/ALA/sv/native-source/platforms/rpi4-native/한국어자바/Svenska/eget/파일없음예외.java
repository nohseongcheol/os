// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Svenska.eget;

/** 한국어로 deklaration·던지기·잡기를 할 nummer 있는 파일없음예외. */
public class 파일없음예외 extends indata_utleverans_fel {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Beskrivning) { super(Beskrivning); }
    public String Beskrivning() { return getMessage(); }
}
