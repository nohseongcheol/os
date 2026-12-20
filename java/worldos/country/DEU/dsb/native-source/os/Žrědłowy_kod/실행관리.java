// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 Wužywaŕ 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Adresa, int dłujkosć) {
        return Adresa >= 사용자시작 && Adresa < 사용자끝 && dłujkosć >= 0 && dłujkosć <= 사용자끝 - Adresa;
    }

    static int numer(int Adresa) { return 기억공간.정수읽기(Adresa); }
    static int 짧은수(int Adresa) { return rěd.기억읽기(Adresa) | rěd.기억읽기(Adresa + 1) << 8; }
    static void 수쓰기(int Adresa, int Gódnota) {
        for (int 번호 = 0; 번호 < 4; 번호++) rěd.기억쓰기(Adresa + 번호, Gódnota >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Adresa = rěd.실행묶음();
        int Wjelikosć_byte = rěd.실행묶음크기();
        if (Wjelikosć_byte < 8 || numer(Adresa) != 0x50414b4a) return 0;
        int 개수 = numer(Adresa + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Wjelikosć_byte - 8) / 24 ? 개수 : 0;
    }

    static void Lisćina() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = rěd.실행묶음() + 8 + 번호 * 24;
            for (int Znamuško = 0; Znamuško < 16 && rěd.기억읽기(항목 + Znamuško) != 0; Znamuško++)
                문자단말.문자(rěd.기억읽기(항목 + Znamuško));
            문자단말.쓰기("\n");
        }
    }

    static int Pytaś(int[] Zapódaśe, int 시작, int dłujkosć) {
        if (dłujkosć <= 0 || dłujkosć >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = rěd.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = rěd.기억읽기(항목 + dłujkosć) == 0;
            for (int Znamuško = 0; Znamuško < dłujkosć; Znamuško++)
                if (Zapódaśe[시작 + Znamuško] != rěd.기억읽기(항목 + Znamuško)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Dataja, int dłujkosć) {
        if (dłujkosć < 52 || numer(Dataja) != 0x464c457f || rěd.기억읽기(Dataja + 4) != 1
            || rěd.기억읽기(Dataja + 5) != 1 || rěd.기억읽기(Dataja + 6) != 1
            || 짧은수(Dataja + 16) != 2 || 짧은수(Dataja + 18) != 3 || numer(Dataja + 20) != 1
            || 짧은수(Dataja + 40) != 52 || 짧은수(Dataja + 42) != 32) return -8;
        int 진입 = numer(Dataja + 24);
        int 표위치 = numer(Dataja + 28);
        int 개수 = 짧은수(Dataja + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > dłujkosć - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabela = Dataja + 표위치 + 번호 * 32;
            int 종류 = numer(Tabela);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int Pozicija = numer(Tabela + 4), Adresa = numer(Tabela + 8), 파일크기 = numer(Tabela + 16), 기억크기 = numer(Tabela + 20);
            int 정렬 = numer(Tabela + 28);
            if (Adresa < 사용자시작 || Adresa >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Adresa
                || 파일크기 < 0 || 파일크기 > 기억크기 || Pozicija < 0 || (파일크기 > 0 && Pozicija > dłujkosć - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Adresa - Pozicija) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Dataja + 표위치 + 앞 * 32;
                if (numer(이전) == 1 && 기억크기 > 0 && numer(이전 + 20) > 0
                    && Adresa < numer(이전 + 8) + numer(이전 + 20) && numer(이전 + 8) < Adresa + 기억크기) return -8;
            }
            if ((numer(Tabela + 24) & 1) != 0 && 진입 >= Adresa && 진입 - Adresa < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Zapódaśe, int 시작, int dłujkosć) {
        while (시작 < dłujkosć && Zapódaśe[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < dłujkosć && Zapódaśe[끝] != ' ') 끝++;
        int 항목 = Pytaś(Zapódaśe, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int Pozicija = numer(항목 + 16), Wjelikosć_byte = numer(항목 + 20);
        if (Pozicija < 8 + 묶음개수() * 24 || Wjelikosć_byte < 52 || Pozicija > rěd.실행묶음크기() - Wjelikosć_byte) return -8;
        int Dataja = rěd.실행묶음() + Pozicija;
        int 진입 = 검증(Dataja, Wjelikosć_byte);
        if (진입 < 0) return 진입;
        rěd.사용자비우기();
        int 표위치 = numer(Dataja + 28), 개수 = 짧은수(Dataja + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabela = Dataja + 표위치 + 번호 * 32;
            if (numer(Tabela) != 1) continue;
            int 원본 = Dataja + numer(Tabela + 4), 목적 = numer(Tabela + 8), 파일크기 = numer(Tabela + 16);
            for (int byteow = 0; byteow < 파일크기; byteow++) rěd.기억쓰기(목적 + byteow, rěd.기억읽기(원본 + byteow));
        }
        인수수 = 0;
        int Składowaś = 인수시작;
        while (끝 < dłujkosć) {
            while (끝 < dłujkosć && Zapódaśe[끝] == ' ') 끝++;
            if (끝 == dłujkosć) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < dłujkosć && Zapódaśe[끝] != ' ') 끝++;
            인수주소[인수수++] = Składowaś;
            수쓰기(Składowaś, 끝 - 시작);
            for (int Znamuško = 시작; Znamuško < 끝; Znamuško++) 수쓰기(Składowaś + 4 + (Znamuško - 시작) * 4, Zapódaśe[Znamuško]);
            Składowaś += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int wuslědk = rěd.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return wuslědk;
    }
}
