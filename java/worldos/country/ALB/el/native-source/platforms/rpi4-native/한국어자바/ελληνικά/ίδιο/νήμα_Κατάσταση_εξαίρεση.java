// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ελληνικά.ίδιο;

/** 한국어로 δήλωση·던지기·잡기를 할 αριθμός 있는 νήμα_Κατάσταση_εξαίρεση. */
public class νήμα_Κατάσταση_εξαίρεση extends java.lang.IllegalThreadStateException {
    public νήμα_Κατάσταση_εξαίρεση() { super(); }
    public νήμα_Κατάσταση_εξαίρεση(String Περιγραφή) { super(Περιγραφή); }
    public String Περιγραφή() { return getMessage(); }
}
