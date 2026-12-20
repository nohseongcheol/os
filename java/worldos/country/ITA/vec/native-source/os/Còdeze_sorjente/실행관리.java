// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 Utente 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Indariso, int longhesa) {
        return Indariso >= 사용자시작 && Indariso < 사용자끝 && longhesa >= 0 && longhesa <= 사용자끝 - Indariso;
    }

    static int nùmaro(int Indariso) { return 기억공간.정수읽기(Indariso); }
    static int 짧은수(int Indariso) { return Dispozidivo.기억읽기(Indariso) | Dispozidivo.기억읽기(Indariso + 1) << 8; }
    static void 수쓰기(int Indariso, int Vałore) {
        for (int 번호 = 0; 번호 < 4; 번호++) Dispozidivo.기억쓰기(Indariso + 번호, Vałore >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Indariso = Dispozidivo.실행묶음();
        int Dimension_in_byte = Dispozidivo.실행묶음크기();
        if (Dimension_in_byte < 8 || nùmaro(Indariso) != 0x50414b4a) return 0;
        int 개수 = nùmaro(Indariso + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Dimension_in_byte - 8) / 24 ? 개수 : 0;
    }

    static void Łista() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Dispozidivo.실행묶음() + 8 + 번호 * 24;
            for (int 글자 = 0; 글자 < 16 && Dispozidivo.기억읽기(항목 + 글자) != 0; 글자++)
                문자단말.문자(Dispozidivo.기억읽기(항목 + 글자));
            문자단말.쓰기("\n");
        }
    }

    static int 찾기(int[] Dijitasion, int 시작, int longhesa) {
        if (longhesa <= 0 || longhesa >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = Dispozidivo.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = Dispozidivo.기억읽기(항목 + longhesa) == 0;
            for (int 글자 = 0; 글자 < longhesa; 글자++)
                if (Dijitasion[시작 + 글자] != Dispozidivo.기억읽기(항목 + 글자)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int File, int longhesa) {
        if (longhesa < 52 || nùmaro(File) != 0x464c457f || Dispozidivo.기억읽기(File + 4) != 1
            || Dispozidivo.기억읽기(File + 5) != 1 || Dispozidivo.기억읽기(File + 6) != 1
            || 짧은수(File + 16) != 2 || 짧은수(File + 18) != 3 || nùmaro(File + 20) != 1
            || 짧은수(File + 40) != 52 || 짧은수(File + 42) != 32) return -8;
        int 진입 = nùmaro(File + 24);
        int 표위치 = nùmaro(File + 28);
        int 개수 = 짧은수(File + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > longhesa - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabeła = File + 표위치 + 번호 * 32;
            int 종류 = nùmaro(Tabeła);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int posision = nùmaro(Tabeła + 4), Indariso = nùmaro(Tabeła + 8), 파일크기 = nùmaro(Tabeła + 16), 기억크기 = nùmaro(Tabeła + 20);
            int 정렬 = nùmaro(Tabeła + 28);
            if (Indariso < 사용자시작 || Indariso >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Indariso
                || 파일크기 < 0 || 파일크기 > 기억크기 || posision < 0 || (파일크기 > 0 && posision > longhesa - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Indariso - posision) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = File + 표위치 + 앞 * 32;
                if (nùmaro(이전) == 1 && 기억크기 > 0 && nùmaro(이전 + 20) > 0
                    && Indariso < nùmaro(이전 + 8) + nùmaro(이전 + 20) && nùmaro(이전 + 8) < Indariso + 기억크기) return -8;
            }
            if ((nùmaro(Tabeła + 24) & 1) != 0 && 진입 >= Indariso && 진입 - Indariso < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Dijitasion, int 시작, int longhesa) {
        while (시작 < longhesa && Dijitasion[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < longhesa && Dijitasion[끝] != ' ') 끝++;
        int 항목 = 찾기(Dijitasion, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int posision = nùmaro(항목 + 16), Dimension_in_byte = nùmaro(항목 + 20);
        if (posision < 8 + 묶음개수() * 24 || Dimension_in_byte < 52 || posision > Dispozidivo.실행묶음크기() - Dimension_in_byte) return -8;
        int File = Dispozidivo.실행묶음() + posision;
        int 진입 = 검증(File, Dimension_in_byte);
        if (진입 < 0) return 진입;
        Dispozidivo.사용자비우기();
        int 표위치 = nùmaro(File + 28), 개수 = 짧은수(File + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Tabeła = File + 표위치 + 번호 * 32;
            if (nùmaro(Tabeła) != 1) continue;
            int 원본 = File + nùmaro(Tabeła + 4), 목적 = nùmaro(Tabeła + 8), 파일크기 = nùmaro(Tabeła + 16);
            for (int 바이트 = 0; 바이트 < 파일크기; 바이트++) Dispozidivo.기억쓰기(목적 + 바이트, Dispozidivo.기억읽기(원본 + 바이트));
        }
        인수수 = 0;
        int Salva = 인수시작;
        while (끝 < longhesa) {
            while (끝 < longhesa && Dijitasion[끝] == ' ') 끝++;
            if (끝 == longhesa) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < longhesa && Dijitasion[끝] != ' ') 끝++;
            인수주소[인수수++] = Salva;
            수쓰기(Salva, 끝 - 시작);
            for (int 글자 = 시작; 글자 < 끝; 글자++) 수쓰기(Salva + 4 + (글자 - 시작) * 4, Dijitasion[글자]);
            Salva += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int rexultà = Dispozidivo.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return rexultà;
    }
}
