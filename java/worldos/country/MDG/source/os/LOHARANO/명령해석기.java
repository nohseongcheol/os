// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Manoratra 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] 입력 = new int[128];
    static int halavana = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Baiko(String Anarana) {
        if (halavana < Anarana.length()) return false;
        for (int 번호 = 0; 번호 < Anarana.length(); 번호++)
            if (입력[번호] != Anarana.charAt(번호)) return false;
        return halavana == Anarana.length() || 입력[Anarana.length()] == ' ';
    }

    static void 도움말() {
        문자단말.Manoratra("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Manoratra("apps | run NAME [ARGS] | net\n");
        문자단말.Manoratra("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Manoratra("sync (연결된 JKSTORE1 저장 장치에 Rakitra 보존)\n");
    }

    static void 처리() {
        if (halavana == 0) return;
        if (Baiko("help")) 도움말();
        else if (Baiko("sync")) {
            int vokatra = 파일보존.동기화();
            문자단말.Manoratra("Sync: "); 문자단말.수쓰기(vokatra); 문자단말.문자(10);
        }
        else if (Baiko("ls")) 주기억파일체계.목록();
        else if (Baiko("edit")) 주기억파일체계.Baiko(입력, 4, halavana, 0);
        else if (Baiko("cat")) 주기억파일체계.Baiko(입력, 3, halavana, 1);
        else if (Baiko("rm")) 주기억파일체계.Baiko(입력, 2, halavana, 2);
        else if (Baiko("java") || Baiko("javac")) {
            int vokatra = 실행관리.실행(입력, 0, halavana);
            문자단말.Manoratra("Exit: "); 문자단말.수쓰기(vokatra); 문자단말.문자(10);
        }
        else if (Baiko("apps")) 실행관리.목록();
        else if (Baiko("net")) 통신망.상태();
        else if (Baiko("run")) {
            int vokatra = 실행관리.실행(입력, 3, halavana);
            문자단말.Manoratra("Exit: "); 문자단말.수쓰기(vokatra); 문자단말.Manoratra("\n");
        } else if (Baiko("info")) {
            문자단말.Manoratra("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Baiko("mem")) {
            문자단말.Manoratra("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Manoratra("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(장치.배열사용량());
            문자단말.Manoratra(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Manoratra(" / 8 (각 4096바이트)\n");
        } else if (Baiko("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Manoratra("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Manoratra("\n");
        } else if (Baiko("free")) {
            if (halavana == 6 && 입력[4] == ' ' && 입력[5] >= '0' && 입력[5] <= '7') {
                문자단말.Manoratra(기억공간.반환(입력[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Manoratra("사용법: free 0..7\n");
        } else if (Baiko("echo")) {
            for (int 번호 = 5; 번호 < halavana; 번호++) 문자단말.문자(입력[번호]);
            문자단말.문자(10);
        } else if (Baiko("clear")) 문자단말.지우기();
        else if (Baiko("test")) 핵심.시험();
        else if (Baiko("halt")) {
            문자단말.Manoratra("HALTED\n");
            장치.정지();
        } else 문자단말.Manoratra("알 nomerao 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Sanda) {
        if (Sanda == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Sanda == 13;
        if (Sanda == 10 || Sanda == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(입력, halavana, 줄넘침);
            else 처리();
            halavana = 0;
            줄넘침 = false;
            문자단말.Manoratra(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Sanda == 8 || Sanda == 127) {
            if (halavana > 0) {
                halavana--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Sanda >= 32 && Sanda < 127 && halavana < 입력.length) {
            입력[halavana++] = Sanda;
            문자단말.문자(Sanda);
        } else if (Sanda >= 32 && Sanda < 127) 줄넘침 = true;
    }

    static void Alefaso() {
        도움말();
        문자단말.Manoratra("READY\njkoros> ");
        while (true) {
            int Sanda = 문자단말.직렬읽기();
            if (Sanda < 0) Sanda = 글쇠판.Mamaky();
            if (Sanda >= 0) 받아쓰기(Sanda);
            else { 통신망.확인(); 장치.잠시양보(); }
        }
    }
}
