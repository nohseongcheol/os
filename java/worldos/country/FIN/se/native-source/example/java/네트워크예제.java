// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.연결통로;
import 한국어.자체.실행인수;
import 한국어.자체.전문통로;
import 한국어.자체.čálamearka;
import 한국어.자체.출력;
import 한국어.자체.검사;
import 한국어.자체.입력흐름;
import 한국어.자체.입출력예외;

public class 네트워크예제 {
    public static void 시작() throws 입출력예외 {
        // 호스트: python3 Reaiddut/예제되돌림.py --tcp-port 9000 --udp-port 9001
        연결통로 연결 = 연결통로.Raba("10.0.2.2", čálamearka.정수읽기(실행인수.teaksta(0)));
        try {
            연결.대기시간(700);
            byte[] 보낼글 = čálamearka.부호화("JAVA TCP se\n");
            연결.출력().Čále(보낼글);
            입력흐름 biebman = 연결.biebman();
            for (int nummar = 0; nummar < čálamearka.바이트수(보낼글); nummar++) {
                검사.참인지(biebman.Loga() == (보낼글[nummar] & 255), "TCP 응답 불일치");
            }
        } finally { 연결.Gidde(); }
        전문통로 종단 = 전문통로.Raba(0);
        try {
            종단.대기시간(700);
            종단.보내기("10.0.2.2", čálamearka.정수읽기(실행인수.teaksta(1)), "JAVA UDP se");
            검사.참인지(čálamearka.같음(종단.받기(), "JAVA UDP se"), "UDP 응답 불일치");
        } finally { 종단.Gidde(); }
        출력.줄쓰기("JAVA neahtta 확인: TCP UDP se");
    }
}
