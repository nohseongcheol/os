// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import العربية.جافا.*;
import java.nio.file.Path;
import java.awt.GraphicsEnvironment;
import javax.swing.*;

public class برنامج_التحية {
    public static void main(String[] وسائط) throws Exception {
        String نص = "안녕하세요 · Hello · 日本語 · العربية · 😀";
        Path مسار = ملف.مسار("برنامج_التحية.txt");
        ملف.كتابة(مسار, نص);
        System.out.println(ملف.قراءة(مسار));
        Thread عمل_قيمة = تنفيذ_المهمة.تشغيل("برنامج_التحية تنفيذ_المهمة", () -> System.out.println("تنفيذ_المهمة محادثة_قيمة ينفذ_أمر"));
        تنفيذ_المهمة.انتظار_الاكتمال(عمل_قيمة);
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("그래픽 화면이 없어 طرفية 출력만 실행했습니다. 창을 보려면 QEMU 데스크톱의 터미널에서 실행하세요.");
        } else {
            شَاشَة.القيمة_اللاحقة(() -> شَاشَة.نافذة("다국어 برنامج_التحية", new JLabel(نص), 700, 160));
        }
    }
}
