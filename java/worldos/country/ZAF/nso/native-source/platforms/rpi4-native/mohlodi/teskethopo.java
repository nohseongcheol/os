// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 phethagatša_taelo Sekirini. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class teskethopo {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 자리 16진수. 프로젝트가 직접 정의한 5x7 fonte_boleng.
    static String 모양들 =
        "0E11111F111111" + "1E11111E11111E" + "0F10101010100F" + "1E11111111111E" +
        "1F10101E10101F" + "1F10101E101010" + "0F10101711110F" + "1111111F111111" +
        "0E04040404040E" + "0702020212120C" + "11121418141211" + "1010101010101F" +
        "111B1515111111" + "11191915131311" + "0E11111111110E" + "1E11111E101010" +
        "0E11111115120D" + "1E11111E141211" + "0F10100E01011E" + "1F040404040404" +
        "1111111111110E" + "11111111110A04" + "11111115151B11" + "11110A040A1111" +
        "11110A04040404" + "1F01020408101F" + "0E11131519110E" + "040C040404040E" +
        "0E11010204081F" + "1E01010601011E" + "02060A121F0202" + "1F10101E01011E" +
        "0E10101E11110E" + "1F010204080808" + "0E11110E11110E" + "0E11110F01010E" +
        "0004041F040400" + "0000001F000000" + "00000000000C0C" + "000C0C000C0C00";
    static int 숫자(int tlhaka_boleng) { return tlhaka_boleng <= '9' ? tlhaka_boleng - '0' : tlhaka_boleng - 'A' + 10; }
    static void Sengwalwa(int 가로, int 세로, String Diteng_boleng, int mmala) {
        for (int tlhaka_boleng = 0; tlhaka_boleng < Diteng_boleng.length(); tlhaka_boleng++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == Diteng_boleng.charAt(tlhaka_boleng)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int rei_boleng = 0; rei_boleng < 7; rei_boleng++) {
                int Boemo = 찾음 * 14 + rei_boleng * 2;
                int paente_boleng = 숫자(모양들.charAt(Boemo)) * 16 + 숫자(모양들.charAt(Boemo + 1));
                for (int kholomo_boleng = 0; kholomo_boleng < 5; kholomo_boleng++) if ((paente_boleng & (16 >> kholomo_boleng)) != 0)
                    khenele.사각형(가로 + tlhaka_boleng * 12 + kholomo_boleng * 2, 세로 + rei_boleng * 2, 2, 2, mmala);
            }
        }
    }
    static void 그리기(int kgetho_boleng, String boemo_boleng) {
        khenele.사각형(0, 0, 보드.화면너비(), 보드.화면높이(), 0x302018);
        khenele.사각형(32, 24, 576, 432, 0xefe8e2);
        khenele.사각형(32, 24, 576, 48, 0x905020);
        Sengwalwa(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int lokela = 0; lokela < 5; lokela++) {
            khenele.사각형(64, 112 + lokela * 52, 512, 40, lokela == kgetho_boleng ? 0xd0a040 : 0xd8d0c8);
            Sengwalwa(84, 128 + lokela * 52, lokela == 0 ? "RUN C++ FILE PROGRAM" : lokela == 1 ? "RUN UDP LOOPBACK" : lokela == 2 ? "COMPILE AND RUN JAVA" : lokela == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Sengwalwa(68, 384, boemo_boleng, 0x205020);
        Sengwalwa(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void phethagatša_taelo() {
        if (보드.화면준비() == 0) { 단말.Ngwala("GUI unavailable\n"); return; }
        int kgetho_boleng = 0;
        String boemo_boleng = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(kgetho_boleng, boemo_boleng);
        단말.Ngwala("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Tlaleletšo = 보드.직렬읽기();
            if (Tlaleletšo < 0) { 보드.e_thibetšwe_CPU(); continue; }
            if (Tlaleletšo == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Tlaleletšo == 13;
            if (Tlaleletšo >= '1' && Tlaleletšo <= '5') { kgetho_boleng = Tlaleletšo - '1'; Tlaleletšo = 13; }
            if (Tlaleletšo == 't' || Tlaleletšo == 'T') { 명령해석기.터미널(false); return; }
            if (Tlaleletšo == 'q' || Tlaleletšo == 'Q' || Tlaleletšo == 27) break;
            if (Tlaleletšo == 9 || Tlaleletšo == 'j') {
                kgetho_boleng = (kgetho_boleng + 1) % 5; 그리기(kgetho_boleng, boemo_boleng); 단말.Ngwala("GUI FOCUS "); 단말.수(kgetho_boleng); 단말.문자(10);
            } else if (Tlaleletšo == 13 || Tlaleletšo == 10) {
                if (kgetho_boleng == 4) { 명령해석기.터미널(false); return; }
                int 결과;
                if (kgetho_boleng < 2) 결과 = 보드.sepetša_mošomiši_tirišo(kgetho_boleng == 0 ? 0 : 9);
                else if (kgetho_boleng == 2) {
                    결과 = 명령해석기.예제실행(10, "Hello.java");
                    if (결과 == 0) 결과 = 명령해석기.예제실행(11, "Hello");
                } else 결과 = 명령해석기.예제실행(12, "hello.py");
                boemo_boleng = 결과 != 0 ? "PROGRAM FAILED" : kgetho_boleng == 0 ? "C++ FILE OK" : kgetho_boleng == 1 ? "UDP LOOPBACK OK" : kgetho_boleng == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(kgetho_boleng, boemo_boleng);
                단말.Ngwala("GUI ACTION "); 단말.수(kgetho_boleng); 단말.Ngwala(" RESULT "); 단말.수(결과); 단말.문자(10);
            }
        }
        khenele.Sekirini();
        단말.Ngwala("GUI EXIT\n");
    }
}
