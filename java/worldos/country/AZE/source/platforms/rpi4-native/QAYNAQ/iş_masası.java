// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 icra_etmək_əmr ekran. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class iş_masası {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 yerinə_qoymaq_INDEX 16진수. 프로젝트가 직접 정의한 5x7 şrift_VALUE.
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
    static int rəqəm_VALUE(int simvol_VALUE_068c2631) { return simvol_VALUE_068c2631 <= '9' ? simvol_VALUE_068c2631 - '0' : simvol_VALUE_068c2631 - 'A' + 10; }
    static void Mətn(int 가로, int Şaquli_yerinə_qoymaq, String Məzmun_VALUE, int rəng) {
        for (int simvol_VALUE_068c2631 = 0; simvol_VALUE_068c2631 < Məzmun_VALUE.length(); simvol_VALUE_068c2631++) {
            int 찾음 = -1;
            for (int namizəd = 0; namizəd < 문자들.length(); namizəd++) if (문자들.charAt(namizəd) == Məzmun_VALUE.charAt(simvol_VALUE_068c2631)) 찾음 = namizəd;
            if (찾음 < 0) continue;
            for (int ROW_VALUE = 0; ROW_VALUE < 7; ROW_VALUE++) {
                int yerinə_qoymaq = 찾음 * 14 + ROW_VALUE * 2;
                int bit_VALUE = rəqəm_VALUE(모양들.charAt(yerinə_qoymaq)) * 16 + rəqəm_VALUE(모양들.charAt(yerinə_qoymaq + 1));
                for (int sütun_VALUE = 0; sütun_VALUE < 5; sütun_VALUE++) if ((bit_VALUE & (16 >> sütun_VALUE)) != 0)
                    nüvə.düzbucaq(가로 + simvol_VALUE_068c2631 * 12 + sütun_VALUE * 2, Şaquli_yerinə_qoymaq + ROW_VALUE * 2, 2, 2, rəng);
            }
        }
    }
    static void 그리기(int seçilmiş_sahə_VALUE, String vəziyyət_VALUE) {
        nüvə.düzbucaq(0, 0, lövhə.화면너비(), lövhə.화면높이(), 0x302018);
        nüvə.düzbucaq(32, 24, 576, 432, 0xefe8e2);
        nüvə.düzbucaq(32, 24, 576, 48, 0x905020);
        Mətn(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            nüvə.düzbucaq(64, 112 + INDEX * 52, 512, 40, INDEX == seçilmiş_sahə_VALUE ? 0xd0a040 : 0xd8d0c8);
            Mətn(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Mətn(68, 384, vəziyyət_VALUE, 0x205020);
        Mətn(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void icra_etmək_əmr() {
        if (lövhə.화면준비() == 0) { 단말.Yazma("GUI unavailable\n"); return; }
        int seçilmiş_sahə_VALUE = 0;
        String vəziyyət_VALUE = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(seçilmiş_sahə_VALUE, vəziyyət_VALUE);
        단말.Yazma("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int giriş = lövhə.직렬읽기();
            if (giriş < 0) { lövhə.YIELD_CPU(); continue; }
            if (giriş == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = giriş == 13;
            if (giriş >= '1' && giriş <= '5') { seçilmiş_sahə_VALUE = giriş - '1'; giriş = 13; }
            if (giriş == 't' || giriş == 'T') { 명령해석기.Terminal(false); return; }
            if (giriş == 'q' || giriş == 'Q' || giriş == 27) break;
            if (giriş == 9 || giriş == 'j') {
                seçilmiş_sahə_VALUE = (seçilmiş_sahə_VALUE + 1) % 5; 그리기(seçilmiş_sahə_VALUE, vəziyyət_VALUE); 단말.Yazma("GUI FOCUS "); 단말.수(seçilmiş_sahə_VALUE); 단말.문자(10);
            } else if (giriş == 13 || giriş == 10) {
                if (seçilmiş_sahə_VALUE == 4) { 명령해석기.Terminal(false); return; }
                int ölçü;
                if (seçilmiş_sahə_VALUE < 2) ölçü = lövhə.icra_istifadəçi_proqram(seçilmiş_sahə_VALUE == 0 ? 0 : 9);
                else if (seçilmiş_sahə_VALUE == 2) {
                    ölçü = 명령해석기.예제실행(10, "Hello.java");
                    if (ölçü == 0) ölçü = 명령해석기.예제실행(11, "Hello");
                } else ölçü = 명령해석기.예제실행(12, "hello.py");
                vəziyyət_VALUE = ölçü != 0 ? "PROGRAM FAILED" : seçilmiş_sahə_VALUE == 0 ? "C++ FILE OK" : seçilmiş_sahə_VALUE == 1 ? "UDP LOOPBACK OK" : seçilmiş_sahə_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(seçilmiş_sahə_VALUE, vəziyyət_VALUE);
                단말.Yazma("GUI ACTION "); 단말.수(seçilmiş_sahə_VALUE); 단말.Yazma(" RESULT "); 단말.수(ölçü); 단말.문자(10);
            }
        }
        nüvə.ekran();
        단말.Yazma("GUI EXIT\n");
    }
}
