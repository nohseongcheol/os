// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int Guma = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Hornyo = 글.charAt(번호) - '0';
            if (Hornyo < 0 || Hornyo > 9 || Guma > 6553) return -1;
            Guma = Guma * 10 + Hornyo;
            if (Guma > 65535) return -1;
        }
        return Guma;
    }
    static int Teesso(String 글) {
        if (글 == null) return 0;
        int Hornyo = 0, Guma = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int 문자 = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                Guma = (Guma << 8) | Hornyo; 부분++; Hornyo = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Hornyo = Hornyo * 10 + 문자 - '0';
                if (++자릿수 > 3 || Hornyo > 255) return 0;
            }
        }
        return 부분 == 4 ? Guma : 0;
    }
    public static int 시작() {
        if (Horonsiraancho.인수개수() != 3) { Horonsiraancho.쓰기("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Teesso = Teesso(Horonsiraancho.인수(0)), 창구 = 숫자(Horonsiraancho.인수(1));
        String Amado = Horonsiraancho.인수(2);
        if (Teesso == 0 || 창구 < 1 || Amado.length() > 1024) { Horonsiraancho.쓰기("Bad destination\n"); return 2; }
        int 손잡이 = Horonsiraancho.통신열기(0);
        if (손잡이 < 0) { Horonsiraancho.쓰기("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Amado.length(); 번호++) 자료[번호] = Amado.charAt(번호);
        if (Horonsiraancho.자료보내기(손잡이, Teesso, 창구, 자료, Amado.length()) < 0) {
            Horonsiraancho.쓰기("UDP SEND FAILED\n"); Horonsiraancho.통신닫기(손잡이); return 4;
        }
        Horonsiraancho.쓰기("UDP SENT\n");
        int 받은길이 = Horonsiraancho.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Amado.length() && Horonsiraancho.보낸주소(손잡이) == Teesso && Horonsiraancho.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Amado.charAt(번호)) 같음 = false;
        Horonsiraancho.통신닫기(손잡이);
        if (받은길이 < 0) { Horonsiraancho.쓰기("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Horonsiraancho.쓰기(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
