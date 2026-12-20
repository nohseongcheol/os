// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.ჯავა.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] არგუმენტები) throws Exception {
        String ტექსტი = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path გეზი = ფაილი.გეზი("인사.txt");
        ფაილი.ჩაწერა(გეზი, ტექსტი);
        System.out.println(ფაილი.კითხვა(გეზი));
        Thread 일 = 작업.გაშვება("인사 작업", () -> System.out.println("작업 თემა_მნიშვნელობა შესრულება_ბრძანება"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 ტერმინალი 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            ეკრანი.მოგვიანებით(() -> ეკრანი.ფანჯარა("다국어 인사", new JLabel(ტექსტი), 700, 160));
        }
    }
}
