// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 Täida_käsk 화면. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * oma 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class töölaud {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 asukohaindeks 16진수. 프로젝트가 직접 정의한 5x7 font_VALUE.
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
    static int number_VALUE(int märk_VALUE) { return märk_VALUE <= '9' ? märk_VALUE - '0' : märk_VALUE - 'A' + 10; }
    static void Tekst(int 가로, int vertikaal_ametikoht, String Sisu_VALUE, int värvus) {
        for (int märk_VALUE = 0; märk_VALUE < Sisu_VALUE.length(); märk_VALUE++) {
            int 찾음 = -1;
            for (int kandidaat = 0; kandidaat < 문자들.length(); kandidaat++) if (문자들.charAt(kandidaat) == Sisu_VALUE.charAt(märk_VALUE)) 찾음 = kandidaat;
            if (찾음 < 0) continue;
            for (int ROW_VALUE = 0; ROW_VALUE < 7; ROW_VALUE++) {
                int Asukoht = 찾음 * 14 + ROW_VALUE * 2;
                int bitt_VALUE = number_VALUE(모양들.charAt(Asukoht)) * 16 + number_VALUE(모양들.charAt(Asukoht + 1));
                for (int veerg_VALUE = 0; veerg_VALUE < 5; veerg_VALUE++) if ((bitt_VALUE & (16 >> veerg_VALUE)) != 0)
                    tuum.ristkülik(가로 + märk_VALUE * 12 + veerg_VALUE * 2, vertikaal_ametikoht + ROW_VALUE * 2, 2, 2, värvus);
            }
        }
    }
    static void 그리기(int valim_VALUE, String Olek_VALUE) {
        tuum.ristkülik(0, 0, Tahvel.화면너비(), Tahvel.화면높이(), 0x302018);
        tuum.ristkülik(32, 24, 576, 432, 0xefe8e2);
        tuum.ristkülik(32, 24, 576, 48, 0x905020);
        Tekst(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            tuum.ristkülik(64, 112 + INDEX * 52, 512, 40, INDEX == valim_VALUE ? 0xd0a040 : 0xd8d0c8);
            Tekst(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Tekst(68, 384, Olek_VALUE, 0x205020);
        Tekst(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void Täida_käsk() {
        if (Tahvel.화면준비() == 0) { 단말.Kirjutamine("GUI unavailable\n"); return; }
        int valim_VALUE = 0;
        String Olek_VALUE = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(valim_VALUE, Olek_VALUE);
        단말.Kirjutamine("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Sisend = Tahvel.직렬읽기();
            if (Sisend < 0) { Tahvel.YIELD_CPU(); continue; }
            if (Sisend == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Sisend == 13;
            if (Sisend >= '1' && Sisend <= '5') { valim_VALUE = Sisend - '1'; Sisend = 13; }
            if (Sisend == 't' || Sisend == 'T') { 명령해석기.terminal(false); return; }
            if (Sisend == 'q' || Sisend == 'Q' || Sisend == 27) break;
            if (Sisend == 9 || Sisend == 'j') {
                valim_VALUE = (valim_VALUE + 1) % 5; 그리기(valim_VALUE, Olek_VALUE); 단말.Kirjutamine("GUI FOCUS "); 단말.number(valim_VALUE); 단말.문자(10);
            } else if (Sisend == 13 || Sisend == 10) {
                if (valim_VALUE == 4) { 명령해석기.terminal(false); return; }
                int TULEMUS;
                if (valim_VALUE < 2) TULEMUS = Tahvel.sari_kasutaja_programm(valim_VALUE == 0 ? 0 : 9);
                else if (valim_VALUE == 2) {
                    TULEMUS = 명령해석기.예제실행(10, "Hello.java");
                    if (TULEMUS == 0) TULEMUS = 명령해석기.예제실행(11, "Hello");
                } else TULEMUS = 명령해석기.예제실행(12, "hello.py");
                Olek_VALUE = TULEMUS != 0 ? "PROGRAM FAILED" : valim_VALUE == 0 ? "C++ FILE OK" : valim_VALUE == 1 ? "UDP LOOPBACK OK" : valim_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(valim_VALUE, Olek_VALUE);
                단말.Kirjutamine("GUI ACTION "); 단말.number(valim_VALUE); 단말.Kirjutamine(" RESULT "); 단말.number(TULEMUS); 단말.문자(10);
            }
        }
        tuum.화면();
        단말.Kirjutamine("GUI EXIT\n");
    }
}
