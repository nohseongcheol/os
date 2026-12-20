// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String teaksta) {
        if (teaksta == null || teaksta.length() == 0) return -1;
        int boađus = 0;
        for (int 번호 = 0; 번호 < teaksta.length(); 번호++) {
            int Árvu = teaksta.charAt(번호) - '0';
            if (Árvu < 0 || Árvu > 9 || boađus > 6553) return -1;
            boađus = boađus * 10 + Árvu;
            if (boađus > 65535) return -1;
        }
        return boađus;
    }
    static int 주소(String teaksta) {
        if (teaksta == null) return 0;
        int Árvu = 0, boađus = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= teaksta.length(); 번호++) {
            int čálamearka = 번호 == teaksta.length() ? '.' : teaksta.charAt(번호);
            if (čálamearka == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                boađus = (boađus << 8) | Árvu; 부분++; Árvu = 0; 자릿수 = 0;
            } else {
                if (čálamearka < '0' || čálamearka > '9') return 0;
                Árvu = Árvu * 10 + čálamearka - '0';
                if (++자릿수 > 3 || Árvu > 255) return 0;
            }
        }
        return 부분 == 4 ? boađus : 0;
    }
    public static int 시작() {
        if (사용자.인수개수() != 3) { 사용자.Čále("Usage: run udp IP PORT TEXT\n"); return 2; }
        int 주소 = 주소(사용자.Argumeanttat(0)), 창구 = 숫자(사용자.Argumeanttat(1));
        String sisdoallu = 사용자.Argumeanttat(2);
        if (주소 == 0 || 창구 < 1 || sisdoallu.length() > 1024) { 사용자.Čále("Bad destination\n"); return 2; }
        int 손잡이 = 사용자.통신열기(0);
        if (손잡이 < 0) { 사용자.Čále("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < sisdoallu.length(); 번호++) 자료[번호] = sisdoallu.charAt(번호);
        if (사용자.자료보내기(손잡이, 주소, 창구, 자료, sisdoallu.length()) < 0) {
            사용자.Čále("UDP SEND FAILED\n"); 사용자.통신닫기(손잡이); return 4;
        }
        사용자.Čále("UDP SENT\n");
        int 받은길이 = 사용자.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == sisdoallu.length() && 사용자.보낸주소(손잡이) == 주소 && 사용자.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != sisdoallu.charAt(번호)) 같음 = false;
        사용자.통신닫기(손잡이);
        if (받은길이 < 0) { 사용자.Čále("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        사용자.Čále(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
