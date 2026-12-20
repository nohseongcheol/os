// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import isiXhosa.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] 인수) throws Exception {
        String Umbhalo = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path INDLELA = iFayili.INDLELA("인사.txt");
        iFayili.Bhala(INDLELA, Umbhalo);
        System.out.println(iFayili.Funda(INDLELA));
        Thread 일 = 작업.Phumeza("인사 작업", () -> System.out.println("작업 ithredi_ixabiso ukwenza_umyalelo"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 i_Terminal 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            Iskrini.나중에(() -> Iskrini.i_window("다국어 인사", new JLabel(Umbhalo), 700, 160));
        }
    }
}
