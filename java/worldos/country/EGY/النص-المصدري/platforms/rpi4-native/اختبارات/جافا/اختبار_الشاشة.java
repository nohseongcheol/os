// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class اختبار_الشاشة {
    public static void main(String[] args) {
        العربية.ذاتي.شَاشَة.مستطيل(400, 400, 20, 20, 0x123456);
        try { العربية.ذاتي.شَاشَة.مستطيل(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("شَاشَة يقص يرفض_قيمة"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
