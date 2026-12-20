// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 Horonsiraancho 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int Teesso, int Seendille) {
        return Teesso >= 사용자시작 && Teesso < 사용자끝 && Seendille >= 0 && Seendille <= 사용자끝 - Teesso;
    }

    static int 수(int Teesso) { return 기억공간.정수읽기(Teesso); }
    static int 짧은수(int Teesso) { return 장치.기억읽기(Teesso) | 장치.기억읽기(Teesso + 1) << 8; }
    static void 수쓰기(int Teesso, int Hornyo) {
        for (int 번호 = 0; 번호 < 4; 번호++) 장치.기억쓰기(Teesso + 번호, Hornyo >>> (번호 * 8));
    }

    static int 묶음개수() {
        int Teesso = 장치.실행묶음();
        int Bikka = 장치.실행묶음크기();
        if (Bikka < 8 || 수(Teesso) != 0x50414b4a) return 0;
        int 개수 = 수(Teesso + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Bikka - 8) / 24 ? 개수 : 0;
    }

    static void Dirto() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            for (int 글자 = 0; 글자 < 16 && 장치.기억읽기(항목 + 글자) != 0; 글자++)
                문자단말.문자(장치.기억읽기(항목 + 글자));
            문자단말.쓰기("\n");
        }
    }

    static int 찾기(int[] Eo, int 시작, int Seendille) {
        if (Seendille <= 0 || Seendille >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = 장치.기억읽기(항목 + Seendille) == 0;
            for (int 글자 = 0; 글자 < Seendille; 글자++)
                if (Eo[시작 + 글자] != 장치.기억읽기(항목 + 글자)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Fayle, int Seendille) {
        if (Seendille < 52 || 수(Fayle) != 0x464c457f || 장치.기억읽기(Fayle + 4) != 1
            || 장치.기억읽기(Fayle + 5) != 1 || 장치.기억읽기(Fayle + 6) != 1
            || 짧은수(Fayle + 16) != 2 || 짧은수(Fayle + 18) != 3 || 수(Fayle + 20) != 1
            || 짧은수(Fayle + 40) != 52 || 짧은수(Fayle + 42) != 32) return -8;
        int 진입 = 수(Fayle + 24);
        int 표위치 = 수(Fayle + 28);
        int 개수 = 짧은수(Fayle + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > Seendille - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Shae = Fayle + 표위치 + 번호 * 32;
            int 종류 = 수(Shae);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int Ofolla = 수(Shae + 4), Teesso = 수(Shae + 8), 파일크기 = 수(Shae + 16), 기억크기 = 수(Shae + 20);
            int 정렬 = 수(Shae + 28);
            if (Teesso < 사용자시작 || Teesso >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - Teesso
                || 파일크기 < 0 || 파일크기 > 기억크기 || Ofolla < 0 || (파일크기 > 0 && Ofolla > Seendille - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((Teesso - Ofolla) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Fayle + 표위치 + 앞 * 32;
                if (수(이전) == 1 && 기억크기 > 0 && 수(이전 + 20) > 0
                    && Teesso < 수(이전 + 8) + 수(이전 + 20) && 수(이전 + 8) < Teesso + 기억크기) return -8;
            }
            if ((수(Shae + 24) & 1) != 0 && 진입 >= Teesso && 진입 - Teesso < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] Eo, int 시작, int Seendille) {
        while (시작 < Seendille && Eo[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < Seendille && Eo[끝] != ' ') 끝++;
        int 항목 = 찾기(Eo, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int Ofolla = 수(항목 + 16), Bikka = 수(항목 + 20);
        if (Ofolla < 8 + 묶음개수() * 24 || Bikka < 52 || Ofolla > 장치.실행묶음크기() - Bikka) return -8;
        int Fayle = 장치.실행묶음() + Ofolla;
        int 진입 = 검증(Fayle, Bikka);
        if (진입 < 0) return 진입;
        장치.사용자비우기();
        int 표위치 = 수(Fayle + 28), 개수 = 짧은수(Fayle + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int Shae = Fayle + 표위치 + 번호 * 32;
            if (수(Shae) != 1) continue;
            int 원본 = Fayle + 수(Shae + 4), 목적 = 수(Shae + 8), 파일크기 = 수(Shae + 16);
            for (int 바이트 = 0; 바이트 < 파일크기; 바이트++) 장치.기억쓰기(목적 + 바이트, 장치.기억읽기(원본 + 바이트));
        }
        인수수 = 0;
        int 저장 = 인수시작;
        while (끝 < Seendille) {
            while (끝 < Seendille && Eo[끝] == ' ') 끝++;
            if (끝 == Seendille) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < Seendille && Eo[끝] != ' ') 끝++;
            인수주소[인수수++] = 저장;
            수쓰기(저장, 끝 - 시작);
            for (int 글자 = 시작; 글자 < 끝; 글자++) 수쓰기(저장 + 4 + (글자 - 시작) * 4, Eo[글자]);
            저장 += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int Guma = 장치.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return Guma;
    }
}
