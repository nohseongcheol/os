// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Lego 전용 실행 묶음의 ELF32 검증, Argumentoj 전달, 한 번에 한 Uzanto 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int adreso, int longo) {
        return adreso >= 사용자시작 && adreso < 사용자끝 && longo >= 0 && longo <= 사용자끝 - adreso;
    }

    static int nombro(int adreso) { return 기억공간.정수읽기(adreso); }
    static int 짧은수(int adreso) { return aparato.기억읽기(adreso) | aparato.기억읽기(adreso + 1) << 8; }
    static void 수쓰기(int adreso, int Valoro) {
        for (int indekso = 0; indekso < 4; indekso++) aparato.기억쓰기(adreso + indekso, Valoro >>> (indekso * 8));
    }

    static int 묶음개수() {
        int adreso = aparato.실행묶음();
        int Amplekso = aparato.실행묶음크기();
        if (Amplekso < 8 || nombro(adreso) != 0x50414b4a) return 0;
        int 개수 = nombro(adreso + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Amplekso - 8) / 24 ? 개수 : 0;
    }

    static void listo() {
        for (int indekso = 0; indekso < 묶음개수(); indekso++) {
            int 항목 = aparato.실행묶음() + 8 + indekso * 24;
            for (int signo = 0; signo < 16 && aparato.기억읽기(항목 + signo) != 0; signo++)
                문자단말.문자(aparato.기억읽기(항목 + signo));
            문자단말.Skribo("\n");
        }
    }

    static int 찾기(int[] Enigo, int Ruli, int longo) {
        if (longo <= 0 || longo >= 16) return 0;
        for (int indekso = 0; indekso < 묶음개수(); indekso++) {
            int 항목 = aparato.실행묶음() + 8 + indekso * 24;
            boolean 같음 = aparato.기억읽기(항목 + longo) == 0;
            for (int signo = 0; signo < longo; signo++)
                if (Enigo[Ruli + signo] != aparato.기억읽기(항목 + signo)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Dosiero, int longo) {
        if (longo < 52 || nombro(Dosiero) != 0x464c457f || aparato.기억읽기(Dosiero + 4) != 1
            || aparato.기억읽기(Dosiero + 5) != 1 || aparato.기억읽기(Dosiero + 6) != 1
            || 짧은수(Dosiero + 16) != 2 || 짧은수(Dosiero + 18) != 3 || nombro(Dosiero + 20) != 1
            || 짧은수(Dosiero + 40) != 52 || 짧은수(Dosiero + 42) != 32) return -8;
        int 진입 = nombro(Dosiero + 24);
        int 표위치 = nombro(Dosiero + 28);
        int 개수 = 짧은수(Dosiero + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > longo - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int indekso = 0; indekso < 개수; indekso++) {
            int Tabelo = Dosiero + 표위치 + indekso * 32;
            int 종류 = nombro(Tabelo);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 Konekti/해석기 미지원
            if (종류 != 1) continue;
            int pozicio = nombro(Tabelo + 4), adreso = nombro(Tabelo + 8), 파일크기 = nombro(Tabelo + 16), 기억크기 = nombro(Tabelo + 20);
            int 정렬 = nombro(Tabelo + 28);
            if (adreso < 사용자시작 || adreso >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - adreso
                || 파일크기 < 0 || 파일크기 > 기억크기 || pozicio < 0 || (파일크기 > 0 && pozicio > longo - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((adreso - pozicio) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < indekso; 앞++) {
                int 이전 = Dosiero + 표위치 + 앞 * 32;
                if (nombro(이전) == 1 && 기억크기 > 0 && nombro(이전 + 20) > 0
                    && adreso < nombro(이전 + 8) + nombro(이전 + 20) && nombro(이전 + 8) < adreso + 기억크기) return -8;
            }
            if ((nombro(Tabelo + 24) & 1) != 0 && 진입 >= adreso && 진입 - adreso < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Enigo, int Ruli, int longo) {
        while (Ruli < longo && Enigo[Ruli] == ' ') Ruli++;
        int 끝 = Ruli;
        while (끝 < longo && Enigo[끝] != ' ') 끝++;
        int 항목 = 찾기(Enigo, Ruli, 끝 - Ruli);
        if (항목 == 0) return -2;
        int pozicio = nombro(항목 + 16), Amplekso = nombro(항목 + 20);
        if (pozicio < 8 + 묶음개수() * 24 || Amplekso < 52 || pozicio > aparato.실행묶음크기() - Amplekso) return -8;
        int Dosiero = aparato.실행묶음() + pozicio;
        int 진입 = 검증(Dosiero, Amplekso);
        if (진입 < 0) return 진입;
        aparato.사용자비우기();
        int 표위치 = nombro(Dosiero + 28), 개수 = 짧은수(Dosiero + 44);
        for (int indekso = 0; indekso < 개수; indekso++) {
            int Tabelo = Dosiero + 표위치 + indekso * 32;
            if (nombro(Tabelo) != 1) continue;
            int 원본 = Dosiero + nombro(Tabelo + 4), 목적 = nombro(Tabelo + 8), 파일크기 = nombro(Tabelo + 16);
            for (int bitoko = 0; bitoko < 파일크기; bitoko++) aparato.기억쓰기(목적 + bitoko, aparato.기억읽기(원본 + bitoko));
        }
        인수수 = 0;
        int 저장 = 인수시작;
        while (끝 < longo) {
            while (끝 < longo && Enigo[끝] == ' ') 끝++;
            if (끝 == longo) break;
            if (인수수 == 인수주소.length) return -22;
            Ruli = 끝;
            while (끝 < longo && Enigo[끝] != ' ') 끝++;
            인수주소[인수수++] = 저장;
            수쓰기(저장, 끝 - Ruli);
            for (int signo = Ruli; signo < 끝; signo++) 수쓰기(저장 + 4 + (signo - Ruli) * 4, Enigo[signo]);
            저장 += 4 + (끝 - Ruli) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int rezulto = aparato.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return rezulto;
    }
}
