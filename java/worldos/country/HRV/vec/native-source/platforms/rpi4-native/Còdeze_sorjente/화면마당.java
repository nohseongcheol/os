// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 실행 화면. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class 화면마당 {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 자리 16진수. 프로젝트가 직접 정의한 5x7 Caràtare.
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
    static int 숫자(int 글자) { return 글자 <= '9' ? 글자 - '0' : 글자 - 'A' + 10; }
    static void 글(int 가로, int 세로, String Contenjùo, int cołore) {
        for (int 글자 = 0; 글자 < Contenjùo.length(); 글자++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == Contenjùo.charAt(글자)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int Riga = 0; Riga < 7; Riga++) {
                int posision = 찾음 * 14 + Riga * 2;
                int 비트 = 숫자(모양들.charAt(posision)) * 16 + 숫자(모양들.charAt(posision + 1));
                for (int Cołona = 0; Cołona < 5; Cołona++) if ((비트 & (16 >> Cołona)) != 0)
                    핵심.사각형(가로 + 글자 * 12 + Cołona * 2, 세로 + Riga * 2, 2, 2, cołore);
            }
        }
    }
    static void 그리기(int Sełesion, String 상태) {
        핵심.사각형(0, 0, 보드.화면너비(), 보드.화면높이(), 0x302018);
        핵심.사각형(32, 24, 576, 432, 0xefe8e2);
        핵심.사각형(32, 24, 576, 48, 0x905020);
        글(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int 번호 = 0; 번호 < 5; 번호++) {
            핵심.사각형(64, 112 + 번호 * 52, 512, 40, 번호 == Sełesion ? 0xd0a040 : 0xd8d0c8);
            글(84, 128 + 번호 * 52, 번호 == 0 ? "RUN C++ FILE PROGRAM" : 번호 == 1 ? "RUN UDP LOOPBACK" : 번호 == 2 ? "COMPILE AND RUN JAVA" : 번호 == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        글(68, 384, 상태, 0x205020);
        글(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void 실행() {
        if (보드.화면준비() == 0) { 단말.쓰기("GUI unavailable\n"); return; }
        int Sełesion = 0;
        String 상태 = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(Sełesion, 상태);
        단말.쓰기("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Dijitasion = 보드.직렬읽기();
            if (Dijitasion < 0) { 보드.양보(); continue; }
            if (Dijitasion == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Dijitasion == 13;
            if (Dijitasion >= '1' && Dijitasion <= '5') { Sełesion = Dijitasion - '1'; Dijitasion = 13; }
            if (Dijitasion == 't' || Dijitasion == 'T') { 명령해석기.터미널(false); return; }
            if (Dijitasion == 'q' || Dijitasion == 'Q' || Dijitasion == 27) break;
            if (Dijitasion == 9 || Dijitasion == 'j') {
                Sełesion = (Sełesion + 1) % 5; 그리기(Sełesion, 상태); 단말.쓰기("GUI FOCUS "); 단말.nùmaro(Sełesion); 단말.문자(10);
            } else if (Dijitasion == 13 || Dijitasion == 10) {
                if (Sełesion == 4) { 명령해석기.터미널(false); return; }
                int rexultà;
                if (Sełesion < 2) rexultà = 보드.사용자실행(Sełesion == 0 ? 0 : 9);
                else if (Sełesion == 2) {
                    rexultà = 명령해석기.예제실행(10, "Hello.java");
                    if (rexultà == 0) rexultà = 명령해석기.예제실행(11, "Hello");
                } else rexultà = 명령해석기.예제실행(12, "hello.py");
                상태 = rexultà != 0 ? "PROGRAM FAILED" : Sełesion == 0 ? "C++ FILE OK" : Sełesion == 1 ? "UDP LOOPBACK OK" : Sełesion == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(Sełesion, 상태);
                단말.쓰기("GUI ACTION "); 단말.nùmaro(Sełesion); 단말.쓰기(" RESULT "); 단말.nùmaro(rexultà); 단말.문자(10);
            }
        }
        핵심.화면();
        단말.쓰기("GUI EXIT\n");
    }
}
