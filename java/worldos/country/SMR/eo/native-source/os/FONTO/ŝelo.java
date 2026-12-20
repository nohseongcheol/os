// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Skribo 없이 동작하는 작은 직렬/PS2 ŝelo. */
public final class ŝelo {
    static int[] Enigo = new int[128];
    static int longo = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Komando(String Nomo) {
        if (longo < Nomo.length()) return false;
        for (int indekso = 0; indekso < Nomo.length(); indekso++)
            if (Enigo[indekso] != Nomo.charAt(indekso)) return false;
        return longo == Nomo.length() || Enigo[Nomo.length()] == ' ';
    }

    static void Helpo() {
        문자단말.Skribo("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Skribo("apps | run NAME [ARGS] | net\n");
        문자단말.Skribo("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Skribo("sync (연결된 JKSTORE1 저장 장치에 Dosiero 보존)\n");
    }

    static void 처리() {
        if (longo == 0) return;
        if (Komando("help")) Helpo();
        else if (Komando("sync")) {
            int rezulto = 파일보존.Sinkronigi();
            문자단말.Skribo("Sync: "); 문자단말.수쓰기(rezulto); 문자단말.문자(10);
        }
        else if (Komando("ls")) 주기억파일체계.listo();
        else if (Komando("edit")) 주기억파일체계.Komando(Enigo, 4, longo, 0);
        else if (Komando("cat")) 주기억파일체계.Komando(Enigo, 3, longo, 1);
        else if (Komando("rm")) 주기억파일체계.Komando(Enigo, 2, longo, 2);
        else if (Komando("java") || Komando("javac")) {
            int rezulto = 실행관리.실행(Enigo, 0, longo);
            문자단말.Skribo("Exit: "); 문자단말.수쓰기(rezulto); 문자단말.문자(10);
        }
        else if (Komando("apps")) 실행관리.listo();
        else if (Komando("net")) 통신망.Stato();
        else if (Komando("run")) {
            int rezulto = 실행관리.실행(Enigo, 3, longo);
            문자단말.Skribo("Exit: "); 문자단말.수쓰기(rezulto); 문자단말.Skribo("\n");
        } else if (Komando("info")) {
            문자단말.Skribo("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Komando("mem")) {
            문자단말.Skribo("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Skribo("\n배열 동적 기억 공간(bitoko): "); 문자단말.수쓰기(aparato.배열사용량());
            문자단말.Skribo(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Skribo(" / 8 (각 4096바이트)\n");
        } else if (Komando("alloc")) {
            int indekso = 기억공간.할당();
            문자단말.Skribo("구역 indekso: "); 문자단말.수쓰기(indekso); 문자단말.Skribo("\n");
        } else if (Komando("free")) {
            if (longo == 6 && Enigo[4] == ' ' && Enigo[5] >= '0' && Enigo[5] <= '7') {
                문자단말.Skribo(기억공간.반환(Enigo[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Skribo("사용법: free 0..7\n");
        } else if (Komando("echo")) {
            for (int indekso = 5; indekso < longo; indekso++) 문자단말.문자(Enigo[indekso]);
            문자단말.문자(10);
        } else if (Komando("clear")) 문자단말.Forigi();
        else if (Komando("test")) 핵심.시험();
        else if (Komando("halt")) {
            문자단말.Skribo("HALTED\n");
            aparato.정지();
        } else 문자단말.Skribo("알 nombro 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Valoro) {
        if (Valoro == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Valoro == 13;
        if (Valoro == 10 || Valoro == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(Enigo, longo, 줄넘침);
            else 처리();
            longo = 0;
            줄넘침 = false;
            문자단말.Skribo(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Valoro == 8 || Valoro == 127) {
            if (longo > 0) {
                longo--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Valoro >= 32 && Valoro < 127 && longo < Enigo.length) {
            Enigo[longo++] = Valoro;
            문자단말.문자(Valoro);
        } else if (Valoro >= 32 && Valoro < 127) 줄넘침 = true;
    }

    static void Ruli() {
        Helpo();
        문자단말.Skribo("READY\njkoros> ");
        while (true) {
            int Valoro = 문자단말.직렬읽기();
            if (Valoro < 0) Valoro = komputila_klavaro.Lego();
            if (Valoro >= 0) 받아쓰기(Valoro);
            else { 통신망.확인(); aparato.잠시양보(); }
        }
    }
}
