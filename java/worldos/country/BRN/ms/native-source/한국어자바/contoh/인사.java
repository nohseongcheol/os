// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Melayu.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] Argumen) throws Exception {
        String Teks = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path LALUAN = Fail.LALUAN("인사.txt");
        Fail.Tulis(LALUAN, Teks);
        System.out.println(Fail.Baca(LALUAN));
        Thread kerja_VALUE = 작업.Jalan("인사 작업", () -> System.out.println("작업 urutan_VALUE laksanakan_perintah"));
        작업.기다리기(kerja_VALUE);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 Terminal 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            skrin.나중에(() -> skrin.Tetingkap("다국어 인사", new JLabel(Teks), 700, 160));
        }
    }
}
