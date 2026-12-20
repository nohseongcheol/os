// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 그래픽예제 {
    public static void ihuriro() {
        // 640x480 Ikirahuri 오른쪽에 빨강/초록/파랑 사각형을 그린다.
        Ikinyarwanda.자체.Ikirahuri.사각형(600, 400, 28, 20, 0x0000ff);
        Ikinyarwanda.자체.Ikirahuri.사각형(600, 425, 28, 20, 0x00ff00);
        Ikinyarwanda.자체.Ikirahuri.사각형(600, 450, 28, 20, 0xff0000);
        Ikinyarwanda.자체.출력.kwandika_umurongo("JAVA 그래픽: RGB");
        Ikinyarwanda.자체.출력.kwandika_umurongo("Enter");
        Ikinyarwanda.자체.Ikirahuri.기다리기();
    }
}
