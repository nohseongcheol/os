// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Scribe 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] 입력 = new int[128];
    static int longitude = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Commando(String Nomine) {
        if (longitude < Nomine.length()) return false;
        for (int 번호 = 0; 번호 < Nomine.length(); 번호++)
            if (입력[번호] != Nomine.charAt(번호)) return false;
        return longitude == Nomine.length() || 입력[Nomine.length()] == ' ';
    }

    static void Adjuta() {
        문자단말.Scribe("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Scribe("apps | run NAME [ARGS] | net\n");
        문자단말.Scribe("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Scribe("sync (연결된 JKSTORE1 Salvar 장치에 File 보존)\n");
    }

    static void 처리() {
        if (longitude == 0) return;
        if (Commando("help")) Adjuta();
        else if (Commando("sync")) {
            int resultato = 파일보존.동기화();
            문자단말.Scribe("Sync: "); 문자단말.수쓰기(resultato); 문자단말.문자(10);
        }
        else if (Commando("ls")) 주기억파일체계.목록();
        else if (Commando("edit")) 주기억파일체계.Commando(입력, 4, longitude, 0);
        else if (Commando("cat")) 주기억파일체계.Commando(입력, 3, longitude, 1);
        else if (Commando("rm")) 주기억파일체계.Commando(입력, 2, longitude, 2);
        else if (Commando("java") || Commando("javac")) {
            int resultato = 실행관리.실행(입력, 0, longitude);
            문자단말.Scribe("Exit: "); 문자단말.수쓰기(resultato); 문자단말.문자(10);
        }
        else if (Commando("apps")) 실행관리.목록();
        else if (Commando("net")) 통신망.상태();
        else if (Commando("run")) {
            int resultato = 실행관리.실행(입력, 3, longitude);
            문자단말.Scribe("Exit: "); 문자단말.수쓰기(resultato); 문자단말.Scribe("\n");
        } else if (Commando("info")) {
            문자단말.Scribe("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Commando("mem")) {
            문자단말.Scribe("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Scribe("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(장치.배열사용량());
            문자단말.Scribe(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Scribe(" / 8 (각 4096바이트)\n");
        } else if (Commando("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Scribe("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Scribe("\n");
        } else if (Commando("free")) {
            if (longitude == 6 && 입력[4] == ' ' && 입력[5] >= '0' && 입력[5] <= '7') {
                문자단말.Scribe(기억공간.반환(입력[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Scribe("사용법: free 0..7\n");
        } else if (Commando("echo")) {
            for (int 번호 = 5; 번호 < longitude; 번호++) 문자단말.문자(입력[번호]);
            문자단말.문자(10);
        } else if (Commando("clear")) 문자단말.Deler();
        else if (Commando("test")) 핵심.시험();
        else if (Commando("halt")) {
            문자단말.Scribe("HALTED\n");
            장치.정지();
        } else 문자단말.Scribe("알 numero 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Valor) {
        if (Valor == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Valor == 13;
        if (Valor == 10 || Valor == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(입력, longitude, 줄넘침);
            else 처리();
            longitude = 0;
            줄넘침 = false;
            문자단말.Scribe(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Valor == 8 || Valor == 127) {
            if (longitude > 0) {
                longitude--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Valor >= 32 && Valor < 127 && longitude < 입력.length) {
            입력[longitude++] = Valor;
            문자단말.문자(Valor);
        } else if (Valor >= 32 && Valor < 127) 줄넘침 = true;
    }

    static void Exeque() {
        Adjuta();
        문자단말.Scribe("READY\njkoros> ");
        while (true) {
            int Valor = 문자단말.직렬읽기();
            if (Valor < 0) Valor = 글쇠판.Lege();
            if (Valor >= 0) 받아쓰기(Valor);
            else { 통신망.확인(); 장치.잠시양보(); }
        }
    }
}
