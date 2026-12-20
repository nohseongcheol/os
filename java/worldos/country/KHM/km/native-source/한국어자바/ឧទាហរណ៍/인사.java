// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.Java.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] អាគុយម៉ង់) throws Exception {
        String អត្ថបទ = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path ផ្លូវ = ឯកសារ.ផ្លូវ("인사.txt");
        ឯកសារ.សរសេរ(ផ្លូវ, អត្ថបទ);
        System.out.println(ឯកសារ.អាន(ផ្លូវ));
        Thread 일 = 작업.រត់("인사 작업", () -> System.out.println("작업 ស្រេត_តំលៃ អនុវត្ត_ពាក្យបញ្ជា"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 ស្ថានីយ 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            អេក្រង់.나중에(() -> អេក្រង់.វីនដូ("다국어 인사", new JLabel(អត្ថបទ), 700, 160));
        }
    }
}
