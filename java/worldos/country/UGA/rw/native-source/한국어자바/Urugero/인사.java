// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Ikinyarwanda.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] 인수) throws Exception {
        String Umwandiko = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path Inzira = Idosiye.Inzira("인사.txt");
        Idosiye.kwandika(Inzira, Umwandiko);
        System.out.println(Idosiye.읽기(Inzira));
        Thread 일 = 작업.ihuriro("인사 작업", () -> System.out.println("작업 mugenaporogaramu_agaciro gukora_ibwiriza"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 터미널 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            Ikirahuri.나중에(() -> Ikirahuri.idirishya("다국어 인사", new JLabel(Umwandiko), 700, 160));
        }
    }
}
