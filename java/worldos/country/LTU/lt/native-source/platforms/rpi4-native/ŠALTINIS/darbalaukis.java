// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 Vykdyti_komanda 화면. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * savas 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class darbalaukis {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 vietos_rodyklė 16진수. 프로젝트가 직접 정의한 5x7 šriftas_VALUE.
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
    static int skaitmuo_VALUE(int simbolis_VALUE_068c2631) { return simbolis_VALUE_068c2631 <= '9' ? simbolis_VALUE_068c2631 - '0' : simbolis_VALUE_068c2631 - 'A' + 10; }
    static void Tekstas(int 가로, int segmentas_padėtis, String Turinys_VALUE, int spalva) {
        for (int simbolis_VALUE_068c2631 = 0; simbolis_VALUE_068c2631 < Turinys_VALUE.length(); simbolis_VALUE_068c2631++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == Turinys_VALUE.charAt(simbolis_VALUE_068c2631)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int ROW_VALUE = 0; ROW_VALUE < 7; ROW_VALUE++) {
                int Pozicija = 찾음 * 14 + ROW_VALUE * 2;
                int bitas_VALUE = skaitmuo_VALUE(모양들.charAt(Pozicija)) * 16 + skaitmuo_VALUE(모양들.charAt(Pozicija + 1));
                for (int COLUMN_VALUE = 0; COLUMN_VALUE < 5; COLUMN_VALUE++) if ((bitas_VALUE & (16 >> COLUMN_VALUE)) != 0)
                    branduolys.stačiakampis(가로 + simbolis_VALUE_068c2631 * 12 + COLUMN_VALUE * 2, segmentas_padėtis + ROW_VALUE * 2, 2, 2, spalva);
            }
        }
    }
    static void 그리기(int žymėjimas_VALUE, String Būsena_VALUE) {
        branduolys.stačiakampis(0, 0, Lenta.화면너비(), Lenta.화면높이(), 0x302018);
        branduolys.stačiakampis(32, 24, 576, 432, 0xefe8e2);
        branduolys.stačiakampis(32, 24, 576, 48, 0x905020);
        Tekstas(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            branduolys.stačiakampis(64, 112 + INDEX * 52, 512, 40, INDEX == žymėjimas_VALUE ? 0xd0a040 : 0xd8d0c8);
            Tekstas(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Tekstas(68, 384, Būsena_VALUE, 0x205020);
        Tekstas(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void Vykdyti_komanda() {
        if (Lenta.화면준비() == 0) { 단말.Rašymas("GUI unavailable\n"); return; }
        int žymėjimas_VALUE = 0;
        String Būsena_VALUE = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(žymėjimas_VALUE, Būsena_VALUE);
        단말.Rašymas("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Įvesti = Lenta.직렬읽기();
            if (Įvesti < 0) { Lenta.YIELD_CPU(); continue; }
            if (Įvesti == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Įvesti == 13;
            if (Įvesti >= '1' && Įvesti <= '5') { žymėjimas_VALUE = Įvesti - '1'; Įvesti = 13; }
            if (Įvesti == 't' || Įvesti == 'T') { 명령해석기.Terminalas(false); return; }
            if (Įvesti == 'q' || Įvesti == 'Q' || Įvesti == 27) break;
            if (Įvesti == 9 || Įvesti == 'j') {
                žymėjimas_VALUE = (žymėjimas_VALUE + 1) % 5; 그리기(žymėjimas_VALUE, Būsena_VALUE); 단말.Rašymas("GUI FOCUS "); 단말.numeris(žymėjimas_VALUE); 단말.문자(10);
            } else if (Įvesti == 13 || Įvesti == 10) {
                if (žymėjimas_VALUE == 4) { 명령해석기.Terminalas(false); return; }
                int REZULTATAS;
                if (žymėjimas_VALUE < 2) REZULTATAS = Lenta.vykdyti_naudotojas_programa(žymėjimas_VALUE == 0 ? 0 : 9);
                else if (žymėjimas_VALUE == 2) {
                    REZULTATAS = 명령해석기.예제실행(10, "Hello.java");
                    if (REZULTATAS == 0) REZULTATAS = 명령해석기.예제실행(11, "Hello");
                } else REZULTATAS = 명령해석기.예제실행(12, "hello.py");
                Būsena_VALUE = REZULTATAS != 0 ? "PROGRAM FAILED" : žymėjimas_VALUE == 0 ? "C++ FILE OK" : žymėjimas_VALUE == 1 ? "UDP LOOPBACK OK" : žymėjimas_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(žymėjimas_VALUE, Būsena_VALUE);
                단말.Rašymas("GUI ACTION "); 단말.numeris(žymėjimas_VALUE); 단말.Rašymas(" RESULT "); 단말.numeris(REZULTATAS); 단말.문자(10);
            }
        }
        branduolys.화면();
        단말.Rašymas("GUI EXIT\n");
    }
}
