// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, 인수 전달, 한 번에 한 사용자 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int 주소, int longitūdō) {
        return 주소 >= 사용자시작 && 주소 < 사용자끝 && longitūdō >= 0 && longitūdō <= 사용자끝 - 주소;
    }

    static int numerus(int 주소) { return 기억공간.정수읽기(주소); }
    static int 짧은수(int 주소) { return 장치.기억읽기(주소) | 장치.기억읽기(주소 + 1) << 8; }
    static void 수쓰기(int 주소, int 값) {
        for (int 번호 = 0; 번호 < 4; 번호++) 장치.기억쓰기(주소 + 번호, 값 >>> (번호 * 8));
    }

    static int 묶음개수() {
        int 주소 = 장치.실행묶음();
        int Magnitudo = 장치.실행묶음크기();
        if (Magnitudo < 8 || numerus(주소) != 0x50414b4a) return 0;
        int 개수 = numerus(주소 + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Magnitudo - 8) / 24 ? 개수 : 0;
    }

    static void repertorium() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            for (int 글자 = 0; 글자 < 16 && 장치.기억읽기(항목 + 글자) != 0; 글자++)
                문자단말.문자(장치.기억읽기(항목 + 글자));
            문자단말.쓰기("\n");
        }
    }

    static int 찾기(int[] 입력, int 시작, int longitūdō) {
        if (longitūdō <= 0 || longitūdō >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = 장치.기억읽기(항목 + longitūdō) == 0;
            for (int 글자 = 0; 글자 < longitūdō; 글자++)
                if (입력[시작 + 글자] != 장치.기억읽기(항목 + 글자)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int tabularium_informaticum, int longitūdō) {
        if (longitūdō < 52 || numerus(tabularium_informaticum) != 0x464c457f || 장치.기억읽기(tabularium_informaticum + 4) != 1
            || 장치.기억읽기(tabularium_informaticum + 5) != 1 || 장치.기억읽기(tabularium_informaticum + 6) != 1
            || 짧은수(tabularium_informaticum + 16) != 2 || 짧은수(tabularium_informaticum + 18) != 3 || numerus(tabularium_informaticum + 20) != 1
            || 짧은수(tabularium_informaticum + 40) != 52 || 짧은수(tabularium_informaticum + 42) != 32) return -8;
        int 진입 = numerus(tabularium_informaticum + 24);
        int 표위치 = numerus(tabularium_informaticum + 28);
        int 개수 = 짧은수(tabularium_informaticum + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > longitūdō - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int 표 = tabularium_informaticum + 표위치 + 번호 * 32;
            int 종류 = numerus(표);
            if (종류 == 2 || 종류 == 3) return -8; // 동적 연결/해석기 미지원
            if (종류 != 1) continue;
            int positiō = numerus(표 + 4), 주소 = numerus(표 + 8), 파일크기 = numerus(표 + 16), 기억크기 = numerus(표 + 20);
            int 정렬 = numerus(표 + 28);
            if (주소 < 사용자시작 || 주소 >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - 주소
                || 파일크기 < 0 || 파일크기 > 기억크기 || positiō < 0 || (파일크기 > 0 && positiō > longitūdō - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((주소 - positiō) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = tabularium_informaticum + 표위치 + 앞 * 32;
                if (numerus(이전) == 1 && 기억크기 > 0 && numerus(이전 + 20) > 0
                    && 주소 < numerus(이전 + 8) + numerus(이전 + 20) && numerus(이전 + 8) < 주소 + 기억크기) return -8;
            }
            if ((numerus(표 + 24) & 1) != 0 && 진입 >= 주소 && 진입 - 주소 < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] 입력, int 시작, int longitūdō) {
        while (시작 < longitūdō && 입력[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < longitūdō && 입력[끝] != ' ') 끝++;
        int 항목 = 찾기(입력, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int positiō = numerus(항목 + 16), Magnitudo = numerus(항목 + 20);
        if (positiō < 8 + 묶음개수() * 24 || Magnitudo < 52 || positiō > 장치.실행묶음크기() - Magnitudo) return -8;
        int tabularium_informaticum = 장치.실행묶음() + positiō;
        int 진입 = 검증(tabularium_informaticum, Magnitudo);
        if (진입 < 0) return 진입;
        장치.사용자비우기();
        int 표위치 = numerus(tabularium_informaticum + 28), 개수 = 짧은수(tabularium_informaticum + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int 표 = tabularium_informaticum + 표위치 + 번호 * 32;
            if (numerus(표) != 1) continue;
            int 원본 = tabularium_informaticum + numerus(표 + 4), 목적 = numerus(표 + 8), 파일크기 = numerus(표 + 16);
            for (int octetus = 0; octetus < 파일크기; octetus++) 장치.기억쓰기(목적 + octetus, 장치.기억읽기(원본 + octetus));
        }
        인수수 = 0;
        int 저장 = 인수시작;
        while (끝 < longitūdō) {
            while (끝 < longitūdō && 입력[끝] == ' ') 끝++;
            if (끝 == longitūdō) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < longitūdō && 입력[끝] != ' ') 끝++;
            인수주소[인수수++] = 저장;
            수쓰기(저장, 끝 - 시작);
            for (int 글자 = 시작; 글자 < 끝; 글자++) 수쓰기(저장 + 4 + (글자 - 시작) * 4, 입력[글자]);
            저장 += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int frūctus = 장치.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return frūctus;
    }
}
