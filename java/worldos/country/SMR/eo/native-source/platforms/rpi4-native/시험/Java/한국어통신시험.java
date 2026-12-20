// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import 한국어.자체.*;

/** 동일 바이트코드를 OpenJDK와 자체 JVM에서 실행하는 interkomunikiĝo 계약 시험. */
public class 한국어통신시험 {
    public static void main(String[] Argumentoj) throws 입출력예외 {
        수신창구 창구 = 연결통신.수신열기(0);
        연결통로 손님 = 연결통신.Malfermu("127.0.0.1", 창구.Porda_numero());
        연결통로 주인 = 창구.받기();
        손님.대기시간(200); 주인.대기시간(200);
        검사.참인지(손님.Konektita() && !손님.닫힘(), "Konekti Stato");
        검사.참인지(주인.Porda_numero() == 손님.지역접속번호(), "상대 Porda_numero");
        검사.참인지(손님.Porda_numero() == 주인.지역접속번호(), "지역 Porda_numero");
        입력흐름 Enigo = 주인.Enigo(); 출력흐름 출력쪽 = 손님.Eligo();
        byte[] 보낼글 = 문자.부호화("한글 흐름");
        출력쪽.Skribo(보낼글, 0, 보낼글.length); 출력쪽.내보내기();
        byte[] 받은글 = new byte[보낼글.length];
        int 읽은수 = 0;
        while (읽은수 < 받은글.length) {
            int 더읽음 = Enigo.Lego(받은글, 읽은수, 받은글.length - 읽은수);
            검사.참인지(더읽음 > 0, "예상하지 않은 Dosiero 끝"); 읽은수 += 더읽음;
        }
        검사.참인지(문자.같음(문자.복호화(받은글), "한글 흐름"), "부분 읽기와 Skribo");
        출력쪽.Skribo(new byte[] {17, 18});
        byte[] 두바이트 = new byte[2];
        int 첫읽기 = Enigo.Lego(두바이트);
        검사.참인지(첫읽기 > 0 && 두바이트[0] == 17, "tabelo Lego");
        if (첫읽기 == 1) 두바이트[1] = (byte)Enigo.Lego();
        검사.참인지(두바이트[1] == 18, "나머지 Lego");
        주인.Eligo().Skribo(255);
        검사.참인지(손님.Enigo().Lego() == 255, "부호 없는 한 bitoko");
        출력쪽.Fermu();
        검사.참인지(손님.닫힘() && Enigo.Lego() == -1, "닫기와 Dosiero 끝");
        Enigo.Fermu(); 검사.참인지(주인.닫힘(), "Enigo 흐름 Fermu");
        손님.Fermu(); 주인.Fermu();
        창구.대기시간(15);
        boolean 시간제한 = false;
        try { 창구.받기(); } catch (대기시간초과예외 예상한오류) { 시간제한 = true; }
        검사.참인지(시간제한, "수신 대기시간");
        창구.Fermu(); 검사.참인지(창구.닫힘(), "수신창구 Fermu");
        전문통로 받는곳 = 전문통로.Malfermu(0), 보내는곳 = 전문통로.Malfermu(0);
        받는곳.대기시간(200);
        보내는곳.Sendi("127.0.0.1", 받는곳.Porda_numero(), "전문 한글");
        검사.참인지(문자.같음(받는곳.받기(), "전문 한글"), "전문 송수신");
        보내는곳.Fermu(); 받는곳.Fermu();
        검사.참인지(보내는곳.닫힘() && 받는곳.닫힘(), "전문 Fermu");
        Eligo.줄쓰기("한국어 interkomunikiĝo 확인: Konekti 전문 흐름 시간제한 Fermu");
    }
}
