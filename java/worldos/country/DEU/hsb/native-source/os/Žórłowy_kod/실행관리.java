// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Čitać 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 Wužiwar 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Adresa, int dołhota) {
        return Adresa >= 사용자시작 && Adresa < 사용자끝 && dołhota >= 0 && dołhota <= 사용자끝 - Adresa;
    }

    static int čisło(int Adresa) { return 기억공간.정수읽기(Adresa); }
    static int 짧은수(int Adresa) { return grat.기억읽기(Adresa) | grat.기억읽기(Adresa + 1) << 8; }
    static void 수쓰기(int Adresa, int Hódnota) {
        for (int 번호 = 0; 번호 < 4; 번호++) grat.기억쓰기(Adresa + 번호, Hódnota >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Adresa = grat.실행묶음();
        int wulkosć_byte = grat.실행묶음크기();
        if (wulkosć_byte < 8 || čisło(Adresa) != 0x50414b4a) return 0;
        int 개수 = čisło(Adresa + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (wulkosć_byte - 8) / 24 ? 개수 : 0;
    }

    static void Lisćina() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = grat.실행묶음() + 8 + 번호 * 24;
            for (int Znamješko = 0; Znamješko < 16 && grat.기억읽기(항목 + Znamješko) != 0; Znamješko++)
                문자단말.문자(grat.기억읽기(항목 + Znamješko));
            문자단말.Pisać("\n");
        }
    }

    static int Pytać(int[] Zapodaće, int 시작, int dołhota) {
        if (dołhota <= 0 || dołhota >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = grat.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = grat.기억읽기(항목 + dołhota) == 0;
            for (int Znamješko = 0; Znamješko < dołhota; Znamješko++)
                if (Zapodaće[시작 + Znamješko] != grat.기억읽기(항목 + Znamješko)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Dataja, int dołhota) {
        if (dołhota < 52 || čisło(Dataja) != 0x464c457f || grat.기억읽기(Dataja + 4) != 1
            || grat.기억읽기(Dataja + 5) != 1 || grat.기억읽기(Dataja + 6) != 1
            || 짧은수(Dataja + 16) != 2 || 짧은수(Dataja + 18) != 3 || čisło(Dataja + 20) != 1
            || 짧은수(Dataja + 40) != 52 || 짧은수(Dataja + 42) != 32) return -8;
        int 진입 = čisło(Dataja + 24);
        int 표위치 = čisło(Dataja + 28);
        int 개수 = 짧은수(Dataja + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > dołhota - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabela = Dataja + 표위치 + 번호 * 32;
            int 종류 = čisło(Tabela);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int Pozicija = čisło(Tabela + 4), Adresa = čisło(Tabela + 8), 파일크기 = čisło(Tabela + 16), 기억크기 = čisło(Tabela + 20);
            int 정렬 = čisło(Tabela + 28);
            if (Adresa < 사용자시작 || Adresa >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Adresa
                || 파일크기 < 0 || 파일크기 > 기억크기 || Pozicija < 0 || (파일크기 > 0 && Pozicija > dołhota - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Adresa - Pozicija) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Dataja + 표위치 + 앞 * 32;
                if (čisło(이전) == 1 && 기억크기 > 0 && čisło(이전 + 20) > 0
                    && Adresa < čisło(이전 + 8) + čisło(이전 + 20) && čisło(이전 + 8) < Adresa + 기억크기) return -8;
            }
            if ((čisło(Tabela + 24) & 1) != 0 && 진입 >= Adresa && 진입 - Adresa < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Zapodaće, int 시작, int dołhota) {
        while (시작 < dołhota && Zapodaće[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < dołhota && Zapodaće[끝] != ' ') 끝++;
        int 항목 = Pytać(Zapodaće, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int Pozicija = čisło(항목 + 16), wulkosć_byte = čisło(항목 + 20);
        if (Pozicija < 8 + 묶음개수() * 24 || wulkosć_byte < 52 || Pozicija > grat.실행묶음크기() - wulkosć_byte) return -8;
        int Dataja = grat.실행묶음() + Pozicija;
        int 진입 = 검증(Dataja, wulkosć_byte);
        if (진입 < 0) return 진입;
        grat.사용자비우기();
        int 표위치 = čisło(Dataja + 28), 개수 = 짧은수(Dataja + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabela = Dataja + 표위치 + 번호 * 32;
            if (čisło(Tabela) != 1) continue;
            int 원본 = Dataja + čisło(Tabela + 4), 목적 = čisło(Tabela + 8), 파일크기 = čisło(Tabela + 16);
            for (int byteow = 0; byteow < 파일크기; byteow++) grat.기억쓰기(목적 + byteow, grat.기억읽기(원본 + byteow));
        }
        인수수 = 0;
        int Składować = 인수시작;
        while (끝 < dołhota) {
            while (끝 < dołhota && Zapodaće[끝] == ' ') 끝++;
            if (끝 == dołhota) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < dołhota && Zapodaće[끝] != ' ') 끝++;
            인수주소[인수수++] = Składować;
            수쓰기(Składować, 끝 - 시작);
            for (int Znamješko = 시작; Znamješko < 끝; Znamješko++) 수쓰기(Składować + 4 + (Znamješko - 시작) * 4, Zapodaće[Znamješko]);
            Składować += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int Wuslědk = grat.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return Wuslědk;
    }
}
