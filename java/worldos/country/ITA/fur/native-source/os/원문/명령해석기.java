// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Scrivi 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] 입력 = new int[128];
    static int 길이 = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Comant(String Nom) {
        if (길이 < Nom.length()) return false;
        for (int 번호 = 0; 번호 < Nom.length(); 번호++)
            if (입력[번호] != Nom.charAt(번호)) return false;
        return 길이 == Nom.length() || 입력[Nom.length()] == ' ';
    }

    static void 도움말() {
        문자단말.Scrivi("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Scrivi("apps | run NAME [ARGS] | net\n");
        문자단말.Scrivi("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Scrivi("sync (연결된 JKSTORE1 저장 장치에 Figure 보존)\n");
    }

    static void 처리() {
        if (길이 == 0) return;
        if (Comant("help")) 도움말();
        else if (Comant("sync")) {
            int ôfrin = 파일보존.Sincronize();
            문자단말.Scrivi("Sync: "); 문자단말.수쓰기(ôfrin); 문자단말.문자(10);
        }
        else if (Comant("ls")) 주기억파일체계.목록();
        else if (Comant("edit")) 주기억파일체계.Comant(입력, 4, 길이, 0);
        else if (Comant("cat")) 주기억파일체계.Comant(입력, 3, 길이, 1);
        else if (Comant("rm")) 주기억파일체계.Comant(입력, 2, 길이, 2);
        else if (Comant("java") || Comant("javac")) {
            int ôfrin = 실행관리.실행(입력, 0, 길이);
            문자단말.Scrivi("Exit: "); 문자단말.수쓰기(ôfrin); 문자단말.문자(10);
        }
        else if (Comant("apps")) 실행관리.목록();
        else if (Comant("net")) 통신망.Stât();
        else if (Comant("run")) {
            int ôfrin = 실행관리.실행(입력, 3, 길이);
            문자단말.Scrivi("Exit: "); 문자단말.수쓰기(ôfrin); 문자단말.Scrivi("\n");
        } else if (Comant("info")) {
            문자단말.Scrivi("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Comant("mem")) {
            문자단말.Scrivi("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Scrivi("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(Dispositîf.배열사용량());
            문자단말.Scrivi(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Scrivi(" / 8 (각 4096바이트)\n");
        } else if (Comant("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Scrivi("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Scrivi("\n");
        } else if (Comant("free")) {
            if (길이 == 6 && 입력[4] == ' ' && 입력[5] >= '0' && 입력[5] <= '7') {
                문자단말.Scrivi(기억공간.반환(입력[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Scrivi("사용법: free 0..7\n");
        } else if (Comant("echo")) {
            for (int 번호 = 5; 번호 < 길이; 번호++) 문자단말.문자(입력[번호]);
            문자단말.문자(10);
        } else if (Comant("clear")) 문자단말.지우기();
        else if (Comant("test")) 핵심.시험();
        else if (Comant("halt")) {
            문자단말.Scrivi("HALTED\n");
            Dispositîf.정지();
        } else 문자단말.Scrivi("알 numar 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Valôr) {
        if (Valôr == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Valôr == 13;
        if (Valôr == 10 || Valôr == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(입력, 길이, 줄넘침);
            else 처리();
            길이 = 0;
            줄넘침 = false;
            문자단말.Scrivi(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Valôr == 8 || Valôr == 127) {
            if (길이 > 0) {
                길이--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Valôr >= 32 && Valôr < 127 && 길이 < 입력.length) {
            입력[길이++] = Valôr;
            문자단말.문자(Valôr);
        } else if (Valôr >= 32 && Valôr < 127) 줄넘침 = true;
    }

    static void Eseguis() {
        도움말();
        문자단말.Scrivi("READY\njkoros> ");
        while (true) {
            int Valôr = 문자단말.직렬읽기();
            if (Valôr < 0) Valôr = tastiere.Lei();
            if (Valôr >= 0) 받아쓰기(Valôr);
            else { 통신망.확인(); Dispositîf.잠시양보(); }
        }
    }
}
