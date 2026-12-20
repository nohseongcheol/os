// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Isi_Zulu.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] 인수) throws Exception {
        String Itekisi = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path Indlela_2 = Ihele.Indlela_2("인사.txt");
        Ihele.Bhala(Indlela_2, Itekisi);
        System.out.println(Ihele.Funda(Indlela_2));
        Thread 일 = 작업.Sebenzisa("인사 작업", () -> System.out.println("작업 uhlu_lwemilayezo_inani yenza_umyalo"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 터미널 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            화면.나중에(() -> 화면.ifasitela("다국어 인사", new JLabel(Itekisi), 700, 160));
        }
    }
}
