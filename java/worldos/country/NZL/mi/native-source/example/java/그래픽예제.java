// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 그래픽예제 {
    public static void whakahaere() {
        // 640x480 mata 오른쪽에 빨강/초록/파랑 사각형을 그린다.
        Reo_Māori.자체.mata.tapawhā(600, 400, 28, 20, 0x0000ff);
        Reo_Māori.자체.mata.tapawhā(600, 425, 28, 20, 0x00ff00);
        Reo_Māori.자체.mata.tapawhā(600, 450, 28, 20, 0xff0000);
        Reo_Māori.자체.huaputa.tuhi_hononga("JAVA 그래픽: RGB");
        Reo_Māori.자체.huaputa.tuhi_hononga("Enter");
        Reo_Māori.자체.mata.기다리기();
    }
}
