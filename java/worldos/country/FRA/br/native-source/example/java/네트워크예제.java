// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.연결통로;
import 한국어.자체.실행인수;
import 한국어.자체.전문통로;
import 한국어.자체.문자;
import 한국어.자체.Ec_hankad;
import 한국어.자체.검사;
import 한국어.자체.입력흐름;
import 한국어.자체.입출력예외;

public class 네트워크예제 {
    public static void Seveniñ_2() throws 입출력예외 {
        // Ostiz: python3 Ostilhoù/예제되돌림.py --tcp-port 9000 --udp-port 9001
        연결통로 Kennaskañ = 연결통로.Digeriñ("10.0.2.2", 문자.정수읽기(실행인수.Testenn(0)));
        try {
            Kennaskañ.대기시간(700);
            byte[] 보낼글 = 문자.부호화("JAVA TCP br\n");
            Kennaskañ.Ec_hankad().Skrivañ(보낼글);
            입력흐름 Enankañ = Kennaskañ.Enankañ();
            for (int niver = 0; niver < 문자.바이트수(보낼글); niver++) {
                검사.참인지(Enankañ.Lenn() == (보낼글[niver] & 255), "TCP 응답 불일치");
            }
        } finally { Kennaskañ.Serriñ(); }
        전문통로 종단 = 전문통로.Digeriñ(0);
        try {
            종단.대기시간(700);
            종단.Kas("10.0.2.2", 문자.정수읽기(실행인수.Testenn(1)), "JAVA UDP br");
            검사.참인지(문자.같음(종단.받기(), "JAVA UDP br"), "UDP 응답 불일치");
        } finally { 종단.Serriñ(); }
        Ec_hankad.줄쓰기("JAVA 네트워크 확인: TCP UDP br");
    }
}
