// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String Testenn) {
        if (Testenn == null || Testenn.length() == 0) return -1;
        int disoc_h = 0;
        for (int 번호 = 0; 번호 < Testenn.length(); 번호++) {
            int Talvoud = Testenn.charAt(번호) - '0';
            if (Talvoud < 0 || Talvoud > 9 || disoc_h > 6553) return -1;
            disoc_h = disoc_h * 10 + Talvoud;
            if (disoc_h > 65535) return -1;
        }
        return disoc_h;
    }
    static int Chomlec_h(String Testenn) {
        if (Testenn == null) return 0;
        int Talvoud = 0, disoc_h = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= Testenn.length(); 번호++) {
            int 문자 = 번호 == Testenn.length() ? '.' : Testenn.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                disoc_h = (disoc_h << 8) | Talvoud; 부분++; Talvoud = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Talvoud = Talvoud * 10 + 문자 - '0';
                if (++자릿수 > 3 || Talvoud > 255) return 0;
            }
        }
        return 부분 == 4 ? disoc_h : 0;
    }
    public static int Seveniñ_2() {
        if (Arveriad.인수개수() != 3) { Arveriad.Skrivañ("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Chomlec_h = Chomlec_h(Arveriad.Arventennoù(0)), 창구 = 숫자(Arveriad.Arventennoù(1));
        String Endalc_had = Arveriad.Arventennoù(2);
        if (Chomlec_h == 0 || 창구 < 1 || Endalc_had.length() > 1024) { Arveriad.Skrivañ("Bad destination\n"); return 2; }
        int 손잡이 = Arveriad.통신열기(0);
        if (손잡이 < 0) { Arveriad.Skrivañ("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Endalc_had.length(); 번호++) 자료[번호] = Endalc_had.charAt(번호);
        if (Arveriad.자료보내기(손잡이, Chomlec_h, 창구, 자료, Endalc_had.length()) < 0) {
            Arveriad.Skrivañ("UDP SEND FAILED\n"); Arveriad.통신닫기(손잡이); return 4;
        }
        Arveriad.Skrivañ("UDP SENT\n");
        int 받은길이 = Arveriad.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Endalc_had.length() && Arveriad.보낸주소(손잡이) == Chomlec_h && Arveriad.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Endalc_had.charAt(번호)) 같음 = false;
        Arveriad.통신닫기(손잡이);
        if (받은길이 < 0) { Arveriad.Skrivañ("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Arveriad.Skrivañ(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
