// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ελληνικά.ίδιο;

/** 한국어로 δήλωση·던지기·잡기를 할 αριθμός 있는 εκτέλεση_εξαίρεση. */
public class εκτέλεση_εξαίρεση extends java.lang.RuntimeException {
    public εκτέλεση_εξαίρεση() { super(); }
    public εκτέλεση_εξαίρεση(String Περιγραφή) { super(Περιγραφή); }
    public String Περιγραφή() { return getMessage(); }
}
