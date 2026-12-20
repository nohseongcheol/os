// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class ExempleDibuix {
    public static void Executa_2() {
        // 640x480 화면 오른쪽에 빨강/초록/파랑 사각형을 그린다.
        Català.propi.화면.rectangle(600, 400, 28, 20, 0x0000ff);
        Català.propi.화면.rectangle(600, 425, 28, 20, 0x00ff00);
        Català.propi.화면.rectangle(600, 450, 28, 20, 0xff0000);
        Català.propi.Sortida.escriure_línia("JAVA 그래픽: RGB");
        Català.propi.Sortida.escriure_línia("Enter");
        Català.propi.화면.기다리기();
    }
}
