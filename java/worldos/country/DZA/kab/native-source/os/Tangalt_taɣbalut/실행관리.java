// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, Ifukal 전달, 한 번에 한 Aseqdac 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Tansa, int Tanzagt) {
        return Tansa >= 사용자시작 && Tansa < 사용자끝 && Tanzagt >= 0 && Tanzagt <= 사용자끝 - Tansa;
    }

    static int 수(int Tansa) { return 기억공간.정수읽기(Tansa); }
    static int 짧은수(int Tansa) { return Ibenk.기억읽기(Tansa) | Ibenk.기억읽기(Tansa + 1) << 8; }
    static void 수쓰기(int Tansa, int Azal) {
        for (int 번호 = 0; 번호 < 4; 번호++) Ibenk.기억쓰기(Tansa + 번호, Azal >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Tansa = Ibenk.실행묶음();
        int Teɣzi = Ibenk.실행묶음크기();
        if (Teɣzi < 8 || 수(Tansa) != 0x50414b4a) return 0;
        int 개수 = 수(Tansa + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Teɣzi - 8) / 24 ? 개수 : 0;
    }

    static void Tabdart() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Ibenk.실행묶음() + 8 + 번호 * 24;
            for (int Asekkil = 0; Asekkil < 16 && Ibenk.기억읽기(항목 + Asekkil) != 0; Asekkil++)
                문자단말.asekkil(Ibenk.기억읽기(항목 + Asekkil));
            문자단말.쓰기("\n");
        }
    }

    static int Nadi(int[] Anekcam, int 시작, int Tanzagt) {
        if (Tanzagt <= 0 || Tanzagt >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Ibenk.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = Ibenk.기억읽기(항목 + Tanzagt) == 0;
            for (int Asekkil = 0; Asekkil < Tanzagt; Asekkil++)
                if (Anekcam[시작 + Asekkil] != Ibenk.기억읽기(항목 + Asekkil)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Afaylu, int Tanzagt) {
        if (Tanzagt < 52 || 수(Afaylu) != 0x464c457f || Ibenk.기억읽기(Afaylu + 4) != 1
            || Ibenk.기억읽기(Afaylu + 5) != 1 || Ibenk.기억읽기(Afaylu + 6) != 1
            || 짧은수(Afaylu + 16) != 2 || 짧은수(Afaylu + 18) != 3 || 수(Afaylu + 20) != 1
            || 짧은수(Afaylu + 40) != 52 || 짧은수(Afaylu + 42) != 32) return -8;
        int 진입 = 수(Afaylu + 24);
        int 표위치 = 수(Afaylu + 28);
        int 개수 = 짧은수(Afaylu + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > Tanzagt - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tadabut = Afaylu + 표위치 + 번호 * 32;
            int 종류 = 수(Tadabut);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 Qqen/해석기 미지원
            if (종류 != 1) continue;
            int Adeg = 수(Tadabut + 4), Tansa = 수(Tadabut + 8), 파일크기 = 수(Tadabut + 16), 기억크기 = 수(Tadabut + 20);
            int 정렬 = 수(Tadabut + 28);
            if (Tansa < 사용자시작 || Tansa >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Tansa
                || 파일크기 < 0 || 파일크기 > 기억크기 || Adeg < 0 || (파일크기 > 0 && Adeg > Tanzagt - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Tansa - Adeg) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Afaylu + 표위치 + 앞 * 32;
                if (수(이전) == 1 && 기억크기 > 0 && 수(이전 + 20) > 0
                    && Tansa < 수(이전 + 8) + 수(이전 + 20) && 수(이전 + 8) < Tansa + 기억크기) return -8;
            }
            if ((수(Tadabut + 24) & 1) != 0 && 진입 >= Tansa && 진입 - Tansa < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Anekcam, int 시작, int Tanzagt) {
        while (시작 < Tanzagt && Anekcam[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < Tanzagt && Anekcam[끝] != ' ') 끝++;
        int 항목 = Nadi(Anekcam, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int Adeg = 수(항목 + 16), Teɣzi = 수(항목 + 20);
        if (Adeg < 8 + 묶음개수() * 24 || Teɣzi < 52 || Adeg > Ibenk.실행묶음크기() - Teɣzi) return -8;
        int Afaylu = Ibenk.실행묶음() + Adeg;
        int 진입 = 검증(Afaylu, Teɣzi);
        if (진입 < 0) return 진입;
        Ibenk.사용자비우기();
        int 표위치 = 수(Afaylu + 28), 개수 = 짧은수(Afaylu + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tadabut = Afaylu + 표위치 + 번호 * 32;
            if (수(Tadabut) != 1) continue;
            int 원본 = Afaylu + 수(Tadabut + 4), 목적 = 수(Tadabut + 8), 파일크기 = 수(Tadabut + 16);
            for (int aṭamdan = 0; aṭamdan < 파일크기; aṭamdan++) Ibenk.기억쓰기(목적 + aṭamdan, Ibenk.기억읽기(원본 + aṭamdan));
        }
        인수수 = 0;
        int Sekles = 인수시작;
        while (끝 < Tanzagt) {
            while (끝 < Tanzagt && Anekcam[끝] == ' ') 끝++;
            if (끝 == Tanzagt) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < Tanzagt && Anekcam[끝] != ' ') 끝++;
            인수주소[인수수++] = Sekles;
            수쓰기(Sekles, 끝 - 시작);
            for (int Asekkil = 시작; Asekkil < 끝; Asekkil++) 수쓰기(Sekles + 4 + (Asekkil - 시작) * 4, Anekcam[Asekkil]);
            Sekles += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int Agmuḍ = Ibenk.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return Agmuḍ;
    }
}
