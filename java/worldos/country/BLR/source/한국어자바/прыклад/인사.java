// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Аргументы) throws Exception {
        String Тэкст = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path ШЛЯХ = Файл.ШЛЯХ("인사.txt");
        Файл.Запіс(ШЛЯХ, Тэкст);
        System.out.println(Файл.Чытанне(ШЛЯХ));
        Thread 일 = 작업.Выканаць("인사 작업", () -> System.out.println("작업 паток_значэнне_5b72a632 выканаць_каманда"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Тэрмінал 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            экран.나중에(() -> экран.акно("다국어 인사", new JLabel(Тэкст), 700, 160));
        }
    }
}
