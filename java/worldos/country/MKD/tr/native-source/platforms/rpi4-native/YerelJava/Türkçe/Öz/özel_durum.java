// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;

/** 한국어로 bildirim·던지기·잡기를 할 sayı 있는 özel_durum. */
public class özel_durum extends java.lang.Exception {
    public özel_durum() { super(); }
    public özel_durum(String Açıklama) { super(Açıklama); }
    public String Açıklama() { return getMessage(); }
}
