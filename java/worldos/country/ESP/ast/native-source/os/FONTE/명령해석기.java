// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Escritura 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] Entrada = new int[128];
    static int llonxitú = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Comandu(String Nome) {
        if (llonxitú < Nome.length()) return false;
        for (int 번호 = 0; 번호 < Nome.length(); 번호++)
            if (Entrada[번호] != Nome.charAt(번호)) return false;
        return llonxitú == Nome.length() || Entrada[Nome.length()] == ' ';
    }

    static void Ayuda() {
        문자단말.Escritura("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Escritura("apps | run NAME [ARGS] | net\n");
        문자단말.Escritura("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Escritura("sync (연결된 JKSTORE1 저장 장치에 Ficheru 보존)\n");
    }

    static void 처리() {
        if (llonxitú == 0) return;
        if (Comandu("help")) Ayuda();
        else if (Comandu("sync")) {
            int resultáu = 파일보존.Sincronizar();
            문자단말.Escritura("Sync: "); 문자단말.수쓰기(resultáu); 문자단말.문자(10);
        }
        else if (Comandu("ls")) 주기억파일체계.llista();
        else if (Comandu("edit")) 주기억파일체계.Comandu(Entrada, 4, llonxitú, 0);
        else if (Comandu("cat")) 주기억파일체계.Comandu(Entrada, 3, llonxitú, 1);
        else if (Comandu("rm")) 주기억파일체계.Comandu(Entrada, 2, llonxitú, 2);
        else if (Comandu("java") || Comandu("javac")) {
            int resultáu = 실행관리.실행(Entrada, 0, llonxitú);
            문자단말.Escritura("Exit: "); 문자단말.수쓰기(resultáu); 문자단말.문자(10);
        }
        else if (Comandu("apps")) 실행관리.llista();
        else if (Comandu("net")) 통신망.상태();
        else if (Comandu("run")) {
            int resultáu = 실행관리.실행(Entrada, 3, llonxitú);
            문자단말.Escritura("Exit: "); 문자단말.수쓰기(resultáu); 문자단말.Escritura("\n");
        } else if (Comandu("info")) {
            문자단말.Escritura("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Comandu("mem")) {
            문자단말.Escritura("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Escritura("\n배열 동적 기억 공간(바이트): "); 문자단말.수쓰기(Preséu.배열사용량());
            문자단말.Escritura(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Escritura(" / 8 (각 4096바이트)\n");
        } else if (Comandu("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Escritura("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Escritura("\n");
        } else if (Comandu("free")) {
            if (llonxitú == 6 && Entrada[4] == ' ' && Entrada[5] >= '0' && Entrada[5] <= '7') {
                문자단말.Escritura(기억공간.반환(Entrada[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Escritura("사용법: free 0..7\n");
        } else if (Comandu("echo")) {
            for (int 번호 = 5; 번호 < llonxitú; 번호++) 문자단말.문자(Entrada[번호]);
            문자단말.문자(10);
        } else if (Comandu("clear")) 문자단말.지우기();
        else if (Comandu("test")) 핵심.시험();
        else if (Comandu("halt")) {
            문자단말.Escritura("HALTED\n");
            Preséu.정지();
        } else 문자단말.Escritura("알 수 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Valor) {
        if (Valor == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Valor == 13;
        if (Valor == 10 || Valor == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(Entrada, llonxitú, 줄넘침);
            else 처리();
            llonxitú = 0;
            줄넘침 = false;
            문자단말.Escritura(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Valor == 8 || Valor == 127) {
            if (llonxitú > 0) {
                llonxitú--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Valor >= 32 && Valor < 127 && llonxitú < Entrada.length) {
            Entrada[llonxitú++] = Valor;
            문자단말.문자(Valor);
        } else if (Valor >= 32 && Valor < 127) 줄넘침 = true;
    }

    static void Executar_2() {
        Ayuda();
        문자단말.Escritura("READY\njkoros> ");
        while (true) {
            int Valor = 문자단말.직렬읽기();
            if (Valor < 0) Valor = tecláu.Llectura();
            if (Valor >= 0) 받아쓰기(Valor);
            else { 통신망.확인(); Preséu.잠시양보(); }
        }
    }
}
