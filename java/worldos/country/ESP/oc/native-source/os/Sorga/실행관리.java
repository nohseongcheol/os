// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Lectura 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 Utilizaire 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Adreça, int longor) {
        return Adreça >= 사용자시작 && Adreça < 사용자끝 && longor >= 0 && longor <= 사용자끝 - Adreça;
    }

    static int 수(int Adreça) { return 기억공간.정수읽기(Adreça); }
    static int 짧은수(int Adreça) { return Aparelh.기억읽기(Adreça) | Aparelh.기억읽기(Adreça + 1) << 8; }
    static void 수쓰기(int Adreça, int Valor) {
        for (int 번호 = 0; 번호 < 4; 번호++) Aparelh.기억쓰기(Adreça + 번호, Valor >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Adreça = Aparelh.실행묶음();
        int Talha = Aparelh.실행묶음크기();
        if (Talha < 8 || 수(Adreça) != 0x50414b4a) return 0;
        int 개수 = 수(Adreça + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Talha - 8) / 24 ? 개수 : 0;
    }

    static void Lista() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Aparelh.실행묶음() + 8 + 번호 * 24;
            for (int Caractèr = 0; Caractèr < 16 && Aparelh.기억읽기(항목 + Caractèr) != 0; Caractèr++)
                문자단말.문자(Aparelh.기억읽기(항목 + Caractèr));
            문자단말.Escritura("\n");
        }
    }

    static int 찾기(int[] Entrada, int Executar_2, int longor) {
        if (longor <= 0 || longor >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Aparelh.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = Aparelh.기억읽기(항목 + longor) == 0;
            for (int Caractèr = 0; Caractèr < longor; Caractèr++)
                if (Entrada[Executar_2 + Caractèr] != Aparelh.기억읽기(항목 + Caractèr)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Fichièr, int longor) {
        if (longor < 52 || 수(Fichièr) != 0x464c457f || Aparelh.기억읽기(Fichièr + 4) != 1
            || Aparelh.기억읽기(Fichièr + 5) != 1 || Aparelh.기억읽기(Fichièr + 6) != 1
            || 짧은수(Fichièr + 16) != 2 || 짧은수(Fichièr + 18) != 3 || 수(Fichièr + 20) != 1
            || 짧은수(Fichièr + 40) != 52 || 짧은수(Fichièr + 42) != 32) return -8;
        int 진입 = 수(Fichièr + 24);
        int 표위치 = 수(Fichièr + 28);
        int 개수 = 짧은수(Fichièr + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > longor - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tablèu = Fichièr + 표위치 + 번호 * 32;
            int 종류 = 수(Tablèu);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 Se_connectar/해석기 미지원
            if (종류 != 1) continue;
            int Posicion = 수(Tablèu + 4), Adreça = 수(Tablèu + 8), 파일크기 = 수(Tablèu + 16), 기억크기 = 수(Tablèu + 20);
            int 정렬 = 수(Tablèu + 28);
            if (Adreça < 사용자시작 || Adreça >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Adreça
                || 파일크기 < 0 || 파일크기 > 기억크기 || Posicion < 0 || (파일크기 > 0 && Posicion > longor - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Adreça - Posicion) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Fichièr + 표위치 + 앞 * 32;
                if (수(이전) == 1 && 기억크기 > 0 && 수(이전 + 20) > 0
                    && Adreça < 수(이전 + 8) + 수(이전 + 20) && 수(이전 + 8) < Adreça + 기억크기) return -8;
            }
            if ((수(Tablèu + 24) & 1) != 0 && 진입 >= Adreça && 진입 - Adreça < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Entrada, int Executar_2, int longor) {
        while (Executar_2 < longor && Entrada[Executar_2] == ' ') Executar_2++;
        int 끝 = Executar_2;
        while (끝 < longor && Entrada[끝] != ' ') 끝++;
        int 항목 = 찾기(Entrada, Executar_2, 끝 - Executar_2);
        if (항목 == 0) return -2;
        int Posicion = 수(항목 + 16), Talha = 수(항목 + 20);
        if (Posicion < 8 + 묶음개수() * 24 || Talha < 52 || Posicion > Aparelh.실행묶음크기() - Talha) return -8;
        int Fichièr = Aparelh.실행묶음() + Posicion;
        int 진입 = 검증(Fichièr, Talha);
        if (진입 < 0) return 진입;
        Aparelh.사용자비우기();
        int 표위치 = 수(Fichièr + 28), 개수 = 짧은수(Fichièr + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tablèu = Fichièr + 표위치 + 번호 * 32;
            if (수(Tablèu) != 1) continue;
            int 원본 = Fichièr + 수(Tablèu + 4), 목적 = 수(Tablèu + 8), 파일크기 = 수(Tablèu + 16);
            for (int octets = 0; octets < 파일크기; octets++) Aparelh.기억쓰기(목적 + octets, Aparelh.기억읽기(원본 + octets));
        }
        인수수 = 0;
        int Sauva = 인수시작;
        while (끝 < longor) {
            while (끝 < longor && Entrada[끝] == ' ') 끝++;
            if (끝 == longor) break;
            if (인수수 == 인수주소.length) return -22;
            Executar_2 = 끝;
            while (끝 < longor && Entrada[끝] != ' ') 끝++;
            인수주소[인수수++] = Sauva;
            수쓰기(Sauva, 끝 - Executar_2);
            for (int Caractèr = Executar_2; Caractèr < 끝; Caractèr++) 수쓰기(Sauva + 4 + (Caractèr - Executar_2) * 4, Entrada[Caractèr]);
            Sauva += 4 + (끝 - Executar_2) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int resultat = Aparelh.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return resultat;
    }
}
