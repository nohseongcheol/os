// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.연결통로;
import 한국어.자체.실행인수;
import 한국어.자체.전문통로;
import 한국어.자체.asekkil;
import 한국어.자체.tuffɣa;
import 한국어.자체.검사;
import 한국어.자체.입력흐름;
import 한국어.자체.입출력예외;

public class 네트워크예제 {
    public static void 시작() throws 입출력예외 {
        // Asneftaɣ: python3 Ifecka/예제되돌림.py --tcp-port 9000 --udp-port 9001
        연결통로 Qqen = 연결통로.Ldi("10.0.2.2", asekkil.정수읽기(실행인수.글(0)));
        try {
            Qqen.대기시간(700);
            byte[] 보낼글 = asekkil.부호화("JAVA TCP kab\n");
            Qqen.tuffɣa().쓰기(보낼글);
            입력흐름 Anekcam = Qqen.Anekcam();
            for (int 수 = 0; 수 < asekkil.바이트수(보낼글); 수++) {
                검사.참인지(Anekcam.읽기() == (보낼글[수] & 255), "TCP 응답 불일치");
            }
        } finally { Qqen.Mdel(); }
        전문통로 종단 = 전문통로.Ldi(0);
        try {
            종단.대기시간(700);
            종단.Azen("10.0.2.2", asekkil.정수읽기(실행인수.글(1)), "JAVA UDP kab");
            검사.참인지(asekkil.같음(종단.받기(), "JAVA UDP kab"), "UDP 응답 불일치");
        } finally { 종단.Mdel(); }
        tuffɣa.줄쓰기("JAVA 네트워크 확인: TCP UDP kab");
    }
}
