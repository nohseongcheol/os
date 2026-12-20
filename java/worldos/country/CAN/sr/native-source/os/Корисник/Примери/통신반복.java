// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Максимум Величина/홀수 дужина 데이터그램으로 실제 RTL8139 수신 고리 순환을 시험한다. */
public final class 통신반복 {
    public static int Покрени() {
        if (Корисник.인수개수() != 1) { Корисник.Пише("Usage: run stress PORT\n"); return 2; }
        String Текст = Корисник.Аргументи(0);
        int 창구 = 0;
        for (int 번호 = 0; 번호 < Текст.length(); 번호++) {
            if (Текст.charAt(번호) < '0' || Текст.charAt(번호) > '9' || 창구 > 6553) return 2;
            창구 = 창구 * 10 + Текст.charAt(번호) - '0';
        }
        if (창구 < 1 || 창구 > 65535) return 2;
        int 손잡이 = Корисник.통신열기(0);
        if (손잡이 < 0) return 3;
        int[] податак = new int[1024];
        for (int 회차 = 0; 회차 < 24; 회차++) {
            int дужина = 1024 - (회차 & 1);
            for (int 번호 = 0; 번호 < дужина; 번호++) податак[번호] = (번호 + 회차) & 255;
            if (Корисник.자료보내기(손잡이, 0x0a000202, 창구, податак, дужина) != дужина) return 4;
            if (Корисник.자료받기(손잡이, податак, 300) != дужина) return 5;
            for (int 번호 = 0; 번호 < дужина; 번호++) if (податак[번호] != ((번호 + 회차) & 255)) return 6;
        }
        Корисник.통신닫기(손잡이);
        Корисник.Пише("UDP STRESS PASS: 24 full/odd datagrams\n");
        return 0;
    }
}
