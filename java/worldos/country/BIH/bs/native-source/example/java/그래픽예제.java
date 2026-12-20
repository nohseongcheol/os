// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 그래픽예제 {
    public static void Pokreni() {
        // 640x480 Ekran 오른쪽에 빨강/초록/파랑 사각형을 그린다.
        한국어.자체.Ekran.pravougaonik(600, 400, 28, 20, 0x0000ff);
        한국어.자체.Ekran.pravougaonik(600, 425, 28, 20, 0x00ff00);
        한국어.자체.Ekran.pravougaonik(600, 450, 28, 20, 0xff0000);
        한국어.자체.Ispis.pisati_redak("JAVA 그래픽: RGB");
        한국어.자체.Ispis.pisati_redak("Enter");
        한국어.자체.Ekran.기다리기();
    }
}
