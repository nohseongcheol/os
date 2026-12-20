// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Escritura 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] Entrada = new int[128];
    static int longor = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean Comanda(String Nom) {
        if (longor < Nom.length()) return false;
        for (int 번호 = 0; 번호 < Nom.length(); 번호++)
            if (Entrada[번호] != Nom.charAt(번호)) return false;
        return longor == Nom.length() || Entrada[Nom.length()] == ' ';
    }

    static void Ajudatz() {
        문자단말.Escritura("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Escritura("apps | run NAME [ARGS] | net\n");
        문자단말.Escritura("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Escritura("sync (연결된 JKSTORE1 Sauva 장치에 Fichièr 보존)\n");
    }

    static void 처리() {
        if (longor == 0) return;
        if (Comanda("help")) Ajudatz();
        else if (Comanda("sync")) {
            int resultat = 파일보존.Sincronizar();
            문자단말.Escritura("Sync: "); 문자단말.수쓰기(resultat); 문자단말.문자(10);
        }
        else if (Comanda("ls")) 주기억파일체계.Lista();
        else if (Comanda("edit")) 주기억파일체계.Comanda(Entrada, 4, longor, 0);
        else if (Comanda("cat")) 주기억파일체계.Comanda(Entrada, 3, longor, 1);
        else if (Comanda("rm")) 주기억파일체계.Comanda(Entrada, 2, longor, 2);
        else if (Comanda("java") || Comanda("javac")) {
            int resultat = 실행관리.실행(Entrada, 0, longor);
            문자단말.Escritura("Exit: "); 문자단말.수쓰기(resultat); 문자단말.문자(10);
        }
        else if (Comanda("apps")) 실행관리.Lista();
        else if (Comanda("net")) 통신망.Estat();
        else if (Comanda("run")) {
            int resultat = 실행관리.실행(Entrada, 3, longor);
            문자단말.Escritura("Exit: "); 문자단말.수쓰기(resultat); 문자단말.Escritura("\n");
        } else if (Comanda("info")) {
            문자단말.Escritura("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Comanda("mem")) {
            문자단말.Escritura("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Escritura("\n배열 동적 기억 공간(octets): "); 문자단말.수쓰기(Aparelh.배열사용량());
            문자단말.Escritura(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Escritura(" / 8 (각 4096바이트)\n");
        } else if (Comanda("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Escritura("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Escritura("\n");
        } else if (Comanda("free")) {
            if (longor == 6 && Entrada[4] == ' ' && Entrada[5] >= '0' && Entrada[5] <= '7') {
                문자단말.Escritura(기억공간.반환(Entrada[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Escritura("사용법: free 0..7\n");
        } else if (Comanda("echo")) {
            for (int 번호 = 5; 번호 < longor; 번호++) 문자단말.문자(Entrada[번호]);
            문자단말.문자(10);
        } else if (Comanda("clear")) 문자단말.지우기();
        else if (Comanda("test")) 핵심.시험();
        else if (Comanda("halt")) {
            문자단말.Escritura("HALTED\n");
            Aparelh.정지();
        } else 문자단말.Escritura("알 수 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Valor) {
        if (Valor == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Valor == 13;
        if (Valor == 10 || Valor == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(Entrada, longor, 줄넘침);
            else 처리();
            longor = 0;
            줄넘침 = false;
            문자단말.Escritura(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Valor == 8 || Valor == 127) {
            if (longor > 0) {
                longor--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Valor >= 32 && Valor < 127 && longor < Entrada.length) {
            Entrada[longor++] = Valor;
            문자단말.문자(Valor);
        } else if (Valor >= 32 && Valor < 127) 줄넘침 = true;
    }

    static void Executar_2() {
        Ajudatz();
        문자단말.Escritura("READY\njkoros> ");
        while (true) {
            int Valor = 문자단말.직렬읽기();
            if (Valor < 0) Valor = clavièr.Lectura();
            if (Valor >= 0) 받아쓰기(Valor);
            else { 통신망.확인(); Aparelh.잠시양보(); }
        }
    }
}
