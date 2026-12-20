// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Maximum Talha/홀수 longor 데이터그램으로 실제 RTL8139 수신 고리 순환을 시험한다. */
public final class 통신반복 {
    public static int Executar_2() {
        if (Utilizaire.인수개수() != 1) { Utilizaire.Escritura("Usage: run stress PORT\n"); return 2; }
        String Tèxte = Utilizaire.인수(0);
        int 창구 = 0;
        for (int 번호 = 0; 번호 < Tèxte.length(); 번호++) {
            if (Tèxte.charAt(번호) < '0' || Tèxte.charAt(번호) > '9' || 창구 > 6553) return 2;
            창구 = 창구 * 10 + Tèxte.charAt(번호) - '0';
        }
        if (창구 < 1 || 창구 > 65535) return 2;
        int 손잡이 = Utilizaire.통신열기(0);
        if (손잡이 < 0) return 3;
        int[] 자료 = new int[1024];
        for (int 회차 = 0; 회차 < 24; 회차++) {
            int longor = 1024 - (회차 & 1);
            for (int 번호 = 0; 번호 < longor; 번호++) 자료[번호] = (번호 + 회차) & 255;
            if (Utilizaire.자료보내기(손잡이, 0x0a000202, 창구, 자료, longor) != longor) return 4;
            if (Utilizaire.자료받기(손잡이, 자료, 300) != longor) return 5;
            for (int 번호 = 0; 번호 < longor; 번호++) if (자료[번호] != ((번호 + 회차) & 255)) return 6;
        }
        Utilizaire.통신닫기(손잡이);
        Utilizaire.Escritura("UDP STRESS PASS: 24 full/odd datagrams\n");
        return 0;
    }
}
