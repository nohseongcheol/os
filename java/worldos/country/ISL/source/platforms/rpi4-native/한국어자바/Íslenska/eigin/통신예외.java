// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Íslenska.eigin;

/** 한국어로 skýrsla·던지기·잡기를 할 númer 있는 통신예외. */
public class 통신예외 extends I_Ú_undantekning {
    public 통신예외() { super(); }
    public 통신예외(String Lýsing) { super(Lýsing); }
    public String Lýsing() { return getMessage(); }
}
