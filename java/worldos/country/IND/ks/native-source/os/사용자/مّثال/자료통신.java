// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int نتیجئ = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int قئمتھ = 글.charAt(번호) - '0';
            if (قئمتھ < 0 || قئمتھ > 9 || نتیجئ > 6553) return -1;
            نتیجئ = نتیجئ * 10 + قئمتھ;
            if (نتیجئ > 65535) return -1;
        }
        return نتیجئ;
    }
    static int ایڈریس(String 글) {
        if (글 == null) return 0;
        int قئمتھ = 0, نتیجئ = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int 문자 = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                نتیجئ = (نتیجئ << 8) | قئمتھ; 부분++; قئمتھ = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                قئمتھ = قئمتھ * 10 + 문자 - '0';
                if (++자릿수 > 3 || قئمتھ > 255) return 0;
            }
        }
        return 부분 == 4 ? نتیجئ : 0;
    }
    public static int 시작() {
        if (사용자.인수개수() != 3) { 사용자.쓰기("Usage: run udp IP PORT TEXT\n"); return 2; }
        int ایڈریس = ایڈریس(사용자.인수(0)), 창구 = 숫자(사용자.인수(1));
        String مشمولہ = 사용자.인수(2);
        if (ایڈریس == 0 || 창구 < 1 || مشمولہ.length() > 1024) { 사용자.쓰기("Bad destination\n"); return 2; }
        int 손잡이 = 사용자.통신열기(0);
        if (손잡이 < 0) { 사용자.쓰기("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < مشمولہ.length(); 번호++) 자료[번호] = مشمولہ.charAt(번호);
        if (사용자.자료보내기(손잡이, ایڈریس, 창구, 자료, مشمولہ.length()) < 0) {
            사용자.쓰기("UDP SEND FAILED\n"); 사용자.통신닫기(손잡이); return 4;
        }
        사용자.쓰기("UDP SENT\n");
        int 받은길이 = 사용자.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == مشمولہ.length() && 사용자.보낸주소(손잡이) == ایڈریس && 사용자.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != مشمولہ.charAt(번호)) 같음 = false;
        사용자.통신닫기(손잡이);
        if (받은길이 < 0) { 사용자.쓰기("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        사용자.쓰기(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
