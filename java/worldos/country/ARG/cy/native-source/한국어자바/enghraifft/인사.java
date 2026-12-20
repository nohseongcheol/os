// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Cymraeg.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] 인수) throws Exception {
        String Testun = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path LLWYBR = Ffeil.LLWYBR("인사.txt");
        Ffeil.Ysgrifennu(LLWYBR, Testun);
        System.out.println(Ffeil.Darllen(LLWYBR));
        Thread 일 = 작업.Gweithredu_2("인사 작업", () -> System.out.println("작업 edefyn_VALUE Gweithredu_gorchymyn"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Terfynell 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            Sgrin.Hwyrach(() -> Sgrin.ffenestr("다국어 인사", new JLabel(Testun), 700, 160));
        }
    }
}
