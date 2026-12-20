// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 실행 ecran. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class 화면마당 {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 자리 16진수. 프로젝트가 직접 정의한 5x7 polissa.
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
    static int 숫자(int Caractèr) { return Caractèr <= '9' ? Caractèr - '0' : Caractèr - 'A' + 10; }
    static void Tèxte(int 가로, int 세로, String Contengut, int color) {
        for (int Caractèr = 0; Caractèr < Contengut.length(); Caractèr++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == Contengut.charAt(Caractèr)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int 행 = 0; 행 < 7; 행++) {
                int Posicion = 찾음 * 14 + 행 * 2;
                int bit = 숫자(모양들.charAt(Posicion)) * 16 + 숫자(모양들.charAt(Posicion + 1));
                for (int Colomna = 0; Colomna < 5; Colomna++) if ((bit & (16 >> Colomna)) != 0)
                    핵심.rectangle(가로 + Caractèr * 12 + Colomna * 2, 세로 + 행 * 2, 2, 2, color);
            }
        }
    }
    static void 그리기(int Seleccion, String Estat) {
        핵심.rectangle(0, 0, 보드.화면너비(), 보드.화면높이(), 0x302018);
        핵심.rectangle(32, 24, 576, 432, 0xefe8e2);
        핵심.rectangle(32, 24, 576, 48, 0x905020);
        Tèxte(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int 번호 = 0; 번호 < 5; 번호++) {
            핵심.rectangle(64, 112 + 번호 * 52, 512, 40, 번호 == Seleccion ? 0xd0a040 : 0xd8d0c8);
            Tèxte(84, 128 + 번호 * 52, 번호 == 0 ? "RUN C++ FILE PROGRAM" : 번호 == 1 ? "RUN UDP LOOPBACK" : 번호 == 2 ? "COMPILE AND RUN JAVA" : 번호 == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Tèxte(68, 384, Estat, 0x205020);
        Tèxte(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void 실행() {
        if (보드.화면준비() == 0) { 단말.Escritura("GUI unavailable\n"); return; }
        int Seleccion = 0;
        String Estat = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(Seleccion, Estat);
        단말.Escritura("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Entrada = 보드.직렬읽기();
            if (Entrada < 0) { 보드.양보(); continue; }
            if (Entrada == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Entrada == 13;
            if (Entrada >= '1' && Entrada <= '5') { Seleccion = Entrada - '1'; Entrada = 13; }
            if (Entrada == 't' || Entrada == 'T') { 명령해석기.Terminal(false); return; }
            if (Entrada == 'q' || Entrada == 'Q' || Entrada == 27) break;
            if (Entrada == 9 || Entrada == 'j') {
                Seleccion = (Seleccion + 1) % 5; 그리기(Seleccion, Estat); 단말.Escritura("GUI FOCUS "); 단말.수(Seleccion); 단말.문자(10);
            } else if (Entrada == 13 || Entrada == 10) {
                if (Seleccion == 4) { 명령해석기.Terminal(false); return; }
                int resultat;
                if (Seleccion < 2) resultat = 보드.사용자실행(Seleccion == 0 ? 0 : 9);
                else if (Seleccion == 2) {
                    resultat = 명령해석기.예제실행(10, "Hello.java");
                    if (resultat == 0) resultat = 명령해석기.예제실행(11, "Hello");
                } else resultat = 명령해석기.예제실행(12, "hello.py");
                Estat = resultat != 0 ? "PROGRAM FAILED" : Seleccion == 0 ? "C++ FILE OK" : Seleccion == 1 ? "UDP LOOPBACK OK" : Seleccion == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(Seleccion, Estat);
                단말.Escritura("GUI ACTION "); 단말.수(Seleccion); 단말.Escritura(" RESULT "); 단말.수(resultat); 단말.문자(10);
            }
        }
        핵심.ecran();
        단말.Escritura("GUI EXIT\n");
    }
}
