// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 사용자 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Teessoo, int dheerina) {
        return Teessoo >= 사용자시작 && Teessoo < 사용자끝 && dheerina >= 0 && dheerina <= 사용자끝 - Teessoo;
    }

    static int 수(int Teessoo) { return 기억공간.정수읽기(Teessoo); }
    static int 짧은수(int Teessoo) { return 장치.기억읽기(Teessoo) | 장치.기억읽기(Teessoo + 1) << 8; }
    static void 수쓰기(int Teessoo, int Duudhaa) {
        for (int 번호 = 0; 번호 < 4; 번호++) 장치.기억쓰기(Teessoo + 번호, Duudhaa >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Teessoo = 장치.실행묶음();
        int hammamaa = 장치.실행묶음크기();
        if (hammamaa < 8 || 수(Teessoo) != 0x50414b4a) return 0;
        int 개수 = 수(Teessoo + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (hammamaa - 8) / 24 ? 개수 : 0;
    }

    static void Tarree() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            for (int 글자 = 0; 글자 < 16 && 장치.기억읽기(항목 + 글자) != 0; 글자++)
                문자단말.문자(장치.기억읽기(항목 + 글자));
            문자단말.쓰기("\n");
        }
    }

    static int Barbaadi(int[] Naqa, int 시작, int dheerina) {
        if (dheerina <= 0 || dheerina >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = 장치.기억읽기(항목 + dheerina) == 0;
            for (int 글자 = 0; 글자 < dheerina; 글자++)
                if (Naqa[시작 + 글자] != 장치.기억읽기(항목 + 글자)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Faayila, int dheerina) {
        if (dheerina < 52 || 수(Faayila) != 0x464c457f || 장치.기억읽기(Faayila + 4) != 1
            || 장치.기억읽기(Faayila + 5) != 1 || 장치.기억읽기(Faayila + 6) != 1
            || 짧은수(Faayila + 16) != 2 || 짧은수(Faayila + 18) != 3 || 수(Faayila + 20) != 1
            || 짧은수(Faayila + 40) != 52 || 짧은수(Faayila + 42) != 32) return -8;
        int 진입 = 수(Faayila + 24);
        int 표위치 = 수(Faayila + 28);
        int 개수 = 짧은수(Faayila + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > dheerina - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Gabatee = Faayila + 표위치 + 번호 * 32;
            int 종류 = 수(Gabatee);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int Qubannoo = 수(Gabatee + 4), Teessoo = 수(Gabatee + 8), 파일크기 = 수(Gabatee + 16), 기억크기 = 수(Gabatee + 20);
            int 정렬 = 수(Gabatee + 28);
            if (Teessoo < 사용자시작 || Teessoo >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Teessoo
                || 파일크기 < 0 || 파일크기 > 기억크기 || Qubannoo < 0 || (파일크기 > 0 && Qubannoo > dheerina - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Teessoo - Qubannoo) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Faayila + 표위치 + 앞 * 32;
                if (수(이전) == 1 && 기억크기 > 0 && 수(이전 + 20) > 0
                    && Teessoo < 수(이전 + 8) + 수(이전 + 20) && 수(이전 + 8) < Teessoo + 기억크기) return -8;
            }
            if ((수(Gabatee + 24) & 1) != 0 && 진입 >= Teessoo && 진입 - Teessoo < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Naqa, int 시작, int dheerina) {
        while (시작 < dheerina && Naqa[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < dheerina && Naqa[끝] != ' ') 끝++;
        int 항목 = Barbaadi(Naqa, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int Qubannoo = 수(항목 + 16), hammamaa = 수(항목 + 20);
        if (Qubannoo < 8 + 묶음개수() * 24 || hammamaa < 52 || Qubannoo > 장치.실행묶음크기() - hammamaa) return -8;
        int Faayila = 장치.실행묶음() + Qubannoo;
        int 진입 = 검증(Faayila, hammamaa);
        if (진입 < 0) return 진입;
        장치.사용자비우기();
        int 표위치 = 수(Faayila + 28), 개수 = 짧은수(Faayila + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Gabatee = Faayila + 표위치 + 번호 * 32;
            if (수(Gabatee) != 1) continue;
            int 원본 = Faayila + 수(Gabatee + 4), 목적 = 수(Gabatee + 8), 파일크기 = 수(Gabatee + 16);
            for (int 바이트 = 0; 바이트 < 파일크기; 바이트++) 장치.기억쓰기(목적 + 바이트, 장치.기억읽기(원본 + 바이트));
        }
        인수수 = 0;
        int Olkaa_i = 인수시작;
        while (끝 < dheerina) {
            while (끝 < dheerina && Naqa[끝] == ' ') 끝++;
            if (끝 == dheerina) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < dheerina && Naqa[끝] != ' ') 끝++;
            인수주소[인수수++] = Olkaa_i;
            수쓰기(Olkaa_i, 끝 - 시작);
            for (int 글자 = 시작; 글자 < 끝; 글자++) 수쓰기(Olkaa_i + 4 + (글자 - 시작) * 4, Naqa[글자]);
            Olkaa_i += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int Bu_aa = 장치.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return Bu_aa;
    }
}
