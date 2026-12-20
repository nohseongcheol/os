// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 화면시험 {
    public static void main(String[] args) {
        ગુજરાતી.자체.સ્ક્રીન.લંબચોરસ(400, 400, 20, 20, 0x123456);
        try { ગુજરાતી.자체.સ્ક્રીન.લંબચોરસ(639, 479, 2, 2, 0); } catch (IllegalArgumentException e) { System.out.println("સ્ક્રીન ક્લિપ નકારો_મૂલ્ય"); }
        System.out.println("JAVA FRAMEBUFFER PASS");
    }
}
