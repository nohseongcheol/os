// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 ARRAY_Store_Feeler. */
public class ARRAY_Store_Feeler extends java.lang.ArrayStoreException {
    public ARRAY_Store_Feeler() { super(); }
    public ARRAY_Store_Feeler(String Beschreiwung) { super(Beschreiwung); }
    public String Beschreiwung() { return getMessage(); }
}
