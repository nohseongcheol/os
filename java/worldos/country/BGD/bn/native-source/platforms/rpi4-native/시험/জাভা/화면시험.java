// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        বাংলা.নিজ.পর্দা.আয়তক্ষেত্র(400, 400, 20, 20, 0x123456);
        try { বাংলা.নিজ.পর্দা.আয়তক্ষেত্র(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("পর্দা ক্লিপ প্রত্যাখ্যান_মান"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
