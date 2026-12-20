// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 gukora_ibwiriza Ikirahuri. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class biro {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 자리 16진수. 프로젝트가 직접 정의한 5x7 imyandikire_agaciro.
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
    static int umubare_agaciro(int inyuguti_agaciro) { return inyuguti_agaciro <= '9' ? inyuguti_agaciro - '0' : inyuguti_agaciro - 'A' + 10; }
    static void Umwandiko(int 가로, int 세로, String Ibirimo_agaciro, int ibara) {
        for (int inyuguti_agaciro = 0; inyuguti_agaciro < Ibirimo_agaciro.length(); inyuguti_agaciro++) {
            int 찾음 = -1;
            for (int 후보 = 0; 후보 < 문자들.length(); 후보++) if (문자들.charAt(후보) == Ibirimo_agaciro.charAt(inyuguti_agaciro)) 찾음 = 후보;
            if (찾음 < 0) continue;
            for (int umurongo_agaciro_fc48bc81 = 0; umurongo_agaciro_fc48bc81 < 7; umurongo_agaciro_fc48bc81++) {
                int umwanya = 찾음 * 14 + umurongo_agaciro_fc48bc81 * 2;
                int bit_agaciro = umubare_agaciro(모양들.charAt(umwanya)) * 16 + umubare_agaciro(모양들.charAt(umwanya + 1));
                for (int inkingi_agaciro = 0; inkingi_agaciro < 5; inkingi_agaciro++) if ((bit_agaciro & (16 >> inkingi_agaciro)) != 0)
                    intima.사각형(가로 + inyuguti_agaciro * 12 + inkingi_agaciro * 2, 세로 + umurongo_agaciro_fc48bc81 * 2, 2, 2, ibara);
            }
        }
    }
    static void 그리기(int ihitamo_agaciro, String imimerere_agaciro) {
        intima.사각형(0, 0, 보드.화면너비(), 보드.화면높이(), 0x302018);
        intima.사각형(32, 24, 576, 432, 0xefe8e2);
        intima.사각형(32, 24, 576, 48, 0x905020);
        Umwandiko(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int umugerekashakiro = 0; umugerekashakiro < 5; umugerekashakiro++) {
            intima.사각형(64, 112 + umugerekashakiro * 52, 512, 40, umugerekashakiro == ihitamo_agaciro ? 0xd0a040 : 0xd8d0c8);
            Umwandiko(84, 128 + umugerekashakiro * 52, umugerekashakiro == 0 ? "RUN C++ FILE PROGRAM" : umugerekashakiro == 1 ? "RUN UDP LOOPBACK" : umugerekashakiro == 2 ? "COMPILE AND RUN JAVA" : umugerekashakiro == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Umwandiko(68, 384, imimerere_agaciro, 0x205020);
        Umwandiko(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void gukora_ibwiriza() {
        if (보드.화면준비() == 0) { 단말.kwandika("GUI unavailable\n"); return; }
        int ihitamo_agaciro = 0;
        String imimerere_agaciro = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(ihitamo_agaciro, imimerere_agaciro);
        단말.kwandika("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int Iyinjiza = 보드.직렬읽기();
            if (Iyinjiza < 0) { 보드.gusubika_CPU(); continue; }
            if (Iyinjiza == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = Iyinjiza == 13;
            if (Iyinjiza >= '1' && Iyinjiza <= '5') { ihitamo_agaciro = Iyinjiza - '1'; Iyinjiza = 13; }
            if (Iyinjiza == 't' || Iyinjiza == 'T') { 명령해석기.터미널(false); return; }
            if (Iyinjiza == 'q' || Iyinjiza == 'Q' || Iyinjiza == 27) break;
            if (Iyinjiza == 9 || Iyinjiza == 'j') {
                ihitamo_agaciro = (ihitamo_agaciro + 1) % 5; 그리기(ihitamo_agaciro, imimerere_agaciro); 단말.kwandika("GUI FOCUS "); 단말.수(ihitamo_agaciro); 단말.문자(10);
            } else if (Iyinjiza == 13 || Iyinjiza == 10) {
                if (ihitamo_agaciro == 4) { 명령해석기.터미널(false); return; }
                int Igisubizo;
                if (ihitamo_agaciro < 2) Igisubizo = 보드.ihuriro_ukoresha_porogaramu(ihitamo_agaciro == 0 ? 0 : 9);
                else if (ihitamo_agaciro == 2) {
                    Igisubizo = 명령해석기.예제실행(10, "Hello.java");
                    if (Igisubizo == 0) Igisubizo = 명령해석기.예제실행(11, "Hello");
                } else Igisubizo = 명령해석기.예제실행(12, "hello.py");
                imimerere_agaciro = Igisubizo != 0 ? "PROGRAM FAILED" : ihitamo_agaciro == 0 ? "C++ FILE OK" : ihitamo_agaciro == 1 ? "UDP LOOPBACK OK" : ihitamo_agaciro == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(ihitamo_agaciro, imimerere_agaciro);
                단말.kwandika("GUI ACTION "); 단말.수(ihitamo_agaciro); 단말.kwandika(" RESULT "); 단말.수(Igisubizo); 단말.문자(10);
            }
        }
        intima.Ikirahuri();
        단말.kwandika("GUI EXIT\n");
    }
}
