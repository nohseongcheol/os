// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.জাভা.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class 인사 {
    public static void main(String[] তৰ্কসমূহ) throws Exception {
        String টেক্সট = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path পথ = নথিপত্ৰ.পথ("인사.txt");
        নথিপত্ৰ.লিখা(পথ, টেক্সট);
        System.out.println(নথিপত্ৰ.পড়া(পথ));
        Thread 일 = 작업.সঞ্চালন("인사 작업", () -> System.out.println("작업 আঁহ_মান নিষ্পাদন_আদেশ"));
        작업.기다리기(일);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 টাৰ্মিনেল 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            ইস্ক্ৰিন.나중에(() -> ইস্ক্ৰিন.উইণ্ড("다국어 인사", new JLabel(টেক্সট), 700, 160));
        }
    }
}
