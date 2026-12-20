// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Čále 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] biebman = new int[128];
    static int guhkkodat = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Gohččun(String Namma) {
        if (guhkkodat < Namma.length()) return false;
        for (int 번호 = 0; 번호 < Namma.length(); 번호++)
            if (biebman[번호] != Namma.charAt(번호)) return false;
        return guhkkodat == Namma.length() || biebman[Namma.length()] == ' ';
    }

    static void 도움말() {
        문자단말.Čále("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Čále("apps | run NAME [ARGS] | net\n");
        문자단말.Čále("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Čále("sync (연결된 JKSTORE1 저장 장치에 Fiila 보존)\n");
    }

    static void 처리() {
        if (guhkkodat == 0) return;
        if (Gohččun("help")) 도움말();
        else if (Gohččun("sync")) {
            int boađus = 파일보존.동기화();
            문자단말.Čále("Sync: "); 문자단말.수쓰기(boađus); 문자단말.čálamearka(10);
        }
        else if (Gohččun("ls")) 주기억파일체계.목록();
        else if (Gohččun("edit")) 주기억파일체계.Gohččun(biebman, 4, guhkkodat, 0);
        else if (Gohččun("cat")) 주기억파일체계.Gohččun(biebman, 3, guhkkodat, 1);
        else if (Gohččun("rm")) 주기억파일체계.Gohččun(biebman, 2, guhkkodat, 2);
        else if (Gohččun("java") || Gohččun("javac")) {
            int boađus = 실행관리.실행(biebman, 0, guhkkodat);
            문자단말.Čále("Exit: "); 문자단말.수쓰기(boađus); 문자단말.čálamearka(10);
        }
        else if (Gohččun("apps")) 실행관리.목록();
        else if (Gohččun("net")) 통신망.상태();
        else if (Gohččun("run")) {
            int boađus = 실행관리.실행(biebman, 3, guhkkodat);
            문자단말.Čále("Exit: "); 문자단말.수쓰기(boađus); 문자단말.Čále("\n");
        } else if (Gohččun("info")) {
            문자단말.Čále("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Gohččun("mem")) {
            문자단말.Čále("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Čále("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(장치.배열사용량());
            문자단말.Čále(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Čále(" / 8 (각 4096바이트)\n");
        } else if (Gohččun("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Čále("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Čále("\n");
        } else if (Gohččun("free")) {
            if (guhkkodat == 6 && biebman[4] == ' ' && biebman[5] >= '0' && biebman[5] <= '7') {
                문자단말.Čále(기억공간.반환(biebman[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Čále("사용법: free 0..7\n");
        } else if (Gohččun("echo")) {
            for (int 번호 = 5; 번호 < guhkkodat; 번호++) 문자단말.čálamearka(biebman[번호]);
            문자단말.čálamearka(10);
        } else if (Gohččun("clear")) 문자단말.지우기();
        else if (Gohččun("test")) 핵심.시험();
        else if (Gohččun("halt")) {
            문자단말.Čále("HALTED\n");
            장치.정지();
        } else 문자단말.Čále("알 nummar 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Árvu) {
        if (Árvu == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Árvu == 13;
        if (Árvu == 10 || Árvu == 13) {
            문자단말.čálamearka(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(biebman, guhkkodat, 줄넘침);
            else 처리();
            guhkkodat = 0;
            줄넘침 = false;
            문자단말.Čále(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Árvu == 8 || Árvu == 127) {
            if (guhkkodat > 0) {
                guhkkodat--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Árvu >= 32 && Árvu < 127 && guhkkodat < biebman.length) {
            biebman[guhkkodat++] = Árvu;
            문자단말.čálamearka(Árvu);
        } else if (Árvu >= 32 && Árvu < 127) 줄넘침 = true;
    }

    static void 시작() {
        도움말();
        문자단말.Čále("READY\njkoros> ");
        while (true) {
            int Árvu = 문자단말.직렬읽기();
            if (Árvu < 0) Árvu = boallobeavdi.Loga();
            if (Árvu >= 0) 받아쓰기(Árvu);
            else { 통신망.확인(); 장치.잠시양보(); }
        }
    }
}
