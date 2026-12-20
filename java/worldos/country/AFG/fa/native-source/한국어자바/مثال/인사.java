// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import فارسی.جاوا.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] نشانوندها) throws Exception {
        String متن = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path مسیر = پرونده.مسیر("인사.txt");
        پرونده.نوشتن(مسیر, متن);
        System.out.println(پرونده.خواندن(مسیر));
        Thread 일 = 작업.اجرا_2("인사 작업", () -> System.out.println("작업 رشته_مقدار اجرا_فرمان"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 پایانه 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            اکران.나중에(() -> اکران.پنجره("다국어 인사", new JLabel(متن), 700, 160));
        }
    }
}
