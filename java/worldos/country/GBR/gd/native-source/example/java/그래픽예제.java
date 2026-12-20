// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 그래픽예제 {
    public static void ruith() {
        // 640x480 sgàilean 오른쪽에 빨강/초록/파랑 사각형을 그린다.
        한국어.자체.sgàilean.dronn_uileannag(600, 400, 28, 20, 0x0000ff);
        한국어.자체.sgàilean.dronn_uileannag(600, 425, 28, 20, 0x00ff00);
        한국어.자체.sgàilean.dronn_uileannag(600, 450, 28, 20, 0xff0000);
        한국어.자체.às_chur.sgrìobh_loidhne("JAVA 그래픽: RGB");
        한국어.자체.às_chur.sgrìobh_loidhne("Enter");
        한국어.자체.sgàilean.기다리기();
    }
}
