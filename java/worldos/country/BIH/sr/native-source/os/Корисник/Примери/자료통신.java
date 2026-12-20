// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String Текст) {
        if (Текст == null || Текст.length() == 0) return -1;
        int ИСХОД = 0;
        for (int 번호 = 0; 번호 < Текст.length(); 번호++) {
            int Вредност = Текст.charAt(번호) - '0';
            if (Вредност < 0 || Вредност > 9 || ИСХОД > 6553) return -1;
            ИСХОД = ИСХОД * 10 + Вредност;
            if (ИСХОД > 65535) return -1;
        }
        return ИСХОД;
    }
    static int Адреса(String Текст) {
        if (Текст == null) return 0;
        int Вредност = 0, ИСХОД = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= Текст.length(); 번호++) {
            int 문자 = 번호 == Текст.length() ? '.' : Текст.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                ИСХОД = (ИСХОД << 8) | Вредност; 부분++; Вредност = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Вредност = Вредност * 10 + 문자 - '0';
                if (++자릿수 > 3 || Вредност > 255) return 0;
            }
        }
        return 부분 == 4 ? ИСХОД : 0;
    }
    public static int Покрени() {
        if (Корисник.인수개수() != 3) { Корисник.Пише("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Адреса = Адреса(Корисник.Аргументи(0)), 창구 = 숫자(Корисник.Аргументи(1));
        String Садржај = Корисник.Аргументи(2);
        if (Адреса == 0 || 창구 < 1 || Садржај.length() > 1024) { Корисник.Пише("Bad destination\n"); return 2; }
        int 손잡이 = Корисник.통신열기(0);
        if (손잡이 < 0) { Корисник.Пише("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] податак = new int[1024];
        for (int 번호 = 0; 번호 < Садржај.length(); 번호++) податак[번호] = Садржај.charAt(번호);
        if (Корисник.자료보내기(손잡이, Адреса, 창구, податак, Садржај.length()) < 0) {
            Корисник.Пише("UDP SEND FAILED\n"); Корисник.통신닫기(손잡이); return 4;
        }
        Корисник.Пише("UDP SENT\n");
        int 받은길이 = Корисник.자료받기(손잡이, податак, 1500);
        boolean 같음 = 받은길이 == Садржај.length() && Корисник.보낸주소(손잡이) == Адреса && Корисник.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (податак[번호] != Садржај.charAt(번호)) 같음 = false;
        Корисник.통신닫기(손잡이);
        if (받은길이 < 0) { Корисник.Пише("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Корисник.Пише(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
