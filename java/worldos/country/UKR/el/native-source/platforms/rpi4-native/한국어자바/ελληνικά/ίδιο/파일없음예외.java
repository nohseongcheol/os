// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ελληνικά.ίδιο;

/** 한국어로 δήλωση·던지기·잡기를 할 αριθμός 있는 파일없음예외. */
public class 파일없음예외 extends είσοδος_έξοδος_εξαίρεση {
    public 파일없음예외() { super(); }
    public 파일없음예외(String Περιγραφή) { super(Περιγραφή); }
    public String Περιγραφή() { return getMessage(); }
}
