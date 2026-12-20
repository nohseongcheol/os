// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 Rith_ordú scáileán. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class deasc {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 suíomh_INDEX 16진수. 프로젝트가 직접 정의한 5x7 clófhoireann_VALUE.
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
    static int digit_VALUE(int carachtar_VALUE) { return carachtar_VALUE <= '9' ? carachtar_VALUE - '0' : carachtar_VALUE - 'A' + 10; }
    static void Téacs(int 가로, int Ingearach_suíomh, String Inneachar_VALUE, int dath) {
        for (int carachtar_VALUE = 0; carachtar_VALUE < Inneachar_VALUE.length(); carachtar_VALUE++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == Inneachar_VALUE.charAt(carachtar_VALUE)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int ró_VALUE = 0; ró_VALUE < 7; ró_VALUE++) {
                int suíomh = 찾음 * 14 + ró_VALUE * 2;
                int giotán_VALUE = digit_VALUE(모양들.charAt(suíomh)) * 16 + digit_VALUE(모양들.charAt(suíomh + 1));
                for (int colún_VALUE = 0; colún_VALUE < 5; colún_VALUE++) if ((giotán_VALUE & (16 >> colún_VALUE)) != 0)
                    eithne.dronuilleog(가로 + carachtar_VALUE * 12 + colún_VALUE * 2, Ingearach_suíomh + ró_VALUE * 2, 2, 2, dath);
            }
        }
    }
    static void 그리기(int roghnú_VALUE, String staid_VALUE) {
        eithne.dronuilleog(0, 0, clár.화면너비(), clár.화면높이(), 0x302018);
        eithne.dronuilleog(32, 24, 576, 432, 0xefe8e2);
        eithne.dronuilleog(32, 24, 576, 48, 0x905020);
        Téacs(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            eithne.dronuilleog(64, 112 + INDEX * 52, 512, 40, INDEX == roghnú_VALUE ? 0xd0a040 : 0xd8d0c8);
            Téacs(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Téacs(68, 384, staid_VALUE, 0x205020);
        Téacs(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void Rith_ordú() {
        if (clár.화면준비() == 0) { 단말.Scríobh("GUI unavailable\n"); return; }
        int roghnú_VALUE = 0;
        String staid_VALUE = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(roghnú_VALUE, staid_VALUE);
        단말.Scríobh("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int ionchur = clár.직렬읽기();
            if (ionchur < 0) { clár.YIELD_CPU(); continue; }
            if (ionchur == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = ionchur == 13;
            if (ionchur >= '1' && ionchur <= '5') { roghnú_VALUE = ionchur - '1'; ionchur = 13; }
            if (ionchur == 't' || ionchur == 'T') { 명령해석기.Teirminéal(false); return; }
            if (ionchur == 'q' || ionchur == 'Q' || ionchur == 27) break;
            if (ionchur == 9 || ionchur == 'j') {
                roghnú_VALUE = (roghnú_VALUE + 1) % 5; 그리기(roghnú_VALUE, staid_VALUE); 단말.Scríobh("GUI FOCUS "); 단말.수(roghnú_VALUE); 단말.문자(10);
            } else if (ionchur == 13 || ionchur == 10) {
                if (roghnú_VALUE == 4) { 명령해석기.Teirminéal(false); return; }
                int tomhas;
                if (roghnú_VALUE < 2) tomhas = clár.rith_úsáideoir_clár(roghnú_VALUE == 0 ? 0 : 9);
                else if (roghnú_VALUE == 2) {
                    tomhas = 명령해석기.예제실행(10, "Hello.java");
                    if (tomhas == 0) tomhas = 명령해석기.예제실행(11, "Hello");
                } else tomhas = 명령해석기.예제실행(12, "hello.py");
                staid_VALUE = tomhas != 0 ? "PROGRAM FAILED" : roghnú_VALUE == 0 ? "C++ FILE OK" : roghnú_VALUE == 1 ? "UDP LOOPBACK OK" : roghnú_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(roghnú_VALUE, staid_VALUE);
                단말.Scríobh("GUI ACTION "); 단말.수(roghnú_VALUE); 단말.Scríobh(" RESULT "); 단말.수(tomhas); 단말.문자(10);
            }
        }
        eithne.scáileán();
        단말.Scríobh("GUI EXIT\n");
    }
}
