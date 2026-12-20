// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Pisać 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] Zapodaće = new int[128];
    static int dołhota = 0;
    static boolean 앞줄복귀 = false;
    static boolean 줄넘침 = false;

    static boolean 명령(String Mjeno) {
        if (dołhota < Mjeno.length()) return false;
        for (int 번호 = 0; 번호 < Mjeno.length(); 번호++)
            if (Zapodaće[번호] != Mjeno.charAt(번호)) return false;
        return dołhota == Mjeno.length() || Zapodaće[Mjeno.length()] == ' ';
    }

    static void Pomoc() {
        문자단말.Pisać("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        문자단말.Pisać("apps | run NAME [ARGS] | net\n");
        문자단말.Pisać("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        문자단말.Pisać("sync (연결된 JKSTORE1 Składować 장치에 Dataja 보존)\n");
    }

    static void 처리() {
        if (dołhota == 0) return;
        if (명령("help")) Pomoc();
        else if (명령("sync")) {
            int Wuslědk = 파일보존.Synchronizować();
            문자단말.Pisać("Sync: "); 문자단말.수쓰기(Wuslědk); 문자단말.문자(10);
        }
        else if (명령("ls")) 주기억파일체계.Lisćina();
        else if (명령("edit")) 주기억파일체계.명령(Zapodaće, 4, dołhota, 0);
        else if (명령("cat")) 주기억파일체계.명령(Zapodaće, 3, dołhota, 1);
        else if (명령("rm")) 주기억파일체계.명령(Zapodaće, 2, dołhota, 2);
        else if (명령("java") || 명령("javac")) {
            int Wuslědk = 실행관리.실행(Zapodaće, 0, dołhota);
            문자단말.Pisać("Exit: "); 문자단말.수쓰기(Wuslědk); 문자단말.문자(10);
        }
        else if (명령("apps")) 실행관리.Lisćina();
        else if (명령("net")) 통신망.상태();
        else if (명령("run")) {
            int Wuslědk = 실행관리.실행(Zapodaće, 3, dołhota);
            문자단말.Pisać("Exit: "); 문자단말.수쓰기(Wuslědk); 문자단말.Pisać("\n");
        } else if (명령("info")) {
            문자단말.Pisać("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (명령("mem")) {
            문자단말.Pisać("위쪽 기억 공간(KiB): "); 문자단말.수쓰기(기억공간.위쪽기억크기());
            문자단말.Pisać("\n배열 동적 기억 공간(byteow): "); 문자단말.수쓰기(grat.배열사용량());
            문자단말.Pisać(" / 262144\n작업 공간 구역: "); 문자단말.수쓰기(기억공간.사용개수());
            문자단말.Pisać(" / 8 (각 4096바이트)\n");
        } else if (명령("alloc")) {
            int 번호 = 기억공간.할당();
            문자단말.Pisać("구역 번호: "); 문자단말.수쓰기(번호); 문자단말.Pisać("\n");
        } else if (명령("free")) {
            if (dołhota == 6 && Zapodaće[4] == ' ' && Zapodaće[5] >= '0' && Zapodaće[5] <= '7') {
                문자단말.Pisać(기억공간.반환(Zapodaće[5] - '0') ? "반환됨\n" : "할당되지 않은 구역\n");
            } else 문자단말.Pisać("사용법: free 0..7\n");
        } else if (명령("echo")) {
            for (int 번호 = 5; 번호 < dołhota; 번호++) 문자단말.문자(Zapodaće[번호]);
            문자단말.문자(10);
        } else if (명령("clear")) 문자단말.Zhašeć();
        else if (명령("test")) 핵심.시험();
        else if (명령("halt")) {
            문자단말.Pisać("HALTED\n");
            grat.정지();
        } else 문자단말.Pisać("알 čisło 없는 명령입니다. help를 입력하세요.\n");
    }

    static void 받아쓰기(int Hódnota) {
        if (Hódnota == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = Hódnota == 13;
        if (Hódnota == 10 || Hódnota == 13) {
            문자단말.문자(10);
            if (주기억파일체계.편집중) 주기억파일체계.편집줄(Zapodaće, dołhota, 줄넘침);
            else 처리();
            dołhota = 0;
            줄넘침 = false;
            문자단말.Pisać(주기억파일체계.편집중 ? "...> " : "jkoros> ");
        } else if (Hódnota == 8 || Hódnota == 127) {
            if (dołhota > 0) {
                dołhota--;
                문자단말.직렬바이트(8); 문자단말.직렬바이트(32); 문자단말.직렬바이트(8);
                문자단말.화면문자(8);
            }
        } else if (Hódnota >= 32 && Hódnota < 127 && dołhota < Zapodaće.length) {
            Zapodaće[dołhota++] = Hódnota;
            문자단말.문자(Hódnota);
        } else if (Hódnota >= 32 && Hódnota < 127) 줄넘침 = true;
    }

    static void 시작() {
        Pomoc();
        문자단말.Pisać("READY\njkoros> ");
        while (true) {
            int Hódnota = 문자단말.직렬읽기();
            if (Hódnota < 0) Hódnota = tastatura.Čitać();
            if (Hódnota >= 0) 받아쓰기(Hódnota);
            else { 통신망.확인(); grat.잠시양보(); }
        }
    }
}
