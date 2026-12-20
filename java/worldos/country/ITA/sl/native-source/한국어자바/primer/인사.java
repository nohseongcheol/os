// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import slovenščina.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Argumenti) throws Exception {
        String Besedilo = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path POT = Datoteka.POT("인사.txt");
        Datoteka.Pisanje(POT, Besedilo);
        System.out.println(Datoteka.Branje(POT));
        Thread delo_VALUE = 작업.Zaženi("인사 작업", () -> System.out.println("작업 nit_VALUE Izvedi_ukaz"));
        작업.기다리기(delo_VALUE);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Terminal 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            ekran.Kasneje(() -> ekran.okno("다국어 인사", new JLabel(Besedilo), 700, 160));
        }
    }
}
