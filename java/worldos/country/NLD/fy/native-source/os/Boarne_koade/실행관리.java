// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Lêze 전용 실행 묶음의 ELF32 검증, Arguminten 전달, 한 번에 한 Brûker 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Adres, int lingtemaat) {
        return Adres >= 사용자시작 && Adres < 사용자끝 && lingtemaat >= 0 && lingtemaat <= 사용자끝 - Adres;
    }

    static int nûmer(int Adres) { return 기억공간.정수읽기(Adres); }
    static int 짧은수(int Adres) { return Apparaat.기억읽기(Adres) | Apparaat.기억읽기(Adres + 1) << 8; }
    static void 수쓰기(int Adres, int Wearde) {
        for (int 번호 = 0; 번호 < 4; 번호++) Apparaat.기억쓰기(Adres + 번호, Wearde >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Adres = Apparaat.실행묶음();
        int Grutte = Apparaat.실행묶음크기();
        if (Grutte < 8 || nûmer(Adres) != 0x50414b4a) return 0;
        int 개수 = nûmer(Adres + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Grutte - 8) / 24 ? 개수 : 0;
    }

    static void List() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Apparaat.실행묶음() + 8 + 번호 * 24;
            for (int Teken = 0; Teken < 16 && Apparaat.기억읽기(항목 + Teken) != 0; Teken++)
                문자단말.문자(Apparaat.기억읽기(항목 + Teken));
            문자단말.Skriuwe("\n");
        }
    }

    static int 찾기(int[] Ynfier, int Start, int lingtemaat) {
        if (lingtemaat <= 0 || lingtemaat >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Apparaat.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = Apparaat.기억읽기(항목 + lingtemaat) == 0;
            for (int Teken = 0; Teken < lingtemaat; Teken++)
                if (Ynfier[Start + Teken] != Apparaat.기억읽기(항목 + Teken)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Bestân, int lingtemaat) {
        if (lingtemaat < 52 || nûmer(Bestân) != 0x464c457f || Apparaat.기억읽기(Bestân + 4) != 1
            || Apparaat.기억읽기(Bestân + 5) != 1 || Apparaat.기억읽기(Bestân + 6) != 1
            || 짧은수(Bestân + 16) != 2 || 짧은수(Bestân + 18) != 3 || nûmer(Bestân + 20) != 1
            || 짧은수(Bestân + 40) != 52 || 짧은수(Bestân + 42) != 32) return -8;
        int 진입 = nûmer(Bestân + 24);
        int 표위치 = nûmer(Bestân + 28);
        int 개수 = 짧은수(Bestân + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > lingtemaat - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabel = Bestân + 표위치 + 번호 * 32;
            int 종류 = nûmer(Tabel);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int plak = nûmer(Tabel + 4), Adres = nûmer(Tabel + 8), 파일크기 = nûmer(Tabel + 16), 기억크기 = nûmer(Tabel + 20);
            int 정렬 = nûmer(Tabel + 28);
            if (Adres < 사용자시작 || Adres >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Adres
                || 파일크기 < 0 || 파일크기 > 기억크기 || plak < 0 || (파일크기 > 0 && plak > lingtemaat - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Adres - plak) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Bestân + 표위치 + 앞 * 32;
                if (nûmer(이전) == 1 && 기억크기 > 0 && nûmer(이전 + 20) > 0
                    && Adres < nûmer(이전 + 8) + nûmer(이전 + 20) && nûmer(이전 + 8) < Adres + 기억크기) return -8;
            }
            if ((nûmer(Tabel + 24) & 1) != 0 && 진입 >= Adres && 진입 - Adres < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Ynfier, int Start, int lingtemaat) {
        while (Start < lingtemaat && Ynfier[Start] == ' ') Start++;
        int 끝 = Start;
        while (끝 < lingtemaat && Ynfier[끝] != ' ') 끝++;
        int 항목 = 찾기(Ynfier, Start, 끝 - Start);
        if (항목 == 0) return -2;
        int plak = nûmer(항목 + 16), Grutte = nûmer(항목 + 20);
        if (plak < 8 + 묶음개수() * 24 || Grutte < 52 || plak > Apparaat.실행묶음크기() - Grutte) return -8;
        int Bestân = Apparaat.실행묶음() + plak;
        int 진입 = 검증(Bestân, Grutte);
        if (진입 < 0) return 진입;
        Apparaat.사용자비우기();
        int 표위치 = nûmer(Bestân + 28), 개수 = 짧은수(Bestân + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabel = Bestân + 표위치 + 번호 * 32;
            if (nûmer(Tabel) != 1) continue;
            int 원본 = Bestân + nûmer(Tabel + 4), 목적 = nûmer(Tabel + 8), 파일크기 = nûmer(Tabel + 16);
            for (int 바이트 = 0; 바이트 < 파일크기; 바이트++) Apparaat.기억쓰기(목적 + 바이트, Apparaat.기억읽기(원본 + 바이트));
        }
        인수수 = 0;
        int 저장 = 인수시작;
        while (끝 < lingtemaat) {
            while (끝 < lingtemaat && Ynfier[끝] == ' ') 끝++;
            if (끝 == lingtemaat) break;
            if (인수수 == 인수주소.length) return -22;
            Start = 끝;
            while (끝 < lingtemaat && Ynfier[끝] != ' ') 끝++;
            인수주소[인수수++] = 저장;
            수쓰기(저장, 끝 - Start);
            for (int Teken = Start; Teken < 끝; Teken++) 수쓰기(저장 + 4 + (Teken - Start) * 4, Ynfier[Teken]);
            저장 += 4 + (끝 - Start) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int ôfrin = Apparaat.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return ôfrin;
    }
}
