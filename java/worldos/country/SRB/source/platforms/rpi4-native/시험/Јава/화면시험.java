// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        한국어.자체.Екран.사각형(400, 400, 20, 20, 0x123456);
        try { 한국어.자체.Екран.사각형(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("Екран клип одбацити_вриједност_e3ecc00b"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
