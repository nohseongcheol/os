// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        suomi.oma.kuvaruutu.suorakulmio(400, 400, 20, 20, 0x123456);
        try { suomi.oma.kuvaruutu.suorakulmio(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("kuvaruutu leikata hylkää_ARVO_e3ecc00b"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
