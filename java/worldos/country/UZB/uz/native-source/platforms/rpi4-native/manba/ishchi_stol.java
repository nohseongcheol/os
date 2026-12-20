// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 bajarmoq_buyruq 화면. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class ishchi_stol {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 holat_INDEX 16진수. 프로젝트가 직접 정의한 5x7 shrift_VALUE.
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
    static int raqam_VALUE(int belgi_VALUE) { return belgi_VALUE <= '9' ? belgi_VALUE - '0' : belgi_VALUE - 'A' + 10; }
    static void Matn(int 가로, int Vertikal_holat, String tarkib_VALUE, int rang) {
        for (int belgi_VALUE = 0; belgi_VALUE < tarkib_VALUE.length(); belgi_VALUE++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == tarkib_VALUE.charAt(belgi_VALUE)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int ROW_VALUE = 0; ROW_VALUE < 7; ROW_VALUE++) {
                int Holati = 찾음 * 14 + ROW_VALUE * 2;
                int bit_VALUE = raqam_VALUE(모양들.charAt(Holati)) * 16 + raqam_VALUE(모양들.charAt(Holati + 1));
                for (int ustun_VALUE = 0; ustun_VALUE < 5; ustun_VALUE++) if ((bit_VALUE & (16 >> ustun_VALUE)) != 0)
                    o_zak.toʻgʻriburchak(가로 + belgi_VALUE * 12 + ustun_VALUE * 2, Vertikal_holat + ROW_VALUE * 2, 2, 2, rang);
            }
        }
    }
    static void 그리기(int tanlanma_VALUE, String holat_VALUE_e10195a1) {
        o_zak.toʻgʻriburchak(0, 0, yozuv_taxtasi.화면너비(), yozuv_taxtasi.화면높이(), 0x302018);
        o_zak.toʻgʻriburchak(32, 24, 576, 432, 0xefe8e2);
        o_zak.toʻgʻriburchak(32, 24, 576, 48, 0x905020);
        Matn(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            o_zak.toʻgʻriburchak(64, 112 + INDEX * 52, 512, 40, INDEX == tanlanma_VALUE ? 0xd0a040 : 0xd8d0c8);
            Matn(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Matn(68, 384, holat_VALUE_e10195a1, 0x205020);
        Matn(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void bajarmoq_buyruq() {
        if (yozuv_taxtasi.화면준비() == 0) { 단말.Yozish("GUI unavailable\n"); return; }
        int tanlanma_VALUE = 0;
        String holat_VALUE_e10195a1 = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(tanlanma_VALUE, holat_VALUE_e10195a1);
        단말.Yozish("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Kiritish = yozuv_taxtasi.직렬읽기();
            if (Kiritish < 0) { yozuv_taxtasi.YIELD_CPU(); continue; }
            if (Kiritish == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Kiritish == 13;
            if (Kiritish >= '1' && Kiritish <= '5') { tanlanma_VALUE = Kiritish - '1'; Kiritish = 13; }
            if (Kiritish == 't' || Kiritish == 'T') { 명령해석기.Terminal(false); return; }
            if (Kiritish == 'q' || Kiritish == 'Q' || Kiritish == 27) break;
            if (Kiritish == 9 || Kiritish == 'j') {
                tanlanma_VALUE = (tanlanma_VALUE + 1) % 5; 그리기(tanlanma_VALUE, holat_VALUE_e10195a1); 단말.Yozish("GUI FOCUS "); 단말.수(tanlanma_VALUE); 단말.문자(10);
            } else if (Kiritish == 13 || Kiritish == 10) {
                if (tanlanma_VALUE == 4) { 명령해석기.Terminal(false); return; }
                int o_lchov;
                if (tanlanma_VALUE < 2) o_lchov = yozuv_taxtasi.ishlash_foydalanuvchi_ilova(tanlanma_VALUE == 0 ? 0 : 9);
                else if (tanlanma_VALUE == 2) {
                    o_lchov = 명령해석기.예제실행(10, "Hello.java");
                    if (o_lchov == 0) o_lchov = 명령해석기.예제실행(11, "Hello");
                } else o_lchov = 명령해석기.예제실행(12, "hello.py");
                holat_VALUE_e10195a1 = o_lchov != 0 ? "PROGRAM FAILED" : tanlanma_VALUE == 0 ? "C++ FILE OK" : tanlanma_VALUE == 1 ? "UDP LOOPBACK OK" : tanlanma_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(tanlanma_VALUE, holat_VALUE_e10195a1);
                단말.Yozish("GUI ACTION "); 단말.수(tanlanma_VALUE); 단말.Yozish(" RESULT "); 단말.수(o_lchov); 단말.문자(10);
            }
        }
        o_zak.화면();
        단말.Yozish("GUI EXIT\n");
    }
}
