// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Gaeilge.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Argóintí) throws Exception {
        String Téacs = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path CONAIR = Comhad.CONAIR("인사.txt");
        Comhad.Scríobh(CONAIR, Téacs);
        System.out.println(Comhad.Léigh(CONAIR));
        Thread 일 = 작업.Rith_2("인사 작업", () -> System.out.println("작업 snáithe_VALUE Rith_ordú"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Teirminéal 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            scáileán.Ar_Ball(() -> scáileán.fuinneog("다국어 인사", new JLabel(Téacs), 700, 160));
        }
    }
}
