// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        አማርኛ.자체.እስክሪን.사각형(400, 400, 20, 20, 0x123456);
        try { አማርኛ.자체.እስክሪን.사각형(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("እስክሪን ቅንጥብ አትቀበል_እሴት"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
