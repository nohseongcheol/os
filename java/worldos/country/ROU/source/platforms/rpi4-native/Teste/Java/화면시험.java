// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        Română.propriu.ecran.dreptunghi(400, 400, 20, 20, 0x123456);
        try { Română.propriu.ecran.dreptunghi(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("ecran clip respinge_VALUE"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
