// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Svenska.eget;

/** 한국어로 deklaration·던지기·잡기를 할 nummer 있는 ogiltig_argument_fel. */
public class ogiltig_argument_fel extends java.lang.IllegalArgumentException {
    public ogiltig_argument_fel() { super(); }
    public ogiltig_argument_fel(String Beskrivning) { super(Beskrivning); }
    public String Beskrivning() { return getMessage(); }
}
