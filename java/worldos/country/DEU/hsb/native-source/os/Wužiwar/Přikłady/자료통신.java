// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int Wuslědk = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Hódnota = 글.charAt(번호) - '0';
            if (Hódnota < 0 || Hódnota > 9 || Wuslědk > 6553) return -1;
            Wuslědk = Wuslědk * 10 + Hódnota;
            if (Wuslědk > 65535) return -1;
        }
        return Wuslědk;
    }
    static int Adresa(String 글) {
        if (글 == null) return 0;
        int Hódnota = 0, Wuslědk = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int 문자 = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                Wuslědk = (Wuslědk << 8) | Hódnota; 부분++; Hódnota = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Hódnota = Hódnota * 10 + 문자 - '0';
                if (++자릿수 > 3 || Hódnota > 255) return 0;
            }
        }
        return 부분 == 4 ? Wuslědk : 0;
    }
    public static int 시작() {
        if (Wužiwar.인수개수() != 3) { Wužiwar.Pisać("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Adresa = Adresa(Wužiwar.인수(0)), 창구 = 숫자(Wužiwar.인수(1));
        String Wobsah = Wužiwar.인수(2);
        if (Adresa == 0 || 창구 < 1 || Wobsah.length() > 1024) { Wužiwar.Pisać("Bad destination\n"); return 2; }
        int 손잡이 = Wužiwar.통신열기(0);
        if (손잡이 < 0) { Wužiwar.Pisać("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Wobsah.length(); 번호++) 자료[번호] = Wobsah.charAt(번호);
        if (Wužiwar.자료보내기(손잡이, Adresa, 창구, 자료, Wobsah.length()) < 0) {
            Wužiwar.Pisać("UDP SEND FAILED\n"); Wužiwar.통신닫기(손잡이); return 4;
        }
        Wužiwar.Pisać("UDP SENT\n");
        int 받은길이 = Wužiwar.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Wobsah.length() && Wužiwar.보낸주소(손잡이) == Adresa && Wužiwar.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Wobsah.charAt(번호)) 같음 = false;
        Wužiwar.통신닫기(손잡이);
        if (받은길이 < 0) { Wužiwar.Pisać("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Wužiwar.Pisać(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
