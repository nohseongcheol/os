// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import suomi.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] argumentit) throws Exception {
        String teksti = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path polku_2 = tiedoston_nimi.polku_2("인사.txt");
        tiedoston_nimi.Kirjoitus(polku_2, teksti);
        System.out.println(tiedoston_nimi.Luku(polku_2));
        Thread Työ_ARVO = 작업.Suorita_2("인사 작업", () -> System.out.println("작업 säie_ARVO Suorita_komento"));
        작업.기다리기(Työ_ARVO);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 komentotulkki 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            kuvaruutu.Myöhemmin(() -> kuvaruutu.Ikkuna("다국어 인사", new JLabel(teksti), 700, 160));
        }
    }
}
