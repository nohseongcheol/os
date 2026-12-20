// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Argumente) throws Exception {
        String Teksti = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path POZICIONI = Kartelë.POZICIONI("인사.txt");
        Kartelë.Shkrimi(POZICIONI, Teksti);
        System.out.println(Kartelë.Leximi(POZICIONI));
        Thread 일 = 작업.Ekzekuto("인사 작업", () -> System.out.println("작업 thread_VALUE zbatoj_komandë"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Terminali 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            ekran.나중에(() -> ekran.Dritare("다국어 인사", new JLabel(Teksti), 700, 160));
        }
    }
}
