// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;

/** 한국어로 aangifte·던지기·잡기를 할 nummer 있는 TYPE_Weergeven_uitzondering. */
public class TYPE_Weergeven_uitzondering extends java.lang.ClassCastException {
    public TYPE_Weergeven_uitzondering() { super(); }
    public TYPE_Weergeven_uitzondering(String Beschrijving) { super(Beschrijving); }
    public String Beschrijving() { return getMessage(); }
}
