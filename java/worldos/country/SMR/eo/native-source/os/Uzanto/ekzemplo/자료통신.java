// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String Teksto) {
        if (Teksto == null || Teksto.length() == 0) return -1;
        int rezulto = 0;
        for (int indekso = 0; indekso < Teksto.length(); indekso++) {
            int Valoro = Teksto.charAt(indekso) - '0';
            if (Valoro < 0 || Valoro > 9 || rezulto > 6553) return -1;
            rezulto = rezulto * 10 + Valoro;
            if (rezulto > 65535) return -1;
        }
        return rezulto;
    }
    static int adreso(String Teksto) {
        if (Teksto == null) return 0;
        int Valoro = 0, rezulto = 0, 부분 = 0, 자릿수 = 0;
        for (int indekso = 0; indekso <= Teksto.length(); indekso++) {
            int 문자 = indekso == Teksto.length() ? '.' : Teksto.charAt(indekso);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                rezulto = (rezulto << 8) | Valoro; 부분++; Valoro = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Valoro = Valoro * 10 + 문자 - '0';
                if (++자릿수 > 3 || Valoro > 255) return 0;
            }
        }
        return 부분 == 4 ? rezulto : 0;
    }
    public static int Ruli() {
        if (Uzanto.인수개수() != 3) { Uzanto.Skribo("Usage: run udp IP PORT TEXT\n"); return 2; }
        int adreso = adreso(Uzanto.Argumentoj(0)), 창구 = 숫자(Uzanto.Argumentoj(1));
        String enhavo = Uzanto.Argumentoj(2);
        if (adreso == 0 || 창구 < 1 || enhavo.length() > 1024) { Uzanto.Skribo("Bad destination\n"); return 2; }
        int 손잡이 = Uzanto.통신열기(0);
        if (손잡이 < 0) { Uzanto.Skribo("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] datumo = new int[1024];
        for (int indekso = 0; indekso < enhavo.length(); indekso++) datumo[indekso] = enhavo.charAt(indekso);
        if (Uzanto.자료보내기(손잡이, adreso, 창구, datumo, enhavo.length()) < 0) {
            Uzanto.Skribo("UDP SEND FAILED\n"); Uzanto.통신닫기(손잡이); return 4;
        }
        Uzanto.Skribo("UDP SENT\n");
        int 받은길이 = Uzanto.자료받기(손잡이, datumo, 1500);
        boolean 같음 = 받은길이 == enhavo.length() && Uzanto.보낸주소(손잡이) == adreso && Uzanto.보낸창구(손잡이) == 창구;
        if (같음) for (int indekso = 0; indekso < 받은길이; indekso++) if (datumo[indekso] != enhavo.charAt(indekso)) 같음 = false;
        Uzanto.통신닫기(손잡이);
        if (받은길이 < 0) { Uzanto.Skribo("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Uzanto.Skribo(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
