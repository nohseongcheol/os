// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public final class 자료통신 {
    static int 숫자(String Tèxte) {
        if (Tèxte == null || Tèxte.length() == 0) return -1;
        int resultat = 0;
        for (int 번호 = 0; 번호 < Tèxte.length(); 번호++) {
            int Valor = Tèxte.charAt(번호) - '0';
            if (Valor < 0 || Valor > 9 || resultat > 6553) return -1;
            resultat = resultat * 10 + Valor;
            if (resultat > 65535) return -1;
        }
        return resultat;
    }
    static int Adreça(String Tèxte) {
        if (Tèxte == null) return 0;
        int Valor = 0, resultat = 0, 부분 = 0, 자릿수 = 0;
        for (int 번호 = 0; 번호 <= Tèxte.length(); 번호++) {
            int 문자 = 번호 == Tèxte.length() ? '.' : Tèxte.charAt(번호);
            if (문자 == '.') {
                if (자릿수 == 0 || 부분 == 4) return 0;
                resultat = (resultat << 8) | Valor; 부분++; Valor = 0; 자릿수 = 0;
            } else {
                if (문자 < '0' || 문자 > '9') return 0;
                Valor = Valor * 10 + 문자 - '0';
                if (++자릿수 > 3 || Valor > 255) return 0;
            }
        }
        return 부분 == 4 ? resultat : 0;
    }
    public static int Executar_2() {
        if (Utilizaire.인수개수() != 3) { Utilizaire.Escritura("Usage: run udp IP PORT TEXT\n"); return 2; }
        int Adreça = Adreça(Utilizaire.인수(0)), 창구 = 숫자(Utilizaire.인수(1));
        String Contengut = Utilizaire.인수(2);
        if (Adreça == 0 || 창구 < 1 || Contengut.length() > 1024) { Utilizaire.Escritura("Bad destination\n"); return 2; }
        int 손잡이 = Utilizaire.통신열기(0);
        if (손잡이 < 0) { Utilizaire.Escritura("UDP OPEN FAILED (network unavailable)\n"); return 3; }
        int[] 자료 = new int[1024];
        for (int 번호 = 0; 번호 < Contengut.length(); 번호++) 자료[번호] = Contengut.charAt(번호);
        if (Utilizaire.자료보내기(손잡이, Adreça, 창구, 자료, Contengut.length()) < 0) {
            Utilizaire.Escritura("UDP SEND FAILED\n"); Utilizaire.통신닫기(손잡이); return 4;
        }
        Utilizaire.Escritura("UDP SENT\n");
        int 받은길이 = Utilizaire.자료받기(손잡이, 자료, 1500);
        boolean 같음 = 받은길이 == Contengut.length() && Utilizaire.보낸주소(손잡이) == Adreça && Utilizaire.보낸창구(손잡이) == 창구;
        if (같음) for (int 번호 = 0; 번호 < 받은길이; 번호++) if (자료[번호] != Contengut.charAt(번호)) 같음 = false;
        Utilizaire.통신닫기(손잡이);
        if (받은길이 < 0) { Utilizaire.Escritura("UDP RECEIVE TIMEOUT/ERROR\n"); return 5; }
        Utilizaire.Escritura(같음 ? "UDP ECHO PASS\n" : "UDP REPLY MISMATCH\n");
        return 같음 ? 0 : 6;
    }
}
