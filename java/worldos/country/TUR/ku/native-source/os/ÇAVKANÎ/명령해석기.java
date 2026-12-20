// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Binivîse 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] 입력 = new int[128];
    static int dirêjahî = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Ferman(String Nav) {
        if (dirêjahî < Nav.length()) return false;
        for (int 번호 = 0; 번호 < Nav.length(); 번호++)
            if (입력[번호] != Nav.charAt(번호)) return false;
        return dirêjahî == Nav.length() || 입력[Nav.length()] == ' ';
    }

    static void 도움말() {
        문자단말.Binivîse("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Binivîse("apps | run NAME [ARGS] | net\n");
        문자단말.Binivîse("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Binivîse("sync (연결된 JKSTORE1 저장 장치에 Pel 보존)\n");
    }

    static void 처리() {
        if (dirêjahî == 0) return;
        if (Ferman("help")) 도움말();
        else if (Ferman("sync")) {
            int 결과 = 파일보존.동기화();
            문자단말.Binivîse("Sync: "); 문자단말.수쓰기(결과); 문자단말.문자(10);
        }
        else if (Ferman("ls")) 주기억파일체계.목록();
        else if (Ferman("edit")) 주기억파일체계.Ferman(입력, 4, dirêjahî, 0);
        else if (Ferman("cat")) 주기억파일체계.Ferman(입력, 3, dirêjahî, 1);
        else if (Ferman("rm")) 주기억파일체계.Ferman(입력, 2, dirêjahî, 2);
        else if (Ferman("java") || Ferman("javac")) {
            int 결과 = 실행관리.실행(입력, 0, dirêjahî);
            문자단말.Binivîse("Exit: "); 문자단말.수쓰기(결과); 문자단말.문자(10);
        }
        else if (Ferman("apps")) 실행관리.목록();
        else if (Ferman("net")) 통신망.상태();
        else if (Ferman("run")) {
            int 결과 = 실행관리.실행(입력, 3, dirêjahî);
            문자단말.Binivîse("Exit: "); 문자단말.수쓰기(결과); 문자단말.Binivîse("\n");
        } else if (Ferman("info")) {
            문자단말.Binivîse("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Ferman("mem")) {
            문자단말.Binivîse("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Binivîse("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(장치.배열사용량());
            문자단말.Binivîse(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Binivîse(" / 8 (각 4096바이트)\n");
        } else if (Ferman("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Binivîse("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Binivîse("\n");
        } else if (Ferman("free")) {
            if (dirêjahî == 6 && 입력[4] == ' ' && 입력[5] >= '0' && 입력[5] <= '7') {
                문자단말.Binivîse(기억공간.반환(입력[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Binivîse("사용법: free 0..7\n");
        } else if (Ferman("echo")) {
            for (int 번호 = 5; 번호 < dirêjahî; 번호++) 문자단말.문자(입력[번호]);
            문자단말.문자(10);
        } else if (Ferman("clear")) 문자단말.지우기();
        else if (Ferman("test")) 핵심.시험();
        else if (Ferman("halt")) {
            문자단말.Binivîse("HALTED\n");
            장치.정지();
        } else 문자단말.Binivîse("알 수 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Nirx) {
        if (Nirx == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Nirx == 13;
        if (Nirx == 10 || Nirx == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(입력, dirêjahî, 줄넘침);
            else 처리();
            dirêjahî = 0;
            줄넘침 = false;
            문자단말.Binivîse(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Nirx == 8 || Nirx == 127) {
            if (dirêjahî > 0) {
                dirêjahî--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Nirx >= 32 && Nirx < 127 && dirêjahî < 입력.length) {
            입력[dirêjahî++] = Nirx;
            문자단말.문자(Nirx);
        } else if (Nirx >= 32 && Nirx < 127) 줄넘침 = true;
    }

    static void Bimeşîne() {
        도움말();
        문자단말.Binivîse("READY\njkoros> ");
        while (true) {
            int Nirx = 문자단말.직렬읽기();
            if (Nirx < 0) Nirx = 글쇠판.Bixwîne();
            if (Nirx >= 0) 받아쓰기(Nirx);
            else { 통신망.확인(); 장치.잠시양보(); }
        }
    }
}
