// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.연결통로;
import 한국어.자체.실행인수;
import 한국어.자체.전문통로;
import 한국어.자체.문자;
import 한국어.자체.Wudaće;
import 한국어.자체.검사;
import 한국어.자체.입력흐름;
import 한국어.자체.입출력예외;

public class 네트워크예제 {
    public static void 시작() throws 입출력예외 {
        // Host: python3 Nastroje/예제되돌림.py --tcp-port 9000 --udp-port 9001
        연결통로 연결 = 연결통로.Wočinić("10.0.2.2", 문자.정수읽기(실행인수.글(0)));
        try {
            연결.대기시간(700);
            byte[] 보낼글 = 문자.부호화("JAVA TCP hsb\n");
            연결.Wudaće().Pisać(보낼글);
            입력흐름 Zapodaće = 연결.Zapodaće();
            for (int čisło = 0; čisło < 문자.바이트수(보낼글); čisło++) {
                검사.참인지(Zapodaće.Čitać() == (보낼글[čisło] & 255), "TCP 응답 불일치");
            }
        } finally { 연결.Začinić(); }
        전문통로 종단 = 전문통로.Wočinić(0);
        try {
            종단.대기시간(700);
            종단.Pósłać("10.0.2.2", 문자.정수읽기(실행인수.글(1)), "JAVA UDP hsb");
            검사.참인지(문자.같음(종단.받기(), "JAVA UDP hsb"), "UDP 응답 불일치");
        } finally { 종단.Začinić(); }
        Wudaće.줄쓰기("JAVA 네트워크 확인: TCP UDP hsb");
    }
}
