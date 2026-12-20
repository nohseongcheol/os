// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import नेपाली.जावा.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] तर्क) throws Exception {
        String पाठ = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path मार्ग = फाइल.मार्ग("인사.txt");
        फाइल.लेख्नुहोस्(मार्ग, पाठ);
        System.out.println(फाइल.पढनुहोस्(मार्ग));
        Thread 일 = 작업.चलाउनुहोस्("인사 작업", () -> System.out.println("작업 धागो_मान कार्यान्वयन_गर्नुहोस्_आदेश"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 टर्मिनल 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            पर्दा.나중에(() -> पर्दा.सन्झ्याल("다국어 인사", new JLabel(पाठ), 700, 160));
        }
    }
}
