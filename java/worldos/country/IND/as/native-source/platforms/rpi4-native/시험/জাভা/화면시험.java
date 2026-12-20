// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        한국어.자체.ইস্ক্ৰিন.사각형(400, 400, 20, 20, 0x123456);
        try { 한국어.자체.ইস্ক্ৰিন.사각형(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("ইস্ক্ৰিন ক্লিপ অস্বীকাৰ_কৰক"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
