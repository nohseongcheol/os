// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        नेपाली.निज.पर्दा.사각형(400, 400, 20, 20, 0x123456);
        try { नेपाली.निज.पर्दा.사각형(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("पर्दा क्लिप अस्वीकार_गर्नुहोस्"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
