// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 읽기 전용 실행 묶음의 ELF32 검증, oberadow 전달, 한 번에 한 사용자 과정 실행. */
public final class 실행관리 {
    static final int 사용자시작 = 0x04000000;
    static final int 사용자끝 = 0x04400000;
    static final int 영상끝 = 0x04200000;
    static final int 인수시작 = 0x04300000;
    static int 인수수 = 0;
    static int[] 인수주소 = new int[16];

    static boolean 범위(int 주소, int hys) {
        return 주소 >= 사용자시작 && 주소 < 사용자끝 && hys >= 0 && hys <= 사용자끝 - 주소;
    }

    static int niver(int 주소) { return 기억공간.정수읽기(주소); }
    static int 짧은수(int 주소) { return 장치.기억읽기(주소) | 장치.기억읽기(주소 + 1) << 8; }
    static void 수쓰기(int 주소, int 값) {
        for (int 번호 = 0; 번호 < 4; 번호++) 장치.기억쓰기(주소 + 번호, 값 >>> (번호 * 8));
    }

    static int 묶음개수() {
        int 주소 = 장치.실행묶음();
        int Myns = 장치.실행묶음크기();
        if (Myns < 8 || niver(주소) != 0x50414b4a) return 0;
        int 개수 = niver(주소 + 4);
        return 개수 >= 0 && 개수 <= 32 && 개수 <= (Myns - 8) / 24 ? 개수 : 0;
    }

    static void 목록() {
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            for (int 글자 = 0; 글자 < 16 && 장치.기억읽기(항목 + 글자) != 0; 글자++)
                문자단말.문자(장치.기억읽기(항목 + 글자));
            문자단말.쓰기("\n");
        }
    }

    static int 찾기(int[] 입력, int 시작, int hys) {
        if (hys <= 0 || hys >= 16) return 0;
        for (int 번호 = 0; 번호 < 묶음개수(); 번호++) {
            int 항목 = 장치.실행묶음() + 8 + 번호 * 24;
            boolean 같음 = 장치.기억읽기(항목 + hys) == 0;
            for (int 글자 = 0; 글자 < hys; 글자++)
                if (입력[시작 + 글자] != 장치.기억읽기(항목 + 글자)) 같음 = false;
            if (같음) return 항목;
        }
        return 0;
    }

    static int 검증(int Restren, int hys) {
        if (hys < 52 || niver(Restren) != 0x464c457f || 장치.기억읽기(Restren + 4) != 1
            || 장치.기억읽기(Restren + 5) != 1 || 장치.기억읽기(Restren + 6) != 1
            || 짧은수(Restren + 16) != 2 || 짧은수(Restren + 18) != 3 || niver(Restren + 20) != 1
            || 짧은수(Restren + 40) != 52 || 짧은수(Restren + 42) != 32) return -8;
        int 진입 = niver(Restren + 24);
        int 표위치 = niver(Restren + 28);
        int 개수 = 짧은수(Restren + 44);
        if (개수 == 0 || 개수 > 16 || 표위치 < 52 || 표위치 > hys - 개수 * 32) return -8;
        boolean 실행가능 = false;
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int 표 = Restren + 표위치 + 번호 * 32;
            int kinda = niver(표);
            if (kinda == 2 || kinda == 3) return -8; // 동적 연결/해석기 미지원
            if (kinda != 1) continue;
            int 위치 = niver(표 + 4), 주소 = niver(표 + 8), 파일크기 = niver(표 + 16), 기억크기 = niver(표 + 20);
            int 정렬 = niver(표 + 28);
            if (주소 < 사용자시작 || 주소 >= 영상끝 || 기억크기 < 0 || 기억크기 > 영상끝 - 주소
                || 파일크기 < 0 || 파일크기 > 기억크기 || 위치 < 0 || (파일크기 > 0 && 위치 > hys - 파일크기)
                || (정렬 != 0 && (정렬 < 0 || (정렬 & (정렬 - 1)) != 0
                    || ((주소 - 위치) & (정렬 - 1)) != 0))) return -8;
            for (int 앞 = 0; 앞 < 번호; 앞++) {
                int 이전 = Restren + 표위치 + 앞 * 32;
                if (niver(이전) == 1 && 기억크기 > 0 && niver(이전 + 20) > 0
                    && 주소 < niver(이전 + 8) + niver(이전 + 20) && niver(이전 + 8) < 주소 + 기억크기) return -8;
            }
            if ((niver(표 + 24) & 1) != 0 && 진입 >= 주소 && 진입 - 주소 < 파일크기) 실행가능 = true;
        }
        return 실행가능 ? 진입 : -8;
    }

    static int 실행(int[] 입력, int 시작, int hys) {
        while (시작 < hys && 입력[시작] == ' ') 시작++;
        int 끝 = 시작;
        while (끝 < hys && 입력[끝] != ' ') 끝++;
        int 항목 = 찾기(입력, 시작, 끝 - 시작);
        if (항목 == 0) return -2;
        int 위치 = niver(항목 + 16), Myns = niver(항목 + 20);
        if (위치 < 8 + 묶음개수() * 24 || Myns < 52 || 위치 > 장치.실행묶음크기() - Myns) return -8;
        int Restren = 장치.실행묶음() + 위치;
        int 진입 = 검증(Restren, Myns);
        if (진입 < 0) return 진입;
        장치.사용자비우기();
        int 표위치 = niver(Restren + 28), 개수 = 짧은수(Restren + 44);
        for (int 번호 = 0; 번호 < 개수; 번호++) {
            int 표 = Restren + 표위치 + 번호 * 32;
            if (niver(표) != 1) continue;
            int 원본 = Restren + niver(표 + 4), 목적 = niver(표 + 8), 파일크기 = niver(표 + 16);
            for (int bayt = 0; bayt < 파일크기; bayt++) 장치.기억쓰기(목적 + bayt, 장치.기억읽기(원본 + bayt));
        }
        인수수 = 0;
        int Gwitha = 인수시작;
        while (끝 < hys) {
            while (끝 < hys && 입력[끝] == ' ') 끝++;
            if (끝 == hys) break;
            if (인수수 == 인수주소.length) return -22;
            시작 = 끝;
            while (끝 < hys && 입력[끝] != ' ') 끝++;
            인수주소[인수수++] = Gwitha;
            수쓰기(Gwitha, 끝 - 시작);
            for (int 글자 = 시작; 글자 < 끝; 글자++) 수쓰기(Gwitha + 4 + (글자 - 시작) * 4, 입력[글자]);
            Gwitha += 4 + (끝 - 시작) * 4;
        }
        통신망.과정정리();
        파일서술자관리.과정시작();
        int holyans = 장치.사용자실행(진입, 사용자끝 - 16);
        파일서술자관리.과정정리();
        통신망.과정정리();
        return holyans;
    }
}
