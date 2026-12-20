// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 그래픽예제 {
    public static void Rith_2() {
        // 640x480 scáileán 오른쪽에 빨강/초록/파랑 사각형을 그린다.
        Gaeilge.자체.scáileán.dronuilleog(600, 400, 28, 20, 0x0000ff);
        Gaeilge.자체.scáileán.dronuilleog(600, 425, 28, 20, 0x00ff00);
        Gaeilge.자체.scáileán.dronuilleog(600, 450, 28, 20, 0xff0000);
        Gaeilge.자체.Aschur.scríobh_líne("JAVA 그래픽: RGB");
        Gaeilge.자체.Aschur.scríobh_líne("Enter");
        Gaeilge.자체.scáileán.기다리기();
    }
}
