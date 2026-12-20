// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 검사합과 두 보존본을 사용하는 작은 전용 Składowaś 형식. fsync/sync에서만 영구 반영한다. */
public final class 파일보존 {
    static int 현재보존본 = -1, 세대번호 = 0;
    static int[] 파일표 = new int[1024];
    static int 바이트해시(int Gódnota, int 자료) { return (Gódnota ^ 자료) * 16777619; }
    static void 자료비우기() {
        for (int 번호 = 0; 번호 < 512; 번호++) 저장장치접속.구역자료[번호] = 0;
    }
    static int 표정수(int Pozicija) {
        return 파일표[Pozicija] | 파일표[Pozicija + 1] << 8 | 파일표[Pozicija + 2] << 16 | 파일표[Pozicija + 3] << 24;
    }
    static void 표정수쓰기(int Pozicija, int Gódnota) {
        for (int 번호 = 0; 번호 < 4; 번호++) 파일표[Pozicija + 번호] = (Gódnota >>> (번호 * 8)) & 255;
    }
    static boolean 표검사() {
        for (int Dataja = 0; Dataja < 8; Dataja++) {
            int dłujkosć = 0;
            for (int 칸 = 0; 칸 < 64; 칸++) 주기억파일체계.mě[칸] = 파일표[Dataja * 72 + 칸];
            while (dłujkosć < 64 && 주기억파일체계.mě[dłujkosć] != 0) dłujkosć++;
            if (dłujkosć == 0) continue;
            if (!주기억파일체계.이름검사(주기억파일체계.mě, dłujkosć)
                || 표정수(Dataja * 72 + 64) < 0 || 표정수(Dataja * 72 + 64) > 16384) return false;
            for (int 앞 = 0; 앞 < Dataja; 앞++) {
                boolean 같음 = 파일표[앞 * 72 + dłujkosć] == 0;
                for (int 칸 = 0; 칸 < dłujkosć; 칸++) if (파일표[앞 * 72 + 칸] != 주기억파일체계.mě[칸]) 같음 = false;
                if (같음) return false;
            }
        }
        return true;
    }
    static int 보존본검사(int 보존본) {
        int 시작구역 = 1 + 보존본 * 259;
        if (저장장치접속.읽기(시작구역) < 0 || 저장장치접속.정수읽기(0) != 0x4a4b534e) return -1;
        int 세대 = 저장장치접속.정수읽기(4), 검사합 = 저장장치접속.정수읽기(8);
        if (세대 < 1 || 저장장치접속.정수읽기(12) != (세대 ^ 검사합 ^ 0x4a4b534e)) return -1;
        int 해시 = 0x811c9dc5;
        for (int 구역 = 0; 구역 < 258; 구역++) {
            if (저장장치접속.읽기(시작구역 + 1 + 구역) < 0) return -1;
            for (int 칸 = 0; 칸 < 512; 칸++) {
                int Gódnota = 저장장치접속.구역자료[칸];
                해시 = 바이트해시(해시, Gódnota);
                if (구역 < 2) 파일표[구역 * 512 + 칸] = Gódnota;
            }
        }
        return 해시 == 검사합 && 표검사() ? 세대 : -1;
    }
    static int 불러오기(int 보존본) {
        int 시작구역 = 1 + 보존본 * 259;
        for (int 구역 = 0; 구역 < 2; 구역++) {
            if (저장장치접속.읽기(시작구역 + 1 + 구역) < 0) return -5;
            for (int 칸 = 0; 칸 < 512; 칸++) 파일표[구역 * 512 + 칸] = 저장장치접속.구역자료[칸];
        }
        for (int Dataja = 0; Dataja < 8; Dataja++) {
            for (int 칸 = 0; 칸 < 64; 칸++) 주기억파일체계.이름들[Dataja * 64 + 칸] = 파일표[Dataja * 72 + 칸];
            주기억파일체계.크기들[Dataja] = 파일표[Dataja * 72] == 0 ? 0 : 표정수(Dataja * 72 + 64);
            주기억파일체계.허가들[Dataja] = 표정수(Dataja * 72 + 68) & 511;
            for (int 구역 = 0; 구역 < 32; 구역++) {
                if (저장장치접속.읽기(시작구역 + 3 + Dataja * 32 + 구역) < 0) return -5;
                int Adresa = rěd.파일기억() + Dataja * 16384 + 구역 * 512;
                for (int 칸 = 0; 칸 < 512; 칸++) rěd.기억쓰기(Adresa + 칸, 저장장치접속.구역자료[칸]);
            }
        }
        return 0;
    }
    static void 준비() {
        if (저장장치접속.읽기(0) < 0 || 저장장치접속.정수읽기(0) != 0x54534b4a
            || 저장장치접속.정수읽기(4) != 0x3145524f || 저장장치접속.정수읽기(8) != 2048
            || 저장장치접속.정수읽기(12) != 0x3153464a) {
            문자단말.쓰기("STORE RAM only (no JKSTORE1 disk)\n"); return;
        }
        저장장치접속.사용가능 = true;
        int prědny = 보존본검사(0), drugi = 보존본검사(1);
        if (prědny < 0 && drugi < 0) { 문자단말.쓰기("STORE ready; no valid snapshot\n"); return; }
        현재보존본 = prědny >= drugi ? 0 : 1; 세대번호 = prědny >= drugi ? prědny : drugi;
        if (불러오기(현재보존본) < 0) {
            문자단말.쓰기("STORE read failed; halted to preserve files\n"); rěd.정지();
        }
        문자단말.쓰기("STORE restored generation "); 문자단말.수쓰기(세대번호); 문자단말.문자(10);
    }
    static int Synchronizěrowaś() {
        if (!저장장치접속.사용가능) return -19;
        if (세대번호 == 2147483647) return -75;
        int 다음 = 현재보존본 == 0 ? 1 : 0, 시작구역 = 1 + 다음 * 259;
        // 새 본문보다 먼저 이전 commit을 무효화하고 rěd 캐시를 비운다.
        자료비우기();
        if (저장장치접속.쓰기(시작구역) < 0 || 저장장치접속.밀어쓰기() < 0) return -5;
        for (int 칸 = 0; 칸 < 1024; 칸++) 파일표[칸] = 0;
        for (int Dataja = 0; Dataja < 8; Dataja++) if (주기억파일체계.이름들[Dataja * 64] != 0) {
            for (int 칸 = 0; 칸 < 64; 칸++) 파일표[Dataja * 72 + 칸] = 주기억파일체계.이름들[Dataja * 64 + 칸];
            표정수쓰기(Dataja * 72 + 64, 주기억파일체계.크기들[Dataja]);
            표정수쓰기(Dataja * 72 + 68, 주기억파일체계.허가들[Dataja]);
        }
        int 해시 = 0x811c9dc5;
        for (int 구역 = 0; 구역 < 258; 구역++) {
            for (int 칸 = 0; 칸 < 512; 칸++) {
                int Gódnota = 0;
                if (구역 < 2) Gódnota = 파일표[구역 * 512 + 칸];
                else {
                    int Dataja = (구역 - 2) / 32, Pozicija = (구역 - 2) % 32 * 512 + 칸;
                    if (파일표[Dataja * 72] != 0 && Pozicija < 주기억파일체계.크기들[Dataja])
                        Gódnota = rěd.기억읽기(rěd.파일기억() + Dataja * 16384 + Pozicija);
                }
                저장장치접속.구역자료[칸] = Gódnota; 해시 = 바이트해시(해시, Gódnota);
            }
            if (저장장치접속.쓰기(시작구역 + 1 + 구역) < 0) return -5;
        }
        if (저장장치접속.밀어쓰기() < 0) return -5;
        자료비우기(); 저장장치접속.정수쓰기(0, 0x4a4b534e);
        저장장치접속.정수쓰기(4, 세대번호 + 1); 저장장치접속.정수쓰기(8, 해시);
        저장장치접속.정수쓰기(12, (세대번호 + 1) ^ 해시 ^ 0x4a4b534e);
        if (저장장치접속.쓰기(시작구역) < 0 || 저장장치접속.밀어쓰기() < 0) return -5;
        현재보존본 = 다음; 세대번호++;
        return 0;
    }
}
