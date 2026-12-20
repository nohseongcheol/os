// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String पाठ) {
        if (पाठ == null || पाठ.length() == 0) return -1;
        int नतीजा = 0;
        for (int 번호 = 0; 번호 < पाठ.length(); 번호++) {
            int मूल्य = पाठ.charAt(번호) - '0';
            if (मूल्य < 0 || मूल्य > 9 || नतीजा > 6553) return -1;
            नतीजा = नतीजा * 10 + मूल्य;
            if (नतीजा > 65535) return -1;
        }
        return नतीजा;
    }
    static int पता(String पाठ) {
        if (पाठ == null) return 0;
        int मूल्य = 0, नतीजा = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= पाठ.length(); 번호++) {
            int 문자 = 번호 == पाठ.length() ? '.' : पाठ.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                नतीजा = (नतीजा << 8) | मूल्य; 부분++; मूल्य = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                मूल्य = मूल्य * 10 + 문자 - '0';
                if (++자릿수 > 3 || मूल्य > 255) return 0;
            }
        }
        return 부분 == 4 ? नतीजा : 0;
    }
    public static int चलाबू() {
        if (사용자.인수개수() != 3) { 사용자.लिखू("Usage: run udp IP PORT TEXT\n"); return 2; }
        int पता = पता(사용자.आर्गुमेंट्स(0)), 창구 = 숫자(사용자.आर्गुमेंट्स(1));
        String विषय = 사용자.आर्गुमेंट्स(2);
        if (पता == 0 || 창구 < 1 || विषय.length() > 1024) { 사용자.लिखू("Bad destination\n"); return 2; }
        int 손잡이 = 사용자.통신열기(0);
        if (손잡이 < 0) { 사용자.लिखू("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < विषय.length(); 번호++) 자료[번호] = विषय.charAt(번호);
        if (사용자.자료보내기(손잡이, पता, 창구, 자료, विषय.length()) < 0) {
            사용자.लिखू("UDP SEND FAILED\n"); 사용자.통신닫기(손잡이); return 4;
        }
        사용자.लिखू("UDP SENT\n");
        int 받은길이 = 사용자.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == विषय.length() && 사용자.보낸주소(손잡이) == पता && 사용자.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != विषय.charAt(번호)) 같음 = false;
        사용자.통신닫기(손잡이);
        if (받은길이 < 0) { 사용자.लिखू("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        사용자.लिखू(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
