// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String 글) {
        if (글 == null || 글.length() == 0) return -1;
        int Agmuḍ = 0;
        for (int 번호 = 0; 번호 < 글.length(); 번호++) {
            int Azal = 글.charAt(번호) - '0';
            if (Azal < 0 || Azal > 9 || Agmuḍ > 6553) return -1;
            Agmuḍ = Agmuḍ * 10 + Azal;
            if (Agmuḍ > 65535) return -1;
        }
        return Agmuḍ;
    }
    static int Tansa(String 글) {
        if (글 == null) return 0;
        int Azal = 0, Agmuḍ = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= 글.length(); 번호++) {
            int asekkil = 번호 == 글.length() ? '.' : 글.charAt(번호);
            if (asekkil == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                Agmuḍ = (Agmuḍ << 8) | Azal; 부분++; Azal = 0; 자릿수 = 0;
            } else {
                if (asekkil < '0' || asekkil > '9') return 0;
                Azal = Azal * 10 + asekkil - '0';
                if (++자릿수 > 3 || Azal > 255) return 0;
            }
        }
        return 부분 == 4 ? Agmuḍ : 0;
    }
    public static int 시작() {
        if (Aseqdac.인수개수() != 3) { Aseqdac.쓰기("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Tansa = Tansa(Aseqdac.Ifukal(0)), 창구 = 숫자(Aseqdac.Ifukal(1));
        String Agbur = Aseqdac.Ifukal(2);
        if (Tansa == 0 || 창구 < 1 || Agbur.length() > 1024) { Aseqdac.쓰기("Bad destination\n"); return 2; }
        int 손잡이 = Aseqdac.통신열기(0);
        if (손잡이 < 0) { Aseqdac.쓰기("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Agbur.length(); 번호++) 자료[번호] = Agbur.charAt(번호);
        if (Aseqdac.자료보내기(손잡이, Tansa, 창구, 자료, Agbur.length()) < 0) {
            Aseqdac.쓰기("UDP SEND FAILED\n"); Aseqdac.통신닫기(손잡이); return 4;
        }
        Aseqdac.쓰기("UDP SENT\n");
        int 받은길이 = Aseqdac.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Agbur.length() && Aseqdac.보낸주소(손잡이) == Tansa && Aseqdac.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Agbur.charAt(번호)) 같음 = false;
        Aseqdac.통신닫기(손잡이);
        if (받은길이 < 0) { Aseqdac.쓰기("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Aseqdac.쓰기(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
