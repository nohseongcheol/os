// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 쓰기 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] 입력 = new int[128];
    static int qrbangan = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean 명령(String hangan) {
        if (qrbangan < hangan.length()) return false;
        for (int 번호 = 0; 번호 < hangan.length(); 번호++)
            if (입력[번호] != hangan.charAt(번호)) return false;
        return qrbangan == hangan.length() || 입력[hangan.length()] == ' ';
    }

    static void 도움말() {
        문자단말.쓰기("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.쓰기("apps | run NAME [ARGS] | net\n");
        문자단말.쓰기("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.쓰기("sync (연결된 JKSTORE1 저장 장치에 Pusu_patas 보존)\n");
    }

    static void 처리() {
        if (qrbangan == 0) return;
        if (명령("help")) 도움말();
        else if (명령("sync")) {
            int 결과 = 파일보존.동기화();
            문자단말.쓰기("Sync: "); 문자단말.수쓰기(결과); 문자단말.문자(10);
        }
        else if (명령("ls")) 주기억파일체계.목록();
        else if (명령("edit")) 주기억파일체계.명령(입력, 4, qrbangan, 0);
        else if (명령("cat")) 주기억파일체계.명령(입력, 3, qrbangan, 1);
        else if (명령("rm")) 주기억파일체계.명령(입력, 2, qrbangan, 2);
        else if (명령("java") || 명령("javac")) {
            int 결과 = 실행관리.실행(입력, 0, qrbangan);
            문자단말.쓰기("Exit: "); 문자단말.수쓰기(결과); 문자단말.문자(10);
        }
        else if (명령("apps")) 실행관리.목록();
        else if (명령("net")) 통신망.상태();
        else if (명령("run")) {
            int 결과 = 실행관리.실행(입력, 3, qrbangan);
            문자단말.쓰기("Exit: "); 문자단말.수쓰기(결과); 문자단말.쓰기("\n");
        } else if (명령("info")) {
            문자단말.쓰기("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (명령("mem")) {
            문자단말.쓰기("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.쓰기("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(장치.배열사용량());
            문자단말.쓰기(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.쓰기(" / 8 (각 4096바이트)\n");
        } else if (명령("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.쓰기("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.쓰기("\n");
        } else if (명령("free")) {
            if (qrbangan == 6 && 입력[4] == ' ' && 입력[5] >= '0' && 입력[5] <= '7') {
                문자단말.쓰기(기억공간.반환(입력[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.쓰기("사용법: free 0..7\n");
        } else if (명령("echo")) {
            for (int 번호 = 5; 번호 < qrbangan; 번호++) 문자단말.문자(입력[번호]);
            문자단말.문자(10);
        } else if (명령("clear")) 문자단말.지우기();
        else if (명령("test")) 핵심.시험();
        else if (명령("halt")) {
            문자단말.쓰기("HALTED\n");
            장치.정지();
        } else 문자단말.쓰기("알 수 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int brihan_sspug) {
        if (brihan_sspug == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = brihan_sspug == 13;
        if (brihan_sspug == 10 || brihan_sspug == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(입력, qrbangan, 줄넘침);
            else 처리();
            qrbangan = 0;
            줄넘침 = false;
            문자단말.쓰기(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (brihan_sspug == 8 || brihan_sspug == 127) {
            if (qrbangan > 0) {
                qrbangan--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (brihan_sspug >= 32 && brihan_sspug < 127 && qrbangan < 입력.length) {
            입력[qrbangan++] = brihan_sspug;
            문자단말.문자(brihan_sspug);
        } else if (brihan_sspug >= 32 && brihan_sspug < 127) 줄넘침 = true;
    }

    static void 시작() {
        도움말();
        문자단말.쓰기("READY\njkoros> ");
        while (true) {
            int brihan_sspug = 문자단말.직렬읽기();
            if (brihan_sspug < 0) brihan_sspug = 글쇠판.읽기();
            if (brihan_sspug >= 0) 받아쓰기(brihan_sspug);
            else { 통신망.확인(); 장치.잠시양보(); }
        }
    }
}
