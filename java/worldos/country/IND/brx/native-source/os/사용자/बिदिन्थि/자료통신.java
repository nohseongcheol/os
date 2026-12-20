// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int फिथाय = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int बेसेन = 글.charAt(번호) - '0';
            if (बेसेन < 0 || बेसेन > 9 || फिथाय > 6553) return -1;
            फिथाय = फिथाय * 10 + बेसेन;
            if (फिथाय > 65535) return -1;
        }
        return फिथाय;
    }
    static int थं(String 글) {
        if (글 == null) return 0;
        int बेसेन = 0, फिथाय = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int 문자 = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                फिथाय = (फिथाय << 8) | बेसेन; 부분++; बेसेन = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                बेसेन = बेसेन * 10 + 문자 - '0';
                if (++자릿수 > 3 || बेसेन > 255) return 0;
            }
        }
        return 부분 == 4 ? फिथाय : 0;
    }
    public static int 시작() {
        if (사용자.인수개수() != 3) { 사용자.쓰기("Usage: run udp IP PORT TEXT\n"); return 2; }
        int थं = थं(사용자.인수(0)), 창구 = 숫자(사용자.인수(1));
        String थानाय_आयदा = 사용자.인수(2);
        if (थं == 0 || 창구 < 1 || थानाय_आयदा.length() > 1024) { 사용자.쓰기("Bad destination\n"); return 2; }
        int 손잡이 = 사용자.통신열기(0);
        if (손잡이 < 0) { 사용자.쓰기("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < थानाय_आयदा.length(); 번호++) 자료[번호] = थानाय_आयदा.charAt(번호);
        if (사용자.자료보내기(손잡이, थं, 창구, 자료, थानाय_आयदा.length()) < 0) {
            사용자.쓰기("UDP SEND FAILED\n"); 사용자.통신닫기(손잡이); return 4;
        }
        사용자.쓰기("UDP SENT\n");
        int 받은길이 = 사용자.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == थानाय_आयदा.length() && 사용자.보낸주소(손잡이) == थं && 사용자.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != थानाय_आयदा.charAt(번호)) 같음 = false;
        사용자.통신닫기(손잡이);
        if (받은길이 < 0) { 사용자.쓰기("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        사용자.쓰기(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
