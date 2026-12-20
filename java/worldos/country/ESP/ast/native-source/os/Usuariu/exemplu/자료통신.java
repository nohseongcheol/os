// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String Testu) {
        if (Testu == null || Testu.length() == 0) return -1;
        int resultáu = 0;
        for (int 번호 = 0; 번호 < Testu.length(); 번호++) {
            int Valor = Testu.charAt(번호) - '0';
            if (Valor < 0 || Valor > 9 || resultáu > 6553) return -1;
            resultáu = resultáu * 10 + Valor;
            if (resultáu > 65535) return -1;
        }
        return resultáu;
    }
    static int Señes(String Testu) {
        if (Testu == null) return 0;
        int Valor = 0, resultáu = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= Testu.length(); 번호++) {
            int 문자 = 번호 == Testu.length() ? '.' : Testu.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                resultáu = (resultáu << 8) | Valor; 부분++; Valor = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Valor = Valor * 10 + 문자 - '0';
                if (++자릿수 > 3 || Valor > 255) return 0;
            }
        }
        return 부분 == 4 ? resultáu : 0;
    }
    public static int Executar_2() {
        if (Usuariu.인수개수() != 3) { Usuariu.Escritura("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Señes = Señes(Usuariu.Argumentu(0)), 창구 = 숫자(Usuariu.Argumentu(1));
        String Conteníu = Usuariu.Argumentu(2);
        if (Señes == 0 || 창구 < 1 || Conteníu.length() > 1024) { Usuariu.Escritura("Bad destination\n"); return 2; }
        int 손잡이 = Usuariu.통신열기(0);
        if (손잡이 < 0) { Usuariu.Escritura("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Conteníu.length(); 번호++) 자료[번호] = Conteníu.charAt(번호);
        if (Usuariu.자료보내기(손잡이, Señes, 창구, 자료, Conteníu.length()) < 0) {
            Usuariu.Escritura("UDP SEND FAILED\n"); Usuariu.통신닫기(손잡이); return 4;
        }
        Usuariu.Escritura("UDP SENT\n");
        int 받은길이 = Usuariu.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Conteníu.length() && Usuariu.보낸주소(손잡이) == Señes && Usuariu.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Conteníu.charAt(번호)) 같음 = false;
        Usuariu.통신닫기(손잡이);
        if (받은길이 < 0) { Usuariu.Escritura("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Usuariu.Escritura(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
