// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;

/** 한국어로 bildirim·던지기·잡기를 할 sayı 있는 DosyaBulunamadıİstisnası. */
public class DosyaBulunamadıİstisnası extends G_Ç_özel_durum {
    public DosyaBulunamadıİstisnası() { super(); }
    public DosyaBulunamadıİstisnası(String Açıklama) { super(Açıklama); }
    public String Açıklama() { return getMessage(); }
}
