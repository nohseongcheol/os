// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Ifukal) throws Exception {
        String 글 = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path Abrid = Afaylu.Abrid("인사.txt");
        Afaylu.쓰기(Abrid, 글);
        System.out.println(Afaylu.읽기(Abrid));
        Thread 일 = 작업.시작("인사 작업", () -> System.out.println("작업 가닥 실행"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Tadiwent 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            Agdil.Tcki(() -> Agdil.Asfaylu("다국어 인사", new JLabel(글), 700, 160));
        }
    }
}
