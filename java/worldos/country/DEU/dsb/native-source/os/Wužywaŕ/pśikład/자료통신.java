// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int wuslědk = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Gódnota = 글.charAt(번호) - '0';
            if (Gódnota < 0 || Gódnota > 9 || wuslědk > 6553) return -1;
            wuslědk = wuslědk * 10 + Gódnota;
            if (wuslědk > 65535) return -1;
        }
        return wuslědk;
    }
    static int Adresa(String 글) {
        if (글 == null) return 0;
        int Gódnota = 0, wuslědk = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int 문자 = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                wuslědk = (wuslědk << 8) | Gódnota; 부분++; Gódnota = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Gódnota = Gódnota * 10 + 문자 - '0';
                if (++자릿수 > 3 || Gódnota > 255) return 0;
            }
        }
        return 부분 == 4 ? wuslědk : 0;
    }
    public static int 시작() {
        if (Wužywaŕ.인수개수() != 3) { Wužywaŕ.쓰기("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Adresa = Adresa(Wužywaŕ.인수(0)), 창구 = 숫자(Wužywaŕ.인수(1));
        String Wopśimjeśe = Wužywaŕ.인수(2);
        if (Adresa == 0 || 창구 < 1 || Wopśimjeśe.length() > 1024) { Wužywaŕ.쓰기("Bad destination\n"); return 2; }
        int 손잡이 = Wužywaŕ.통신열기(0);
        if (손잡이 < 0) { Wužywaŕ.쓰기("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Wopśimjeśe.length(); 번호++) 자료[번호] = Wopśimjeśe.charAt(번호);
        if (Wužywaŕ.자료보내기(손잡이, Adresa, 창구, 자료, Wopśimjeśe.length()) < 0) {
            Wužywaŕ.쓰기("UDP SEND FAILED\n"); Wužywaŕ.통신닫기(손잡이); return 4;
        }
        Wužywaŕ.쓰기("UDP SENT\n");
        int 받은길이 = Wužywaŕ.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Wopśimjeśe.length() && Wužywaŕ.보낸주소(손잡이) == Adresa && Wužywaŕ.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Wopśimjeśe.charAt(번호)) 같음 = false;
        Wužywaŕ.통신닫기(손잡이);
        if (받은길이 < 0) { Wužywaŕ.쓰기("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Wužywaŕ.쓰기(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
