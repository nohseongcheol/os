// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Argumeanttat) throws Exception {
        String teaksta = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path 경로 = Fiila.경로("인사.txt");
        Fiila.Čále(경로, teaksta);
        System.out.println(Fiila.Loga(경로));
        Thread 일 = 작업.시작("인사 작업", () -> System.out.println("작업 가닥 실행"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 터미널 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            šearbma.나중에(() -> šearbma.창("다국어 인사", new JLabel(teaksta), 700, 160));
        }
    }
}
