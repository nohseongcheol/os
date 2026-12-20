// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] 인수) throws Exception {
        String Matn = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path yo_l = Fayl.yo_l("인사.txt");
        Fayl.Yozish(yo_l, Matn);
        System.out.println(Fayl.Oʻqish(yo_l));
        Thread 일 = 작업.Bajarish("인사 작업", () -> System.out.println("작업 oqim_VALUE_5b72a632 bajarmoq_buyruq"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Terminal 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            화면.나중에(() -> 화면.oyna("다국어 인사", new JLabel(Matn), 700, 160));
        }
    }
}
