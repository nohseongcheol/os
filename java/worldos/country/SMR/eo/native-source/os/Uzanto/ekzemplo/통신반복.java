// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Maximum Amplekso/홀수 longo 데이터그램으로 실제 RTL8139 수신 고리 순환을 시험한다. */
public final class 통신반복 {
    public static int Ruli() {
        if (Uzanto.인수개수() != 1) { Uzanto.Skribo("Usage: run stress PORT\n"); return 2; }
        String Teksto = Uzanto.Argumentoj(0);
        int 창구 = 0;
        for (int indekso = 0; indekso < Teksto.length(); indekso++) {
            if (Teksto.charAt(indekso) < '0' || Teksto.charAt(indekso) > '9' || 창구 > 6553) return 2;
            창구 = 창구 * 10 + Teksto.charAt(indekso) - '0';
        }
        if (창구 < 1 || 창구 > 65535) return 2;
        int 손잡이 = Uzanto.통신열기(0);
        if (손잡이 < 0) return 3;
        int[] datumo = new int[1024];
        for (int 회차 = 0; 회차 < 24; 회차++) {
            int longo = 1024 - (회차 & 1);
            for (int indekso = 0; indekso < longo; indekso++) datumo[indekso] = (indekso + 회차) & 255;
            if (Uzanto.자료보내기(손잡이, 0x0a000202, 창구, datumo, longo) != longo) return 4;
            if (Uzanto.자료받기(손잡이, datumo, 300) != longo) return 5;
            for (int indekso = 0; indekso < longo; indekso++) if (datumo[indekso] != ((indekso + 회차) & 255)) return 6;
        }
        Uzanto.통신닫기(손잡이);
        Uzanto.Skribo("UDP STRESS PASS: 24 full/odd datagrams\n");
        return 0;
    }
}
