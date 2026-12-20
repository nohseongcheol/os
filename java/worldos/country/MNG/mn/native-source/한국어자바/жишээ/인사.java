// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Монгол.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] 인수) throws Exception {
        String Бичвэр = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path ЗАМ = Файл.ЗАМ("인사.txt");
        Файл.Бичих(ЗАМ, Бичвэр);
        System.out.println(Файл.Унших(ЗАМ));
        Thread 일 = 작업.Ажиллуулах("인사 작업", () -> System.out.println("작업 яриа_утга Гүйцэтгэх_команд"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Терминал 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            화면.Хожим_нь(() -> 화면.цонх("다국어 인사", new JLabel(Бичвэр), 700, 160));
        }
    }
}
