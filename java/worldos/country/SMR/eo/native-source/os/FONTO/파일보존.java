// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 검사합과 두 보존본을 사용하는 작은 전용 저장 형식. fsync/sync에서만 영구 반영한다. */
public final class 파일보존 {
    static int 현재보존본 = -1, 세대번호 = 0;
    static int[] 파일표 = new int[1024];
    static int 바이트해시(int Valoro, int datumo) { return (Valoro ^ datumo) * 16777619; }
    static void 자료비우기() {
        for (int indekso = 0; indekso < 512; indekso++) 저장장치접속.구역자료[indekso] = 0;
    }
    static int 표정수(int pozicio) {
        return 파일표[pozicio] | 파일표[pozicio + 1] << 8 | 파일표[pozicio + 2] << 16 | 파일표[pozicio + 3] << 24;
    }
    static void 표정수쓰기(int pozicio, int Valoro) {
        for (int indekso = 0; indekso < 4; indekso++) 파일표[pozicio + indekso] = (Valoro >>> (indekso * 8)) & 255;
    }
    static boolean 표검사() {
        for (int Dosiero = 0; Dosiero < 8; Dosiero++) {
            int longo = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) 주기억파일체계.Nomo[칸] = 파일표[Dosiero * 72 + 칸];
            while (longo < 64 && 주기억파일체계.Nomo[longo] != 0) longo++;
            if (longo == 0) continue;
            if (!주기억파일체계.이름검사(주기억파일체계.Nomo, longo)
                || 표정수(Dosiero * 72 + 64) < 0 || 표정수(Dosiero * 72 + 64) > 16384) return false;
            for (int 앞 = 0; 앞 < Dosiero; 앞++) {
                boolean 같음 = 파일표[앞 * 72 + longo] == 0;
                for (int 칸 = 0; 칸 < longo; 칸++) if (파일표[앞 * 72 + 칸] != 주기억파일체계.Nomo[칸]) 같음 = false;
                if (같음) return false;
            }
        }
        return true;
    }
    static int 보존본검사(int 보존본) {
        int 시작구역 = 1 + 보존본 * 259;
        if (저장장치접속.Lego(시작구역) < 0 || 저장장치접속.정수읽기(0) != 0x4a4b534e) return -1;
        int 세대 = 저장장치접속.정수읽기(4), kontrolsumo = 저장장치접속.정수읽기(8);
        if (세대 < 1 || 저장장치접속.정수읽기(12) != (세대 ^ kontrolsumo ^ 0x4a4b534e)) return -1;
        int 해시 = 0x811c9dc5;
        for (int 구역 = 0; 구역 < 258; 구역++) {
            if (저장장치접속.Lego(시작구역 + 1 + 구역) < 0) return -1;
            for (int 칸 = 0; 칸 < 512; 칸++) {
                int Valoro = 저장장치접속.구역자료[칸];
                해시 = 바이트해시(해시, Valoro);
                if (구역 < 2) 파일표[구역 * 512 + 칸] = Valoro;
            }
        }
        return 해시 == kontrolsumo && 표검사() ? 세대 : -1;
    }
    static int Ŝargo(int 보존본) {
        int 시작구역 = 1 + 보존본 * 259;
        for (int 구역 = 0; 구역 < 2; 구역++) {
            if (저장장치접속.Lego(시작구역 + 1 + 구역) < 0) return -5;
            for (int 칸 = 0; 칸 < 512; 칸++) 파일표[구역 * 512 + 칸] = 저장장치접속.구역자료[칸];
        }
        for (int Dosiero = 0; Dosiero < 8; Dosiero++) {
            for (int 칸 = 0; 칸 < 64; 칸++) 주기억파일체계.이름들[Dosiero * 64 + 칸] = 파일표[Dosiero * 72 + 칸];
            주기억파일체계.크기들[Dosiero] = 파일표[Dosiero * 72] == 0 ? 0 : 표정수(Dosiero * 72 + 64);
            주기억파일체계.허가들[Dosiero] = 표정수(Dosiero * 72 + 68) & 511;
            for (int 구역 = 0; 구역 < 32; 구역++) {
                if (저장장치접속.Lego(시작구역 + 3 + Dosiero * 32 + 구역) < 0) return -5;
                int adreso = aparato.파일기억() + Dosiero * 16384 + 구역 * 512;
                for (int 칸 = 0; 칸 < 512; 칸++) aparato.기억쓰기(adreso + 칸, 저장장치접속.구역자료[칸]);
            }
        }
        return 0;
    }
    static void 준비() {
        if (저장장치접속.Lego(0) < 0 || 저장장치접속.정수읽기(0) != 0x54534b4a
            || 저장장치접속.정수읽기(4) != 0x3145524f || 저장장치접속.정수읽기(8) != 2048
            || 저장장치접속.정수읽기(12) != 0x3153464a) {
            문자단말.Skribo("STORE RAM only (no JKSTORE1 disk)\n"); return;
        }
        저장장치접속.사용가능 = true;
        int unua = 보존본검사(0), dua = 보존본검사(1);
        if (unua < 0 && dua < 0) { 문자단말.Skribo("STORE ready; no valid snapshot\n"); return; }
        현재보존본 = unua >= dua ? 0 : 1; 세대번호 = unua >= dua ? unua : dua;
        if (Ŝargo(현재보존본) < 0) {
            문자단말.Skribo("STORE read failed; halted to preserve files\n"); aparato.정지();
        }
        문자단말.Skribo("STORE restored generation "); 문자단말.수쓰기(세대번호); 문자단말.문자(10);
    }
    static int Sinkronigi() {
        if (!저장장치접속.사용가능) return -19;
        if (세대번호 == 2147483647) return -75;
        int Antaŭen = 현재보존본 == 0 ? 1 : 0, 시작구역 = 1 + Antaŭen * 259;
        // 새 본문보다 먼저 이전 commit을 무효화하고 aparato 캐시를 비운다.
        자료비우기();
        if (저장장치접속.Skribo(시작구역) < 0 || 저장장치접속.밀어쓰기() < 0) return -5;
        for (int 칸 = 0; 칸 < 1024; 칸++) 파일표[칸] = 0;
        for (int Dosiero = 0; Dosiero < 8; Dosiero++) if (주기억파일체계.이름들[Dosiero * 64] != 0) {
            for (int 칸 = 0; 칸 < 64; 칸++) 파일표[Dosiero * 72 + 칸] = 주기억파일체계.이름들[Dosiero * 64 + 칸];
            표정수쓰기(Dosiero * 72 + 64, 주기억파일체계.크기들[Dosiero]);
            표정수쓰기(Dosiero * 72 + 68, 주기억파일체계.허가들[Dosiero]);
        }
        int 해시 = 0x811c9dc5;
        for (int 구역 = 0; 구역 < 258; 구역++) {
            for (int 칸 = 0; 칸 < 512; 칸++) {
                int Valoro = 0;
                if (구역 < 2) Valoro = 파일표[구역 * 512 + 칸];
                else {
                    int Dosiero = (구역 - 2) / 32, pozicio = (구역 - 2) % 32 * 512 + 칸;
                    if (파일표[Dosiero * 72] != 0 && pozicio < 주기억파일체계.크기들[Dosiero])
                        Valoro = aparato.기억읽기(aparato.파일기억() + Dosiero * 16384 + pozicio);
                }
                저장장치접속.구역자료[칸] = Valoro; 해시 = 바이트해시(해시, Valoro);
            }
            if (저장장치접속.Skribo(시작구역 + 1 + 구역) < 0) return -5;
        }
        if (저장장치접속.밀어쓰기() < 0) return -5;
        자료비우기(); 저장장치접속.정수쓰기(0, 0x4a4b534e);
        저장장치접속.정수쓰기(4, 세대번호 + 1); 저장장치접속.정수쓰기(8, 해시);
        저장장치접속.정수쓰기(12, (세대번호 + 1) ^ 해시 ^ 0x4a4b534e);
        if (저장장치접속.Skribo(시작구역) < 0 || 저장장치접속.밀어쓰기() < 0) return -5;
        현재보존본 = Antaŭen; 세대번호++;
        return 0;
    }
}
