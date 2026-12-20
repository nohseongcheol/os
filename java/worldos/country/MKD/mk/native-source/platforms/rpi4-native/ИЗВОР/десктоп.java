// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 프레임버퍼 위의 작은 Изврши_наредба екра́н. 입력은 UART의 TAB/ENTER/Q를 사용한다.
 * 자체 5x7 영문 글꼴의 제한된 UI이며 Swing, USB HID, 한글 입력기는 아니다.
 */
public final class десктоп {
    static String 문자들 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789+-.:";
    // 문자마다 7행 × 두 позиционирање_INDEX 16진수. 프로젝트가 직접 정의한 5x7 фонт_VALUE.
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
    static int цифра_VALUE(int знак_VALUE) { return знак_VALUE <= '9' ? знак_VALUE - '0' : знак_VALUE - 'A' + 10; }
    static void Текст(int 가로, int вертикала_позиционирање, String Содржина_VALUE, int боја) {
        for (int знак_VALUE = 0; знак_VALUE < Содржина_VALUE.length(); знак_VALUE++) {
            int 찾음 = -1;
            for (int кандидат = 0; кандидат < 문자들.length(); кандидат++) if (문자들.charAt(кандидат) == Содржина_VALUE.charAt(знак_VALUE)) 찾음 = кандидат;
            if (찾음 < 0) continue;
            for (int ROW_VALUE = 0; ROW_VALUE < 7; ROW_VALUE++) {
                int Позиција = 찾음 * 14 + ROW_VALUE * 2;
                int бит_VALUE = цифра_VALUE(모양들.charAt(Позиција)) * 16 + цифра_VALUE(모양들.charAt(Позиција + 1));
                for (int COLUMN_VALUE = 0; COLUMN_VALUE < 5; COLUMN_VALUE++) if ((бит_VALUE & (16 >> COLUMN_VALUE)) != 0)
                    јадро.правоа́голник(가로 + знак_VALUE * 12 + COLUMN_VALUE * 2, вертикала_позиционирање + ROW_VALUE * 2, 2, 2, боја);
            }
        }
    }
    static void 그리기(int селекција_VALUE, String статус_VALUE) {
        јадро.правоа́голник(0, 0, табла.화면너비(), табла.화면높이(), 0x302018);
        јадро.правоа́голник(32, 24, 576, 432, 0xefe8e2);
        јадро.правоа́голник(32, 24, 576, 48, 0x905020);
        Текст(52, 40, "JKOROS PROGRAMS", 0xffffff);
        for (int INDEX = 0; INDEX < 5; INDEX++) {
            јадро.правоа́голник(64, 112 + INDEX * 52, 512, 40, INDEX == селекција_VALUE ? 0xd0a040 : 0xd8d0c8);
            Текст(84, 128 + INDEX * 52, INDEX == 0 ? "RUN C++ FILE PROGRAM" : INDEX == 1 ? "RUN UDP LOOPBACK" : INDEX == 2 ? "COMPILE AND RUN JAVA" : INDEX == 3 ? "RUN MICROPYTHON" : "OPEN TERMINAL", 0x201810);
        }
        Текст(68, 384, статус_VALUE, 0x205020);
        Текст(52, 420, "TAB SELECT  ENTER RUN  Q EXIT", 0x302018);
    }
    public static void Изврши_наредба() {
        if (табла.화면준비() == 0) { термина́л.Запиши("GUI unavailable\n"); return; }
        int селекција_VALUE = 0;
        String статус_VALUE = "READY";
        boolean 앞줄 = 명령해석기.앞줄;
        그리기(селекција_VALUE, статус_VALUE);
        термина́л.Запиши("GUI READY: UART TAB selects, ENTER runs, Q exits\n");
        while (true) {
            int внос = табла.직렬읽기();
            if (внос < 0) { табла.YIELD_ЦПУ(); continue; }
            if (внос == 10 && 앞줄) { 앞줄 = false; continue; }
            앞줄 = внос == 13;
            if (внос >= '1' && внос <= '5') { селекција_VALUE = внос - '1'; внос = 13; }
            if (внос == 't' || внос == 'T') { 명령해석기.Терминал(false); return; }
            if (внос == 'q' || внос == 'Q' || внос == 27) break;
            if (внос == 9 || внос == 'j') {
                селекција_VALUE = (селекција_VALUE + 1) % 5; 그리기(селекција_VALUE, статус_VALUE); термина́л.Запиши("GUI FOCUS "); термина́л.수(селекција_VALUE); термина́л.문자(10);
            } else if (внос == 13 || внос == 10) {
                if (селекција_VALUE == 4) { 명령해석기.Терминал(false); return; }
                int мерка;
                if (селекција_VALUE < 2) мерка = табла.изврши_корисник_програма(селекција_VALUE == 0 ? 0 : 9);
                else if (селекција_VALUE == 2) {
                    мерка = 명령해석기.예제실행(10, "Hello.java");
                    if (мерка == 0) мерка = 명령해석기.예제실행(11, "Hello");
                } else мерка = 명령해석기.예제실행(12, "hello.py");
                статус_VALUE = мерка != 0 ? "PROGRAM FAILED" : селекција_VALUE == 0 ? "C++ FILE OK" : селекција_VALUE == 1 ? "UDP LOOPBACK OK" : селекција_VALUE == 2 ? "JAVA OK" : "MICROPYTHON OK";
                그리기(селекција_VALUE, статус_VALUE);
                термина́л.Запиши("GUI ACTION "); термина́л.수(селекција_VALUE); термина́л.Запиши(" RESULT "); термина́л.수(мерка); термина́л.문자(10);
            }
        }
        јадро.екра́н();
        термина́л.Запиши("GUI EXIT\n");
    }
}
