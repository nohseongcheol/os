// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Català.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] argument) throws Exception {
        String SMS = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path Camí = Fitxer.Camí("인사.txt");
        Fitxer.Escriptura(Camí, SMS);
        System.out.println(Fitxer.Lectura(Camí));
        Thread feina_VALOR = 작업.Executa_2("인사 작업", () -> System.out.println("작업 fil_VALOR Executa_ordre"));
        작업.기다리기(feina_VALOR);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Terminal 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            화면.Després(() -> 화면.Finestra("다국어 인사", new JLabel(SMS), 700, 160));
        }
    }
}
