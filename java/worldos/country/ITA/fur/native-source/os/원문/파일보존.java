// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 검사합과 두 보존본을 사용하는 작은 전용 저장 형식. fsync/sync에서만 영구 반영한다. */
public final class 파일보존 {
    static int 현재보존본 = -1, 세대번호 = 0;
    static int[] 파일표 = new int[1024];
    static int 바이트해시(int Valôr, int 자료) { return (Valôr ^ 자료) * 16777619; }
    static void 자료비우기() {
        for (int 번호 = 0; 번호 < 512; 번호++) 저장장치접속.구역자료[번호] = 0;
    }
    static int 표정수(int Posizion) {
        return 파일표[Posizion] | 파일표[Posizion + 1] << 8 | 파일표[Posizion + 2] << 16 | 파일표[Posizion + 3] << 24;
    }
    static void 표정수쓰기(int Posizion, int Valôr) {
        for (int 번호 = 0; 번호 < 4; 번호++) 파일표[Posizion + 번호] = (Valôr >>> (번호 * 8)) & 255;
    }
    static boolean 표검사() {
        for (int Figure = 0; Figure < 8; Figure++) {
            int 길이 = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) 주기억파일체계.Nom[칸] = 파일표[Figure * 72 + 칸];
            while (길이 < 64 && 주기억파일체계.Nom[길이] != 0) 길이++;
            if (길이 == 0) continue;
            if (!주기억파일체계.이름검사(주기억파일체계.Nom, 길이)
                || 표정수(Figure * 72 + 64) < 0 || 표정수(Figure * 72 + 64) > 16384) return false;
            for (int 앞 = 0; 앞 < Figure; 앞++) {
                boolean 같음 = 파일표[앞 * 72 + 길이] == 0;
                for (int 칸 = 0; 칸 < 길이; 칸++) if (파일표[앞 * 72 + 칸] != 주기억파일체계.Nom[칸]) 같음 = false;
                if (같음) return false;
            }
        }
        return true;
    }
    static int 보존본검사(int 보존본) {
        int 시작구역 = 1 + 보존본 * 259;
        if (저장장치접속.Lei(시작구역) < 0 || 저장장치접속.정수읽기(0) != 0x4a4b534e) return -1;
        int 세대 = 저장장치접속.정수읽기(4), 검사합 = 저장장치접속.정수읽기(8);
        if (세대 < 1 || 저장장치접속.정수읽기(12) != (세대 ^ 검사합 ^ 0x4a4b534e)) return -1;
        int 해시 = 0x811c9dc5;
        for (int 구역 = 0; 구역 < 258; 구역++) {
            if (저장장치접속.Lei(시작구역 + 1 + 구역) < 0) return -1;
            for (int 칸 = 0; 칸 < 512; 칸++) {
                int Valôr = 저장장치접속.구역자료[칸];
                해시 = 바이트해시(해시, Valôr);
                if (구역 < 2) 파일표[구역 * 512 + 칸] = Valôr;
            }
        }
        return 해시 == 검사합 && 표검사() ? 세대 : -1;
    }
    static int 불러오기(int 보존본) {
        int 시작구역 = 1 + 보존본 * 259;
        for (int 구역 = 0; 구역 < 2; 구역++) {
            if (저장장치접속.Lei(시작구역 + 1 + 구역) < 0) return -5;
            for (int 칸 = 0; 칸 < 512; 칸++) 파일표[구역 * 512 + 칸] = 저장장치접속.구역자료[칸];
        }
        for (int Figure = 0; Figure < 8; Figure++) {
            for (int 칸 = 0; 칸 < 64; 칸++) 주기억파일체계.이름들[Figure * 64 + 칸] = 파일표[Figure * 72 + 칸];
            주기억파일체계.크기들[Figure] = 파일표[Figure * 72] == 0 ? 0 : 표정수(Figure * 72 + 64);
            주기억파일체계.허가들[Figure] = 표정수(Figure * 72 + 68) & 511;
            for (int 구역 = 0; 구역 < 32; 구역++) {
                if (저장장치접속.Lei(시작구역 + 3 + Figure * 32 + 구역) < 0) return -5;
                int 주소 = Dispositîf.파일기억() + Figure * 16384 + 구역 * 512;
                for (int 칸 = 0; 칸 < 512; 칸++) Dispositîf.기억쓰기(주소 + 칸, 저장장치접속.구역자료[칸]);
            }
        }
        return 0;
    }
    static void 준비() {
        if (저장장치접속.Lei(0) < 0 || 저장장치접속.정수읽기(0) != 0x54534b4a
            || 저장장치접속.정수읽기(4) != 0x3145524f || 저장장치접속.정수읽기(8) != 2048
            || 저장장치접속.정수읽기(12) != 0x3153464a) {
            문자단말.Scrivi("STORE RAM only (no JKSTORE1 disk)\n"); return;
        }
        저장장치접속.사용가능 = true;
        int prin = 보존본검사(0), 둘째 = 보존본검사(1);
        if (prin < 0 && 둘째 < 0) { 문자단말.Scrivi("STORE ready; no valid snapshot\n"); return; }
        현재보존본 = prin >= 둘째 ? 0 : 1; 세대번호 = prin >= 둘째 ? prin : 둘째;
        if (불러오기(현재보존본) < 0) {
            문자단말.Scrivi("STORE read failed; halted to preserve files\n"); Dispositîf.정지();
        }
        문자단말.Scrivi("STORE restored generation "); 문자단말.수쓰기(세대번호); 문자단말.문자(10);
    }
    static int Sincronize() {
        if (!저장장치접속.사용가능) return -19;
        if (세대번호 == 2147483647) return -75;
        int 다음 = 현재보존본 == 0 ? 1 : 0, 시작구역 = 1 + 다음 * 259;
        // 새 본문보다 먼저 이전 commit을 무효화하고 Dispositîf 캐시를 비운다.
        자료비우기();
        if (저장장치접속.Scrivi(시작구역) < 0 || 저장장치접속.밀어쓰기() < 0) return -5;
        for (int 칸 = 0; 칸 < 1024; 칸++) 파일표[칸] = 0;
        for (int Figure = 0; Figure < 8; Figure++) if (주기억파일체계.이름들[Figure * 64] != 0) {
            for (int 칸 = 0; 칸 < 64; 칸++) 파일표[Figure * 72 + 칸] = 주기억파일체계.이름들[Figure * 64 + 칸];
            표정수쓰기(Figure * 72 + 64, 주기억파일체계.크기들[Figure]);
            표정수쓰기(Figure * 72 + 68, 주기억파일체계.허가들[Figure]);
        }
        int 해시 = 0x811c9dc5;
        for (int 구역 = 0; 구역 < 258; 구역++) {
            for (int 칸 = 0; 칸 < 512; 칸++) {
                int Valôr = 0;
                if (구역 < 2) Valôr = 파일표[구역 * 512 + 칸];
                else {
                    int Figure = (구역 - 2) / 32, Posizion = (구역 - 2) % 32 * 512 + 칸;
                    if (파일표[Figure * 72] != 0 && Posizion < 주기억파일체계.크기들[Figure])
                        Valôr = Dispositîf.기억읽기(Dispositîf.파일기억() + Figure * 16384 + Posizion);
                }
                저장장치접속.구역자료[칸] = Valôr; 해시 = 바이트해시(해시, Valôr);
            }
            if (저장장치접속.Scrivi(시작구역 + 1 + 구역) < 0) return -5;
        }
        if (저장장치접속.밀어쓰기() < 0) return -5;
        자료비우기(); 저장장치접속.정수쓰기(0, 0x4a4b534e);
        저장장치접속.정수쓰기(4, 세대번호 + 1); 저장장치접속.정수쓰기(8, 해시);
        저장장치접속.정수쓰기(12, (세대번호 + 1) ^ 해시 ^ 0x4a4b534e);
        if (저장장치접속.Scrivi(시작구역) < 0 || 저장장치접속.밀어쓰기() < 0) return -5;
        현재보존본 = 다음; 세대번호++;
        return 0;
    }
}
