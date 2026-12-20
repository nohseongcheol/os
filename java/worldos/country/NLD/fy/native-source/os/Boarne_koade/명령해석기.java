// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Skriuwe 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] Ynfier = new int[128];
    static int lingtemaat = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Kommando(String Namme) {
        if (lingtemaat < Namme.length()) return false;
        for (int 번호 = 0; 번호 < Namme.length(); 번호++)
            if (Ynfier[번호] != Namme.charAt(번호)) return false;
        return lingtemaat == Namme.length() || Ynfier[Namme.length()] == ' ';
    }

    static void 도움말() {
        문자단말.Skriuwe("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Skriuwe("apps | run NAME [ARGS] | net\n");
        문자단말.Skriuwe("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Skriuwe("sync (연결된 JKSTORE1 저장 장치에 Bestân 보존)\n");
    }

    static void 처리() {
        if (lingtemaat == 0) return;
        if (Kommando("help")) 도움말();
        else if (Kommando("sync")) {
            int ôfrin = 파일보존.Syngronisearje();
            문자단말.Skriuwe("Sync: "); 문자단말.수쓰기(ôfrin); 문자단말.문자(10);
        }
        else if (Kommando("ls")) 주기억파일체계.List();
        else if (Kommando("edit")) 주기억파일체계.Kommando(Ynfier, 4, lingtemaat, 0);
        else if (Kommando("cat")) 주기억파일체계.Kommando(Ynfier, 3, lingtemaat, 1);
        else if (Kommando("rm")) 주기억파일체계.Kommando(Ynfier, 2, lingtemaat, 2);
        else if (Kommando("java") || Kommando("javac")) {
            int ôfrin = 실행관리.실행(Ynfier, 0, lingtemaat);
            문자단말.Skriuwe("Exit: "); 문자단말.수쓰기(ôfrin); 문자단말.문자(10);
        }
        else if (Kommando("apps")) 실행관리.List();
        else if (Kommando("net")) 통신망.상태();
        else if (Kommando("run")) {
            int ôfrin = 실행관리.실행(Ynfier, 3, lingtemaat);
            문자단말.Skriuwe("Exit: "); 문자단말.수쓰기(ôfrin); 문자단말.Skriuwe("\n");
        } else if (Kommando("info")) {
            문자단말.Skriuwe("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Kommando("mem")) {
            문자단말.Skriuwe("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Skriuwe("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(Apparaat.배열사용량());
            문자단말.Skriuwe(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Skriuwe(" / 8 (각 4096바이트)\n");
        } else if (Kommando("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Skriuwe("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Skriuwe("\n");
        } else if (Kommando("free")) {
            if (lingtemaat == 6 && Ynfier[4] == ' ' && Ynfier[5] >= '0' && Ynfier[5] <= '7') {
                문자단말.Skriuwe(기억공간.반환(Ynfier[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Skriuwe("사용법: free 0..7\n");
        } else if (Kommando("echo")) {
            for (int 번호 = 5; 번호 < lingtemaat; 번호++) 문자단말.문자(Ynfier[번호]);
            문자단말.문자(10);
        } else if (Kommando("clear")) 문자단말.지우기();
        else if (Kommando("test")) 핵심.시험();
        else if (Kommando("halt")) {
            문자단말.Skriuwe("HALTED\n");
            Apparaat.정지();
        } else 문자단말.Skriuwe("알 nûmer 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Wearde) {
        if (Wearde == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Wearde == 13;
        if (Wearde == 10 || Wearde == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(Ynfier, lingtemaat, 줄넘침);
            else 처리();
            lingtemaat = 0;
            줄넘침 = false;
            문자단말.Skriuwe(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Wearde == 8 || Wearde == 127) {
            if (lingtemaat > 0) {
                lingtemaat--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Wearde >= 32 && Wearde < 127 && lingtemaat < Ynfier.length) {
            Ynfier[lingtemaat++] = Wearde;
            문자단말.문자(Wearde);
        } else if (Wearde >= 32 && Wearde < 127) 줄넘침 = true;
    }

    static void Start() {
        도움말();
        문자단말.Skriuwe("READY\njkoros> ");
        while (true) {
            int Wearde = 문자단말.직렬읽기();
            if (Wearde < 0) Wearde = kaaiboerd.Lêze();
            if (Wearde >= 0) 받아쓰기(Wearde);
            else { 통신망.확인(); Apparaat.잠시양보(); }
        }
    }
}
