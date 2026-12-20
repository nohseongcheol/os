// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int rexultà = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Vałore = 글.charAt(번호) - '0';
            if (Vałore < 0 || Vałore > 9 || rexultà > 6553) return -1;
            rexultà = rexultà * 10 + Vałore;
            if (rexultà > 65535) return -1;
        }
        return rexultà;
    }
    static int Indariso(String 글) {
        if (글 == null) return 0;
        int Vałore = 0, rexultà = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int 문자 = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                rexultà = (rexultà << 8) | Vałore; 부분++; Vałore = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Vałore = Vałore * 10 + 문자 - '0';
                if (++자릿수 > 3 || Vałore > 255) return 0;
            }
        }
        return 부분 == 4 ? rexultà : 0;
    }
    public static int 시작() {
        if (Utente.인수개수() != 3) { Utente.쓰기("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Indariso = Indariso(Utente.인수(0)), 창구 = 숫자(Utente.인수(1));
        String Contenjùo = Utente.인수(2);
        if (Indariso == 0 || 창구 < 1 || Contenjùo.length() > 1024) { Utente.쓰기("Bad destination\n"); return 2; }
        int 손잡이 = Utente.통신열기(0);
        if (손잡이 < 0) { Utente.쓰기("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Contenjùo.length(); 번호++) 자료[번호] = Contenjùo.charAt(번호);
        if (Utente.자료보내기(손잡이, Indariso, 창구, 자료, Contenjùo.length()) < 0) {
            Utente.쓰기("UDP SEND FAILED\n"); Utente.통신닫기(손잡이); return 4;
        }
        Utente.쓰기("UDP SENT\n");
        int 받은길이 = Utente.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Contenjùo.length() && Utente.보낸주소(손잡이) == Indariso && Utente.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Contenjùo.charAt(번호)) 같음 = false;
        Utente.통신닫기(손잡이);
        if (받은길이 < 0) { Utente.쓰기("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Utente.쓰기(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
