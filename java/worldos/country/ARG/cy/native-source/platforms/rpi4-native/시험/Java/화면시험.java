// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        Cymraeg.자체.Sgrin.cyfongl(400, 400, 20, 20, 0x123456);
        try { Cymraeg.자체.Sgrin.cyfongl(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("Sgrin clip gwrthod_VALUE"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
