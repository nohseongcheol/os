// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;

/** 한국어로 aangifte·던지기·잡기를 할 nummer 있는 uitvoerbewerking_uitzondering. */
public class uitvoerbewerking_uitzondering extends java.lang.RuntimeException {
    public uitvoerbewerking_uitzondering() { super(); }
    public uitvoerbewerking_uitzondering(String Beschrijving) { super(Beschrijving); }
    public String Beschrijving() { return getMessage(); }
}
