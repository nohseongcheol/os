// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        Македонски.자체.екра́н.правоа́голник(400, 400, 20, 20, 0x123456);
        try { Македонски.자체.екра́н.правоа́голник(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("екра́н клип одбива_VALUE"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
