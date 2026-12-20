// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 실행 ekrano. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class 화면마당 {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 자리 16진수. 프로젝트가 직접 정의한 5x7 tiparo.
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
    static int 숫자(int signo) { return signo <= '9' ? signo - '0' : signo - 'A' + 10; }
    static void Teksto(int 가로, int 세로, String enhavo, int koloro) {
        for (int signo = 0; signo < enhavo.length(); signo++) {
            int 찾음 = -1;
            for (int kandidato = 0; kandidato < 문자들.length(); kandidato++) if (문자들.charAt(kandidato) == enhavo.charAt(signo)) 찾음 = kandidato;
            if (찾음 < 0) continue;
            for (int horizontalo = 0; horizontalo < 7; horizontalo++) {
                int pozicio = 찾음 * 14 + horizontalo * 2;
                int bito = 숫자(모양들.charAt(pozicio)) * 16 + 숫자(모양들.charAt(pozicio + 1));
                for (int kolumno = 0; kolumno < 5; kolumno++) if ((bito & (16 >> kolumno)) != 0)
                    핵심.ortangulo(가로 + signo * 12 + kolumno * 2, 세로 + horizontalo * 2, 2, 2, koloro);
            }
        }
    }
    static void 그리기(int Elekto, String Stato) {
        핵심.ortangulo(0, 0, 보드.화면너비(), 보드.화면높이(), 0x302018);
        핵심.ortangulo(32, 24, 576, 432, 0xefe8e2);
        핵심.ortangulo(32, 24, 576, 48, 0x905020);
        Teksto(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int indekso = 0; indekso < 5; indekso++) {
            핵심.ortangulo(64, 112 + indekso * 52, 512, 40, indekso == Elekto ? 0xd0a040 : 0xd8d0c8);
            Teksto(84, 128 + indekso * 52, indekso == 0 ? "RUN C++ FILE PROGRAM" : indekso == 1 ? "RUN UDP LOOPBACK" : indekso == 2 ? "COMPILE AND RUN JAVA" : indekso == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Teksto(68, 384, Stato, 0x205020);
        Teksto(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void 실행() {
        if (보드.화면준비() == 0) { terminalo.Skribo("GUI unavailable\n"); return; }
        int Elekto = 0;
        String Stato = "READY";
        boolean 앞줄 = ŝelo.앞줄;
        그리기(Elekto, Stato);
        terminalo.Skribo("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Enigo = 보드.직렬읽기();
            if (Enigo < 0) { 보드.양보(); continue; }
            if (Enigo == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Enigo == 13;
            if (Enigo >= '1' && Enigo <= '5') { Elekto = Enigo - '1'; Enigo = 13; }
            if (Enigo == 't' || Enigo == 'T') { ŝelo.Terminalo(false); return; }
            if (Enigo == 'q' || Enigo == 'Q' || Enigo == 27) break;
            if (Enigo == 9 || Enigo == 'j') {
                Elekto = (Elekto + 1) % 5; 그리기(Elekto, Stato); terminalo.Skribo("GUI FOCUS "); terminalo.nombro(Elekto); terminalo.문자(10);
            } else if (Enigo == 13 || Enigo == 10) {
                if (Elekto == 4) { ŝelo.Terminalo(false); return; }
                int rezulto;
                if (Elekto < 2) rezulto = 보드.사용자실행(Elekto == 0 ? 0 : 9);
                else if (Elekto == 2) {
                    rezulto = ŝelo.예제실행(10, "Hello.java");
                    if (rezulto == 0) rezulto = ŝelo.예제실행(11, "Hello");
                } else rezulto = ŝelo.예제실행(12, "hello.py");
                Stato = rezulto != 0 ? "PROGRAM FAILED" : Elekto == 0 ? "C++ FILE OK" : Elekto == 1 ? "UDP LOOPBACK OK" : Elekto == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(Elekto, Stato);
                terminalo.Skribo("GUI ACTION "); terminalo.nombro(Elekto); terminalo.Skribo(" RESULT "); terminalo.nombro(rezulto); terminalo.문자(10);
            }
        }
        핵심.ekrano();
        terminalo.Skribo("GUI EXIT\n");
    }
}
