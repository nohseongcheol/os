// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String Soratra) {
        if (Soratra == null || Soratra.length() == 0) return -1;
        int vokatra = 0;
        for (int 번호 = 0; 번호 < Soratra.length(); 번호++) {
            int Sanda = Soratra.charAt(번호) - '0';
            if (Sanda < 0 || Sanda > 9 || vokatra > 6553) return -1;
            vokatra = vokatra * 10 + Sanda;
            if (vokatra > 65535) return -1;
        }
        return vokatra;
    }
    static int 주소(String Soratra) {
        if (Soratra == null) return 0;
        int Sanda = 0, vokatra = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= Soratra.length(); 번호++) {
            int 문자 = 번호 == Soratra.length() ? '.' : Soratra.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                vokatra = (vokatra << 8) | Sanda; 부분++; Sanda = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Sanda = Sanda * 10 + 문자 - '0';
                if (++자릿수 > 3 || Sanda > 255) return 0;
            }
        }
        return 부분 == 4 ? vokatra : 0;
    }
    public static int Alefaso() {
        if (사용자.인수개수() != 3) { 사용자.Manoratra("Usage: run udp IP PORT TEXT\n"); return 2; }
        int 주소 = 주소(사용자.인수(0)), 창구 = 숫자(사용자.인수(1));
        String finaritra = 사용자.인수(2);
        if (주소 == 0 || 창구 < 1 || finaritra.length() > 1024) { 사용자.Manoratra("Bad destination\n"); return 2; }
        int 손잡이 = 사용자.통신열기(0);
        if (손잡이 < 0) { 사용자.Manoratra("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < finaritra.length(); 번호++) 자료[번호] = finaritra.charAt(번호);
        if (사용자.자료보내기(손잡이, 주소, 창구, 자료, finaritra.length()) < 0) {
            사용자.Manoratra("UDP SEND FAILED\n"); 사용자.통신닫기(손잡이); return 4;
        }
        사용자.Manoratra("UDP SENT\n");
        int 받은길이 = 사용자.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == finaritra.length() && 사용자.보낸주소(손잡이) == 주소 && 사용자.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != finaritra.charAt(번호)) 같음 = false;
        사용자.통신닫기(손잡이);
        if (받은길이 < 0) { 사용자.Manoratra("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        사용자.Manoratra(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
