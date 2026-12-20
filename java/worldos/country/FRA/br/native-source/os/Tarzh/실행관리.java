// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Lenn 전용 실행 묶음의 ELF32 검증, Arventennoù 전달, 한 번에 한 Arveriad 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Chomlec_h, int hed) {
        return Chomlec_h >= 사용자시작 && Chomlec_h < 사용자끝 && hed >= 0 && hed <= 사용자끝 - Chomlec_h;
    }

    static int niver(int Chomlec_h) { return 기억공간.정수읽기(Chomlec_h); }
    static int 짧은수(int Chomlec_h) { return Trobarzhell.기억읽기(Chomlec_h) | Trobarzhell.기억읽기(Chomlec_h + 1) << 8; }
    static void 수쓰기(int Chomlec_h, int Talvoud) {
        for (int 번호 = 0; 번호 < 4; 번호++) Trobarzhell.기억쓰기(Chomlec_h + 번호, Talvoud >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Chomlec_h = Trobarzhell.실행묶음();
        int Ment = Trobarzhell.실행묶음크기();
        if (Ment < 8 || niver(Chomlec_h) != 0x50414b4a) return 0;
        int 개수 = niver(Chomlec_h + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Ment - 8) / 24 ? 개수 : 0;
    }

    static void Roll() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Trobarzhell.실행묶음() + 8 + 번호 * 24;
            for (int Arouezennoù = 0; Arouezennoù < 16 && Trobarzhell.기억읽기(항목 + Arouezennoù) != 0; Arouezennoù++)
                문자단말.문자(Trobarzhell.기억읽기(항목 + Arouezennoù));
            문자단말.Skrivañ("\n");
        }
    }

    static int 찾기(int[] Enankañ, int Seveniñ_2, int hed) {
        if (hed <= 0 || hed >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Trobarzhell.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = Trobarzhell.기억읽기(항목 + hed) == 0;
            for (int Arouezennoù = 0; Arouezennoù < hed; Arouezennoù++)
                if (Enankañ[Seveniñ_2 + Arouezennoù] != Trobarzhell.기억읽기(항목 + Arouezennoù)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Restr, int hed) {
        if (hed < 52 || niver(Restr) != 0x464c457f || Trobarzhell.기억읽기(Restr + 4) != 1
            || Trobarzhell.기억읽기(Restr + 5) != 1 || Trobarzhell.기억읽기(Restr + 6) != 1
            || 짧은수(Restr + 16) != 2 || 짧은수(Restr + 18) != 3 || niver(Restr + 20) != 1
            || 짧은수(Restr + 40) != 52 || 짧은수(Restr + 42) != 32) return -8;
        int 진입 = niver(Restr + 24);
        int 표위치 = niver(Restr + 28);
        int 개수 = 짧은수(Restr + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > hed - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Taolenn = Restr + 표위치 + 번호 * 32;
            int 종류 = niver(Taolenn);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 Kennaskañ/해석기 미지원
            if (종류 != 1) continue;
            int Lec_hiadur = niver(Taolenn + 4), Chomlec_h = niver(Taolenn + 8), 파일크기 = niver(Taolenn + 16), 기억크기 = niver(Taolenn + 20);
            int 정렬 = niver(Taolenn + 28);
            if (Chomlec_h < 사용자시작 || Chomlec_h >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Chomlec_h
                || 파일크기 < 0 || 파일크기 > 기억크기 || Lec_hiadur < 0 || (파일크기 > 0 && Lec_hiadur > hed - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Chomlec_h - Lec_hiadur) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Restr + 표위치 + 앞 * 32;
                if (niver(이전) == 1 && 기억크기 > 0 && niver(이전 + 20) > 0
                    && Chomlec_h < niver(이전 + 8) + niver(이전 + 20) && niver(이전 + 8) < Chomlec_h + 기억크기) return -8;
            }
            if ((niver(Taolenn + 24) & 1) != 0 && 진입 >= Chomlec_h && 진입 - Chomlec_h < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Enankañ, int Seveniñ_2, int hed) {
        while (Seveniñ_2 < hed && Enankañ[Seveniñ_2] == ' ') Seveniñ_2++;
        int 끝 = Seveniñ_2;
        while (끝 < hed && Enankañ[끝] != ' ') 끝++;
        int 항목 = 찾기(Enankañ, Seveniñ_2, 끝 - Seveniñ_2);
        if (항목 == 0) return -2;
        int Lec_hiadur = niver(항목 + 16), Ment = niver(항목 + 20);
        if (Lec_hiadur < 8 + 묶음개수() * 24 || Ment < 52 || Lec_hiadur > Trobarzhell.실행묶음크기() - Ment) return -8;
        int Restr = Trobarzhell.실행묶음() + Lec_hiadur;
        int 진입 = 검증(Restr, Ment);
        if (진입 < 0) return 진입;
        Trobarzhell.사용자비우기();
        int 표위치 = niver(Restr + 28), 개수 = 짧은수(Restr + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Taolenn = Restr + 표위치 + 번호 * 32;
            if (niver(Taolenn) != 1) continue;
            int 원본 = Restr + niver(Taolenn + 4), 목적 = niver(Taolenn + 8), 파일크기 = niver(Taolenn + 16);
            for (int okted = 0; okted < 파일크기; okted++) Trobarzhell.기억쓰기(목적 + okted, Trobarzhell.기억읽기(원본 + okted));
        }
        인수수 = 0;
        int 저장 = 인수시작;
        while (끝 < hed) {
            while (끝 < hed && Enankañ[끝] == ' ') 끝++;
            if (끝 == hed) break;
            if (인수수 == 인수주소.length) return -22;
            Seveniñ_2 = 끝;
            while (끝 < hed && Enankañ[끝] != ' ') 끝++;
            인수주소[인수수++] = 저장;
            수쓰기(저장, 끝 - Seveniñ_2);
            for (int Arouezennoù = Seveniñ_2; Arouezennoù < 끝; Arouezennoù++) 수쓰기(저장 + 4 + (Arouezennoù - Seveniñ_2) * 4, Enankañ[Arouezennoù]);
            저장 += 4 + (끝 - Seveniñ_2) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int disoc_h = Trobarzhell.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return disoc_h;
    }
}
