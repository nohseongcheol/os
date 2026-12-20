// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String Tekst) {
        if (Tekst == null || Tekst.length() == 0) return -1;
        int ôfrin = 0;
        for (int 번호 = 0; 번호 < Tekst.length(); 번호++) {
            int Wearde = Tekst.charAt(번호) - '0';
            if (Wearde < 0 || Wearde > 9 || ôfrin > 6553) return -1;
            ôfrin = ôfrin * 10 + Wearde;
            if (ôfrin > 65535) return -1;
        }
        return ôfrin;
    }
    static int Adres(String Tekst) {
        if (Tekst == null) return 0;
        int Wearde = 0, ôfrin = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= Tekst.length(); 번호++) {
            int 문자 = 번호 == Tekst.length() ? '.' : Tekst.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                ôfrin = (ôfrin << 8) | Wearde; 부분++; Wearde = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Wearde = Wearde * 10 + 문자 - '0';
                if (++자릿수 > 3 || Wearde > 255) return 0;
            }
        }
        return 부분 == 4 ? ôfrin : 0;
    }
    public static int Start() {
        if (Brûker.인수개수() != 3) { Brûker.Skriuwe("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Adres = Adres(Brûker.Arguminten(0)), 창구 = 숫자(Brûker.Arguminten(1));
        String Ynhâld = Brûker.Arguminten(2);
        if (Adres == 0 || 창구 < 1 || Ynhâld.length() > 1024) { Brûker.Skriuwe("Bad destination\n"); return 2; }
        int 손잡이 = Brûker.통신열기(0);
        if (손잡이 < 0) { Brûker.Skriuwe("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Ynhâld.length(); 번호++) 자료[번호] = Ynhâld.charAt(번호);
        if (Brûker.자료보내기(손잡이, Adres, 창구, 자료, Ynhâld.length()) < 0) {
            Brûker.Skriuwe("UDP SEND FAILED\n"); Brûker.통신닫기(손잡이); return 4;
        }
        Brûker.Skriuwe("UDP SENT\n");
        int 받은길이 = Brûker.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Ynhâld.length() && Brûker.보낸주소(손잡이) == Adres && Brûker.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Ynhâld.charAt(번호)) 같음 = false;
        Brûker.통신닫기(손잡이);
        if (받은길이 < 0) { Brûker.Skriuwe("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Brûker.Skriuwe(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
