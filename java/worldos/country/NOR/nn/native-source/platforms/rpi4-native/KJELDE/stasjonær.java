// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 Utfør_kommando 화면. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class stasjonær {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 plassere_INDEX 16진수. 프로젝트가 직접 정의한 5x7 skrift_VALUE.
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
    static int siffer_VALUE(int teikn_VALUE) { return teikn_VALUE <= '9' ? teikn_VALUE - '0' : teikn_VALUE - 'A' + 10; }
    static void Tekst(int 가로, int vertikalvising_plassere, String Innhald_VALUE, int farge) {
        for (int teikn_VALUE = 0; teikn_VALUE < Innhald_VALUE.length(); teikn_VALUE++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == Innhald_VALUE.charAt(teikn_VALUE)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int ROW_VALUE = 0; ROW_VALUE < 7; ROW_VALUE++) {
                int Posisjon = 찾음 * 14 + ROW_VALUE * 2;
                int bit_VALUE = siffer_VALUE(모양들.charAt(Posisjon)) * 16 + siffer_VALUE(모양들.charAt(Posisjon + 1));
                for (int COLUMN_VALUE = 0; COLUMN_VALUE < 5; COLUMN_VALUE++) if ((bit_VALUE & (16 >> COLUMN_VALUE)) != 0)
                    kjerne.rektangel(가로 + teikn_VALUE * 12 + COLUMN_VALUE * 2, vertikalvising_plassere + ROW_VALUE * 2, 2, 2, farge);
            }
        }
    }
    static void 그리기(int merkt_område_VALUE, String status_VALUE) {
        kjerne.rektangel(0, 0, Tavle.화면너비(), Tavle.화면높이(), 0x302018);
        kjerne.rektangel(32, 24, 576, 432, 0xefe8e2);
        kjerne.rektangel(32, 24, 576, 48, 0x905020);
        Tekst(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            kjerne.rektangel(64, 112 + INDEX * 52, 512, 40, INDEX == merkt_område_VALUE ? 0xd0a040 : 0xd8d0c8);
            Tekst(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Tekst(68, 384, status_VALUE, 0x205020);
        Tekst(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void Utfør_kommando() {
        if (Tavle.화면준비() == 0) { 단말.Skriv("GUI unavailable\n"); return; }
        int merkt_område_VALUE = 0;
        String status_VALUE = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(merkt_område_VALUE, status_VALUE);
        단말.Skriv("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Inndata = Tavle.직렬읽기();
            if (Inndata < 0) { Tavle.YIELD_CPU(); continue; }
            if (Inndata == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Inndata == 13;
            if (Inndata >= '1' && Inndata <= '5') { merkt_område_VALUE = Inndata - '1'; Inndata = 13; }
            if (Inndata == 't' || Inndata == 'T') { 명령해석기.Terminal(false); return; }
            if (Inndata == 'q' || Inndata == 'Q' || Inndata == 27) break;
            if (Inndata == 9 || Inndata == 'j') {
                merkt_område_VALUE = (merkt_område_VALUE + 1) % 5; 그리기(merkt_område_VALUE, status_VALUE); 단말.Skriv("GUI FOCUS "); 단말.수(merkt_område_VALUE); 단말.문자(10);
            } else if (Inndata == 13 || Inndata == 10) {
                if (merkt_område_VALUE == 4) { 명령해석기.Terminal(false); return; }
                int forretningsmål;
                if (merkt_område_VALUE < 2) forretningsmål = Tavle.køyre_brukar_app(merkt_område_VALUE == 0 ? 0 : 9);
                else if (merkt_område_VALUE == 2) {
                    forretningsmål = 명령해석기.예제실행(10, "Hello.java");
                    if (forretningsmål == 0) forretningsmål = 명령해석기.예제실행(11, "Hello");
                } else forretningsmål = 명령해석기.예제실행(12, "hello.py");
                status_VALUE = forretningsmål != 0 ? "PROGRAM FAILED" : merkt_område_VALUE == 0 ? "C++ FILE OK" : merkt_område_VALUE == 1 ? "UDP LOOPBACK OK" : merkt_område_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(merkt_område_VALUE, status_VALUE);
                단말.Skriv("GUI ACTION "); 단말.수(merkt_område_VALUE); 단말.Skriv(" RESULT "); 단말.수(forretningsmål); 단말.문자(10);
            }
        }
        kjerne.화면();
        단말.Skriv("GUI EXIT\n");
    }
}
