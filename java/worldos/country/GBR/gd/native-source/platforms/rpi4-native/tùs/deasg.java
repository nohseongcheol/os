// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 gnìomhaich_àithne sgàilean. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class deasg {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 suidhich_INDEX 16진수. 프로젝트가 직접 정의한 5x7 cruth_clò_VALUE.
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
    static int figear_VALUE(int caractar_VALUE) { return caractar_VALUE <= '9' ? caractar_VALUE - '0' : caractar_VALUE - 'A' + 10; }
    static void SMS(int 가로, int inghearach_suidhich, String susbaint_VALUE, int dath) {
        for (int caractar_VALUE = 0; caractar_VALUE < susbaint_VALUE.length(); caractar_VALUE++) {
            int 찾음 = -1;
            for (int tagraiche = 0; tagraiche < 문자들.length(); tagraiche++) if (문자들.charAt(tagraiche) == susbaint_VALUE.charAt(caractar_VALUE)) 찾음 = tagraiche;
            if (찾음 < 0) continue;
            for (int ROW_VALUE = 0; ROW_VALUE < 7; ROW_VALUE++) {
                int suidhich = 찾음 * 14 + ROW_VALUE * 2;
                int biot_VALUE = figear_VALUE(모양들.charAt(suidhich)) * 16 + figear_VALUE(모양들.charAt(suidhich + 1));
                for (int colbh_VALUE = 0; colbh_VALUE < 5; colbh_VALUE++) if ((biot_VALUE & (16 >> colbh_VALUE)) != 0)
                    eitean.dronn_uileannag(가로 + caractar_VALUE * 12 + colbh_VALUE * 2, inghearach_suidhich + ROW_VALUE * 2, 2, 2, dath);
            }
        }
    }
    static void 그리기(int taghadh_VALUE, String cor_VALUE) {
        eitean.dronn_uileannag(0, 0, bòrd.화면너비(), bòrd.화면높이(), 0x302018);
        eitean.dronn_uileannag(32, 24, 576, 432, 0xefe8e2);
        eitean.dronn_uileannag(32, 24, 576, 48, 0x905020);
        SMS(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            eitean.dronn_uileannag(64, 112 + INDEX * 52, 512, 40, INDEX == taghadh_VALUE ? 0xd0a040 : 0xd8d0c8);
            SMS(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        SMS(68, 384, cor_VALUE, 0x205020);
        SMS(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void gnìomhaich_àithne() {
        if (bòrd.화면준비() == 0) { 단말.sgrìobh("GUI unavailable\n"); return; }
        int taghadh_VALUE = 0;
        String cor_VALUE = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(taghadh_VALUE, cor_VALUE);
        단말.sgrìobh("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Innteart = bòrd.직렬읽기();
            if (Innteart < 0) { bòrd.YIELD_CPU(); continue; }
            if (Innteart == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Innteart == 13;
            if (Innteart >= '1' && Innteart <= '5') { taghadh_VALUE = Innteart - '1'; Innteart = 13; }
            if (Innteart == 't' || Innteart == 'T') { 명령해석기.tèirmineal(false); return; }
            if (Innteart == 'q' || Innteart == 'Q' || Innteart == 27) break;
            if (Innteart == 9 || Innteart == 'j') {
                taghadh_VALUE = (taghadh_VALUE + 1) % 5; 그리기(taghadh_VALUE, cor_VALUE); 단말.sgrìobh("GUI FOCUS "); 단말.수(taghadh_VALUE); 단말.문자(10);
            } else if (Innteart == 13 || Innteart == 10) {
                if (taghadh_VALUE == 4) { 명령해석기.tèirmineal(false); return; }
                int tomhas;
                if (taghadh_VALUE < 2) tomhas = bòrd.ruith_cleachdaiche_ap(taghadh_VALUE == 0 ? 0 : 9);
                else if (taghadh_VALUE == 2) {
                    tomhas = 명령해석기.예제실행(10, "Hello.java");
                    if (tomhas == 0) tomhas = 명령해석기.예제실행(11, "Hello");
                } else tomhas = 명령해석기.예제실행(12, "hello.py");
                cor_VALUE = tomhas != 0 ? "PROGRAM FAILED" : taghadh_VALUE == 0 ? "C++ FILE OK" : taghadh_VALUE == 1 ? "UDP LOOPBACK OK" : taghadh_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(taghadh_VALUE, cor_VALUE);
                단말.sgrìobh("GUI ACTION "); 단말.수(taghadh_VALUE); 단말.sgrìobh(" RESULT "); 단말.수(tomhas); 단말.문자(10);
            }
        }
        eitean.sgàilean();
        단말.sgrìobh("GUI EXIT\n");
    }
}
