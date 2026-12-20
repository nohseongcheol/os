// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int 결과 = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int ভেল্যু = 글.charAt(번호) - '0';
            if (ভেল্যু < 0 || ভেল্যু > 9 || 결과 > 6553) return -1;
            결과 = 결과 * 10 + ভেল্যু;
            if (결과 > 65535) return -1;
        }
        return 결과;
    }
    static int এদ্রেস(String 글) {
        if (글 == null) return 0;
        int ভেল্যু = 0, 결과 = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int 문자 = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                결과 = (결과 << 8) | ভেল্যু; 부분++; ভেল্যু = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                ভেল্যু = ভেল্যু * 10 + 문자 - '0';
                if (++자릿수 > 3 || ভেল্যু > 255) return 0;
            }
        }
        return 부분 == 4 ? 결과 : 0;
    }
    public static int 시작() {
        if (사용자.인수개수() != 3) { 사용자.쓰기("Usage: run udp IP PORT TEXT\n"); return 2; }
        int এদ্রেস = এদ্রেস(사용자.인수(0)), 창구 = 숫자(사용자.인수(1));
        String হীরম = 사용자.인수(2);
        if (এদ্রেস == 0 || 창구 < 1 || হীরম.length() > 1024) { 사용자.쓰기("Bad destination\n"); return 2; }
        int 손잡이 = 사용자.통신열기(0);
        if (손잡이 < 0) { 사용자.쓰기("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < হীরম.length(); 번호++) 자료[번호] = হীরম.charAt(번호);
        if (사용자.자료보내기(손잡이, এদ্রেস, 창구, 자료, হীরম.length()) < 0) {
            사용자.쓰기("UDP SEND FAILED\n"); 사용자.통신닫기(손잡이); return 4;
        }
        사용자.쓰기("UDP SENT\n");
        int 받은길이 = 사용자.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == হীরম.length() && 사용자.보낸주소(손잡이) == এদ্রেস && 사용자.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != হীরম.charAt(번호)) 같음 = false;
        사용자.통신닫기(손잡이);
        if (받은길이 < 0) { 사용자.쓰기("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        사용자.쓰기(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
