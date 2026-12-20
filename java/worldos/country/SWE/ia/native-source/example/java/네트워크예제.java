// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.연결통로;
import 한국어.자체.실행인수;
import 한국어.자체.전문통로;
import 한국어.자체.문자;
import 한국어.자체.Exito;
import 한국어.자체.검사;
import 한국어.자체.입력흐름;
import 한국어.자체.입출력예외;

public class 네트워크예제 {
    public static void Exeque() throws 입출력예외 {
        // 호스트: python3 Instrumentos/예제되돌림.py --tcp-port 9000 --udp-port 9001
        연결통로 Connecter = 연결통로.Aperir("10.0.2.2", 문자.정수읽기(실행인수.texto(0)));
        try {
            Connecter.대기시간(700);
            byte[] 보낼글 = 문자.부호화("JAVA TCP ia\n");
            Connecter.Exito().Scribe(보낼글);
            입력흐름 입력 = Connecter.입력();
            for (int numero = 0; numero < 문자.바이트수(보낼글); numero++) {
                검사.참인지(입력.Lege() == (보낼글[numero] & 255), "TCP 응답 불일치");
            }
        } finally { Connecter.Clauder(); }
        전문통로 종단 = 전문통로.Aperir(0);
        try {
            종단.대기시간(700);
            종단.보내기("10.0.2.2", 문자.정수읽기(실행인수.texto(1)), "JAVA UDP ia");
            검사.참인지(문자.같음(종단.받기(), "JAVA UDP ia"), "UDP 응답 불일치");
        } finally { 종단.Clauder(); }
        Exito.줄쓰기("JAVA 네트워크 확인: TCP UDP ia");
    }
}
