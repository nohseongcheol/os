// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Türkçe.Öz;

/** göreviYap 자체의 종료가 아니라, 가닥을 기다리던 동작의 중단을 나타낸다. */
public class BeklemeKesildiİstisnası extends java.lang.InterruptedException {
    public BeklemeKesildiİstisnası() { super(); }
    public BeklemeKesildiİstisnası(String Açıklama) { super(Açıklama); }
    public String Açıklama() { return getMessage(); }
}
