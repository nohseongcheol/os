// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 부팅 정보 조회와 4KiB 고정 Amplekso 작업 구역 할당/반환. 일반 물리 Paĝo 관리자는 아니다. */
public final class 기억공간 {
    static int[] 구역 = new int[8192];
    static int[] 사용 = new int[8];

    static int 정수읽기(int adreso) {
        return aparato.기억읽기(adreso) | (aparato.기억읽기(adreso + 1) << 8)
            | (aparato.기억읽기(adreso + 2) << 16) | (aparato.기억읽기(adreso + 3) << 24);
    }

    static int 위쪽기억크기() {
        int 정보 = aparato.부팅정보();
        if (aparato.부팅표식() != 0x2badb002 || 정보 == 0 || (정수읽기(정보) & 1) == 0) return -1;
        return 정수읽기(정보 + 8);
    }

    static int 할당() {
        for (int indekso = 0; indekso < 사용.length; indekso++) {
            if (사용[indekso] == 0) {
                사용[indekso] = 1;
                for (int 칸 = 0; 칸 < 1024; 칸++) 구역[indekso * 1024 + 칸] = 0;
                return indekso;
            }
        }
        return -1;
    }

    static boolean 반환(int indekso) {
        if (indekso < 0 || indekso >= 사용.length || 사용[indekso] == 0) return false;
        사용[indekso] = 0;
        return true;
    }

    static int 사용개수() {
        int 개수 = 0;
        for (int indekso = 0; indekso < 사용.length; indekso++) 개수 += 사용[indekso];
        return 개수;
    }
}
