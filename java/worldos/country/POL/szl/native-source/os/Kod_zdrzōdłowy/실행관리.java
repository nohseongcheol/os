// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 Używocz 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Adresa, int dugość) {
        return Adresa >= 사용자시작 && Adresa < 사용자끝 && dugość >= 0 && dugość <= 사용자끝 - Adresa;
    }

    static int ličba(int Adresa) { return 기억공간.정수읽기(Adresa); }
    static int 짧은수(int Adresa) { return Maszina.기억읽기(Adresa) | Maszina.기억읽기(Adresa + 1) << 8; }
    static void 수쓰기(int Adresa, int Werta) {
        for (int 번호 = 0; 번호 < 4; 번호++) Maszina.기억쓰기(Adresa + 번호, Werta >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Adresa = Maszina.실행묶음();
        int Rozmior_bajty = Maszina.실행묶음크기();
        if (Rozmior_bajty < 8 || ličba(Adresa) != 0x50414b4a) return 0;
        int 개수 = ličba(Adresa + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Rozmior_bajty - 8) / 24 ? 개수 : 0;
    }

    static void Wykoz() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Maszina.실행묶음() + 8 + 번호 * 24;
            for (int Znak = 0; Znak < 16 && Maszina.기억읽기(항목 + Znak) != 0; Znak++)
                문자단말.문자(Maszina.기억읽기(항목 + Znak));
            문자단말.쓰기("\n");
        }
    }

    static int 찾기(int[] Wkludzanie, int 시작, int dugość) {
        if (dugość <= 0 || dugość >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Maszina.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = Maszina.기억읽기(항목 + dugość) == 0;
            for (int Znak = 0; Znak < dugość; Znak++)
                if (Wkludzanie[시작 + Znak] != Maszina.기억읽기(항목 + Znak)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Zbiōr, int dugość) {
        if (dugość < 52 || ličba(Zbiōr) != 0x464c457f || Maszina.기억읽기(Zbiōr + 4) != 1
            || Maszina.기억읽기(Zbiōr + 5) != 1 || Maszina.기억읽기(Zbiōr + 6) != 1
            || 짧은수(Zbiōr + 16) != 2 || 짧은수(Zbiōr + 18) != 3 || ličba(Zbiōr + 20) != 1
            || 짧은수(Zbiōr + 40) != 52 || 짧은수(Zbiōr + 42) != 32) return -8;
        int 진입 = ličba(Zbiōr + 24);
        int 표위치 = ličba(Zbiōr + 28);
        int 개수 = 짧은수(Zbiōr + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > dugość - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabula = Zbiōr + 표위치 + 번호 * 32;
            int 종류 = ličba(Tabula);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int Położynie = ličba(Tabula + 4), Adresa = ličba(Tabula + 8), 파일크기 = ličba(Tabula + 16), 기억크기 = ličba(Tabula + 20);
            int 정렬 = ličba(Tabula + 28);
            if (Adresa < 사용자시작 || Adresa >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Adresa
                || 파일크기 < 0 || 파일크기 > 기억크기 || Położynie < 0 || (파일크기 > 0 && Położynie > dugość - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Adresa - Położynie) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Zbiōr + 표위치 + 앞 * 32;
                if (ličba(이전) == 1 && 기억크기 > 0 && ličba(이전 + 20) > 0
                    && Adresa < ličba(이전 + 8) + ličba(이전 + 20) && ličba(이전 + 8) < Adresa + 기억크기) return -8;
            }
            if ((ličba(Tabula + 24) & 1) != 0 && 진입 >= Adresa && 진입 - Adresa < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Wkludzanie, int 시작, int dugość) {
        while (시작 < dugość && Wkludzanie[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < dugość && Wkludzanie[끝] != ' ') 끝++;
        int 항목 = 찾기(Wkludzanie, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int Położynie = ličba(항목 + 16), Rozmior_bajty = ličba(항목 + 20);
        if (Położynie < 8 + 묶음개수() * 24 || Rozmior_bajty < 52 || Położynie > Maszina.실행묶음크기() - Rozmior_bajty) return -8;
        int Zbiōr = Maszina.실행묶음() + Położynie;
        int 진입 = 검증(Zbiōr, Rozmior_bajty);
        if (진입 < 0) return 진입;
        Maszina.사용자비우기();
        int 표위치 = ličba(Zbiōr + 28), 개수 = 짧은수(Zbiōr + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabula = Zbiōr + 표위치 + 번호 * 32;
            if (ličba(Tabula) != 1) continue;
            int 원본 = Zbiōr + ličba(Tabula + 4), 목적 = ličba(Tabula + 8), 파일크기 = ličba(Tabula + 16);
            for (int bajta = 0; bajta < 파일크기; bajta++) Maszina.기억쓰기(목적 + bajta, Maszina.기억읽기(원본 + bajta));
        }
        인수수 = 0;
        int 저장 = 인수시작;
        while (끝 < dugość) {
            while (끝 < dugość && Wkludzanie[끝] == ' ') 끝++;
            if (끝 == dugość) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < dugość && Wkludzanie[끝] != ' ') 끝++;
            인수주소[인수수++] = 저장;
            수쓰기(저장, 끝 - 시작);
            for (int Znak = 시작; Znak < 끝; Znak++) 수쓰기(저장 + 4 + (Znak - 시작) * 4, Wkludzanie[Znak]);
            저장 += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int Wynik = Maszina.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return Wynik;
    }
}
