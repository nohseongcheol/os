// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.연결통로;
import 한국어.자체.실행인수;
import 한국어.자체.전문통로;
import 한국어.자체.문자;
import 한국어.자체.Eligo;
import 한국어.자체.검사;
import 한국어.자체.입력흐름;
import 한국어.자체.입출력예외;

public class 네트워크예제 {
    public static void Ruli() throws 입출력예외 {
        // servilo: python3 Iloj/예제되돌림.py --tcp-port 9000 --udp-port 9001
        연결통로 Konekti = 연결통로.Malfermu("10.0.2.2", 문자.정수읽기(실행인수.Teksto(0)));
        try {
            Konekti.대기시간(700);
            byte[] 보낼글 = 문자.부호화("JAVA TCP eo\n");
            Konekti.Eligo().Skribo(보낼글);
            입력흐름 Enigo = Konekti.Enigo();
            for (int nombro = 0; nombro < 문자.바이트수(보낼글); nombro++) {
                검사.참인지(Enigo.Lego() == (보낼글[nombro] & 255), "TCP 응답 불일치");
            }
        } finally { Konekti.Fermu(); }
        전문통로 종단 = 전문통로.Malfermu(0);
        try {
            종단.대기시간(700);
            종단.Sendi("10.0.2.2", 문자.정수읽기(실행인수.Teksto(1)), "JAVA UDP eo");
            검사.참인지(문자.같음(종단.받기(), "JAVA UDP eo"), "UDP 응답 불일치");
        } finally { 종단.Fermu(); }
        Eligo.줄쓰기("JAVA komputila_reto 확인: TCP UDP eo");
    }
}
