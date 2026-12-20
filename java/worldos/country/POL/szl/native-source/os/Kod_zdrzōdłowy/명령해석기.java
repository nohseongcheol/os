// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 쓰기 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] Wkludzanie = new int[128];
    static int dugość = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean 명령(String miano) {
        if (dugość < miano.length()) return false;
        for (int 번호 = 0; 번호 < miano.length(); 번호++)
            if (Wkludzanie[번호] != miano.charAt(번호)) return false;
        return dugość == miano.length() || Wkludzanie[miano.length()] == ' ';
    }

    static void 도움말() {
        문자단말.쓰기("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.쓰기("apps | run NAME [ARGS] | net\n");
        문자단말.쓰기("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.쓰기("sync (연결된 JKSTORE1 저장 장치에 Zbiōr 보존)\n");
    }

    static void 처리() {
        if (dugość == 0) return;
        if (명령("help")) 도움말();
        else if (명령("sync")) {
            int Wynik = 파일보존.Synchrōnizuj();
            문자단말.쓰기("Sync: "); 문자단말.수쓰기(Wynik); 문자단말.문자(10);
        }
        else if (명령("ls")) 주기억파일체계.Wykoz();
        else if (명령("edit")) 주기억파일체계.명령(Wkludzanie, 4, dugość, 0);
        else if (명령("cat")) 주기억파일체계.명령(Wkludzanie, 3, dugość, 1);
        else if (명령("rm")) 주기억파일체계.명령(Wkludzanie, 2, dugość, 2);
        else if (명령("java") || 명령("javac")) {
            int Wynik = 실행관리.실행(Wkludzanie, 0, dugość);
            문자단말.쓰기("Exit: "); 문자단말.수쓰기(Wynik); 문자단말.문자(10);
        }
        else if (명령("apps")) 실행관리.Wykoz();
        else if (명령("net")) 통신망.상태();
        else if (명령("run")) {
            int Wynik = 실행관리.실행(Wkludzanie, 3, dugość);
            문자단말.쓰기("Exit: "); 문자단말.수쓰기(Wynik); 문자단말.쓰기("\n");
        } else if (명령("info")) {
            문자단말.쓰기("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (명령("mem")) {
            문자단말.쓰기("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.쓰기("\n배열 동적 기억 공간(bajta): "); 문자단말.수쓰기(Maszina.배열사용량());
            문자단말.쓰기(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.쓰기(" / 8 (각 4096바이트)\n");
        } else if (명령("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.쓰기("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.쓰기("\n");
        } else if (명령("free")) {
            if (dugość == 6 && Wkludzanie[4] == ' ' && Wkludzanie[5] >= '0' && Wkludzanie[5] <= '7') {
                문자단말.쓰기(기억공간.반환(Wkludzanie[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.쓰기("사용법: free 0..7\n");
        } else if (명령("echo")) {
            for (int 번호 = 5; 번호 < dugość; 번호++) 문자단말.문자(Wkludzanie[번호]);
            문자단말.문자(10);
        } else if (명령("clear")) 문자단말.지우기();
        else if (명령("test")) 핵심.시험();
        else if (명령("halt")) {
            문자단말.쓰기("HALTED\n");
            Maszina.정지();
        } else 문자단말.쓰기("알 ličba 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Werta) {
        if (Werta == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Werta == 13;
        if (Werta == 10 || Werta == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(Wkludzanie, dugość, 줄넘침);
            else 처리();
            dugość = 0;
            줄넘침 = false;
            문자단말.쓰기(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Werta == 8 || Werta == 127) {
            if (dugość > 0) {
                dugość--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Werta >= 32 && Werta < 127 && dugość < Wkludzanie.length) {
            Wkludzanie[dugość++] = Werta;
            문자단말.문자(Werta);
        } else if (Werta >= 32 && Werta < 127) 줄넘침 = true;
    }

    static void 시작() {
        도움말();
        문자단말.쓰기("READY\njkoros> ");
        while (true) {
            int Werta = 문자단말.직렬읽기();
            if (Werta < 0) Werta = tastatura.읽기();
            if (Werta >= 0) 받아쓰기(Werta);
            else { 통신망.확인(); Maszina.잠시양보(); }
        }
    }
}
