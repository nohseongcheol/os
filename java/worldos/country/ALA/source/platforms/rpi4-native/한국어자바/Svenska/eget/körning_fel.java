// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Svenska.eget;

/** 한국어로 deklaration·던지기·잡기를 할 nummer 있는 körning_fel. */
public class körning_fel extends java.lang.RuntimeException {
    public körning_fel() { super(); }
    public körning_fel(String Beskrivning) { super(Beskrivning); }
    public String Beskrivning() { return getMessage(); }
}
