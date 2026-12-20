// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Schrieven 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] 입력 = new int[128];
    static int Längd = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Order(String Naam) {
        if (Längd < Naam.length()) return false;
        for (int 번호 = 0; 번호 < Naam.length(); 번호++)
            if (입력[번호] != Naam.charAt(번호)) return false;
        return Längd == Naam.length() || 입력[Naam.length()] == ' ';
    }

    static void 도움말() {
        문자단말.Schrieven("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Schrieven("apps | run NAME [ARGS] | net\n");
        문자단말.Schrieven("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Schrieven("sync (연결된 JKSTORE1 저장 장치에 Datei 보존)\n");
    }

    static void 처리() {
        if (Längd == 0) return;
        if (Order("help")) 도움말();
        else if (Order("sync")) {
            int 결과 = 파일보존.동기화();
            문자단말.Schrieven("Sync: "); 문자단말.수쓰기(결과); 문자단말.문자(10);
        }
        else if (Order("ls")) 주기억파일체계.목록();
        else if (Order("edit")) 주기억파일체계.Order(입력, 4, Längd, 0);
        else if (Order("cat")) 주기억파일체계.Order(입력, 3, Längd, 1);
        else if (Order("rm")) 주기억파일체계.Order(입력, 2, Längd, 2);
        else if (Order("java") || Order("javac")) {
            int 결과 = 실행관리.실행(입력, 0, Längd);
            문자단말.Schrieven("Exit: "); 문자단말.수쓰기(결과); 문자단말.문자(10);
        }
        else if (Order("apps")) 실행관리.목록();
        else if (Order("net")) 통신망.상태();
        else if (Order("run")) {
            int 결과 = 실행관리.실행(입력, 3, Längd);
            문자단말.Schrieven("Exit: "); 문자단말.수쓰기(결과); 문자단말.Schrieven("\n");
        } else if (Order("info")) {
            문자단말.Schrieven("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Order("mem")) {
            문자단말.Schrieven("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Schrieven("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(장치.배열사용량());
            문자단말.Schrieven(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Schrieven(" / 8 (각 4096바이트)\n");
        } else if (Order("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Schrieven("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Schrieven("\n");
        } else if (Order("free")) {
            if (Längd == 6 && 입력[4] == ' ' && 입력[5] >= '0' && 입력[5] <= '7') {
                문자단말.Schrieven(기억공간.반환(입력[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Schrieven("사용법: free 0..7\n");
        } else if (Order("echo")) {
            for (int 번호 = 5; 번호 < Längd; 번호++) 문자단말.문자(입력[번호]);
            문자단말.문자(10);
        } else if (Order("clear")) 문자단말.지우기();
        else if (Order("test")) 핵심.시험();
        else if (Order("halt")) {
            문자단말.Schrieven("HALTED\n");
            장치.정지();
        } else 문자단말.Schrieven("알 Nummer 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Wert) {
        if (Wert == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Wert == 13;
        if (Wert == 10 || Wert == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(입력, Längd, 줄넘침);
            else 처리();
            Längd = 0;
            줄넘침 = false;
            문자단말.Schrieven(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Wert == 8 || Wert == 127) {
            if (Längd > 0) {
                Längd--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Wert >= 32 && Wert < 127 && Längd < 입력.length) {
            입력[Längd++] = Wert;
            문자단말.문자(Wert);
        } else if (Wert >= 32 && Wert < 127) 줄넘침 = true;
    }

    static void Starte() {
        도움말();
        문자단말.Schrieven("READY\njkoros> ");
        while (true) {
            int Wert = 문자단말.직렬읽기();
            if (Wert < 0) Wert = tastatur.Lesen();
            if (Wert >= 0) 받아쓰기(Wert);
            else { 통신망.확인(); 장치.잠시양보(); }
        }
    }
}
