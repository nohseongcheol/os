// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Argoments) throws Exception {
        String Test = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path Percors = Figure.Percors("인사.txt");
        Figure.Scrivi(Percors, Test);
        System.out.println(Figure.Lei(Percors));
        Thread 일 = 작업.Eseguis("인사 작업", () -> System.out.println("작업 가닥 실행"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Terminâl 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            Schermi.나중에(() -> Schermi.Barcon("다국어 인사", new JLabel(Test), 700, 160));
        }
    }
}
