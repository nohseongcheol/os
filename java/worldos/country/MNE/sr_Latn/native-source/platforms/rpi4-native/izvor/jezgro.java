// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 자체 Java 커널의 Pi4 početno_stanje 이식판. Linux/JVM 위에서 실행하지 않는다. */
public final class jezgro {
    static int[] 작업횟수 = new int[3];
    static int[] obaveza_SUM = new int[3];
    static int obaveza_poručiti;
    static int obaveza_greška;
    static int 난수씨 = 17;

    static void verifikovati(boolean stanje, int INDEX) {
        if (!stanje) { 단말.쓰기("FAIL "); 단말.수(INDEX); Tabla.Stani(INDEX); }
    }
    static int grana(int VALUE) {
        switch (VALUE) { case -100: return 7; case 2: return 9; case 1000: return 11; default: return 3; }
    }
    static int 촘촘분기(int VALUE) {
        switch (VALUE) { case 0: return 9; case 1: return 12; case 2: return 17; case 3: return 20; default: return -1; }
    }
    static int[] vratiti_niz(int[] niz_VALUE) { return niz_VALUE; }
    static void 계산시험() {
        int VALUE = 난수씨;
        verifikovati(VALUE * 7 - VALUE == 102 && VALUE / 3 == 5 && VALUE % 3 == 2, 1);
        int 작은수 = 0x80000000, 마이너스 = -1;
        verifikovati(작은수 / 마이너스 == 작은수 && 작은수 % 마이너스 == 0, 2);
        verifikovati(작은수 + 작은수 == 0 && -작은수 == 작은수, 3);
        verifikovati((-VALUE >> 2) == -5 && (-VALUE >>> 2) == 1073741819 && (VALUE << 33) == 34, 4);
        verifikovati((byte)(VALUE * 16) == 16 && (short)65535 == -1 && (char)마이너스 == 65535, 5);
        int[] niz_VALUE = new int[5];
        for (int Loop_INDEX = 0; Loop_INDEX < niz_VALUE.length; Loop_INDEX++) niz_VALUE[Loop_INDEX] = Loop_INDEX * VALUE;
        niz_VALUE[2]++;
        verifikovati(vratiti_niz(niz_VALUE) == niz_VALUE && niz_VALUE[2] == 35 && niz_VALUE[4] == 68, 6);
        verifikovati(grana(VALUE - 117) == 7 && grana(VALUE - 15) == 9 && grana(VALUE) == 3 && 촘촘분기(VALUE - 15) == 17, 7);
        String SMS = "한글 😀";
        verifikovati(SMS.length() == 5 && SMS.charAt(0) == '한' && SMS.charAt(3) == 0xd83d, 8);
        verifikovati(Tabla.CPU_dozvola_nivo() == 1, 9);
        단말.쓰기("JAVA AOT PASS int32/ref64/array/string/switch EL1\n");
    }
    public static void 작업(int INDEX) {
        // YIELD_CPU 전후 lokalni_skup 변수가 보존되는지 검사: 각 작업은 독립된 računar 스택을 쓴다.
        int lokalni_VALUE = INDEX * 100;
        for (int Loop_INDEX = 0; Loop_INDEX < 10; Loop_INDEX++) {
            if (obaveza_poručiti % 2 + 1 != INDEX) obaveza_greška++;
            obaveza_poručiti++;
            lokalni_VALUE += Loop_INDEX + INDEX;
            obaveza_SUM[INDEX] = lokalni_VALUE;
            작업횟수[INDEX]++;
            Tabla.YIELD_CPU();
            if (lokalni_VALUE != obaveza_SUM[INDEX]) obaveza_greška++;
        }
    }
    static void 작업시험() {
        obaveza_poručiti = 0; obaveza_greška = 0;
        작업횟수[1] = 0; 작업횟수[2] = 0;
        verifikovati(Tabla.Create_obaveza(1) == 0 && Tabla.Create_obaveza(2) == 0, 20);
        int rotacija_COUNT = 0;
        while (Tabla.obaveza_Status(1) != 0 || Tabla.obaveza_Status(2) != 0) {
            Tabla.YIELD_CPU();
            verifikovati(++rotacija_COUNT < 100, 21);
        }
        verifikovati(작업횟수[1] == 10 && 작업횟수[2] == 10 && obaveza_poručiti == 20 && obaveza_greška == 0, 22);
        verifikovati(obaveza_SUM[1] == 155 && obaveza_SUM[2] == 265, 23);
        단말.쓰기("TASK PASS two stacks / 20 alternating steps (cooperative)\n");
    }
    static void 사각형(int 가로, int vertikala_pozicija, int Širina, int Visina, int Boja) {
        for (int 세로좌표 = vertikala_pozicija; 세로좌표 < vertikala_pozicija + Visina; 세로좌표++)
            for (int x_koordinata = 가로; x_koordinata < 가로 + Širina; x_koordinata++) Tabla.화면점(x_koordinata, 세로좌표, Boja);
    }
    static void Ekran() {
        if (Tabla.화면준비() == 0) { 단말.쓰기("FRAMEBUFFER unavailable\n"); return; }
        사각형(0, 0, Tabla.화면너비(), Tabla.화면높이(), 0x302018);
        사각형(40, 40, 560, 400, 0xefe8e2);
        사각형(40, 40, 560, 40, 0x905020);
        사각형(60, 110, 240, 140, 0x90b050);
        사각형(320, 110, 260, 140, 0xd0a040);
        사각형(60, 290, 520, 120, 0xd8d0c8);
        단말.쓰기("FRAMEBUFFER PASS "); 단말.수(Tabla.화면너비()); 단말.문자('x');
        단말.수(Tabla.화면높이()); 단말.쓰기(" RGB32 (drawing only)\n");
    }
    static void 씨시험() {
        int KR = Tabla.씨플러스시험();
        verifikovati(KR == 0, 100 + KR);
        단말.쓰기("C++ POSIX-KOR PASS direct Java RAM file API\n");
    }
    static void 사용자시험() {
        verifikovati(Tabla.proveriti_korisnik_program() == 0, 200);
        단말.쓰기("ELF64 REJECT PASS malformed / ABI / bounds / W^X\n");
        int 처음결과 = Tabla.koristiti_korisnik_program(0);
        if (처음결과 != 0) { 단말.쓰기("USER DEMO RESULT "); 단말.수(처음결과); 단말.문자(10); }
        verifikovati(처음결과 == 0, 201);
        단말.쓰기("EL0 C++ PASS constructors / RAII / file / heap / syscall pointers\n");
        int[] 예상 = new int[]{-1001, -1001, -1002, -1001, -1003, -1004, -1001, -1002};
        for (int INDEX = 0; INDEX < 예상.length; INDEX++) {
            단말.쓰기("USER CHECK "); 단말.수(INDEX); 단말.문자(10);
            int KR = Tabla.koristiti_korisnik_program(INDEX + 1);
            if (KR != 예상[INDEX]) { 단말.쓰기("USER RESULT "); 단말.수(KR); 단말.문자(10); }
            verifikovati(KR == 예상[INDEX], 210 + INDEX);
        }
        verifikovati(Tabla.koristiti_korisnik_program(0) == 0, 220);
        단말.쓰기("USER PROTECTION PASS kernel/text/MMIO/stack/NX/privilege/timer; kernel recovered\n");
    }
    static void 통신시험() {
        int KR = Tabla.koristiti_korisnik_program(9);
        if (KR != 0) { 단말.쓰기("UDP RESULT "); 단말.수(KR); 단말.문자(10); }
        verifikovati(KR == 0, 230);
    }
    static void msinfo32_exe() {
        단말.쓰기("Own Java AOT kernel / AArch64 EL1 / Raspberry Pi 4\n");
        단말.쓰기("No Linux kernel. Java subset + MicroPython; no full OpenJDK/CPython/Swing.\n");
        단말.쓰기("EL0 ELF64 / MMU / W^X / SVC ABI v1 / 2-second user deadline\n");
        단말.쓰기("IPv4 TCP/UDP: lwIP over auxiliary UART SLIP; guest FTP. No GENET/Wi-Fi/DNS/TLS yet.\n");
        단말.쓰기("Guest TinyCC and static-subset jaot. No SD filesystem or full OpenJDK/pthread.\n");
    }
    public static void koristiti() {
        단말.쓰기("WorldOS sr_Latn · sr_Latn · 😀\n");
        계산시험();
        씨시험();
        작업시험();
        Ekran();
        사용자시험();
        통신시험();
        단말.쓰기("NATIVE READY\n");
        명령해석기.Izvrši_komanda();
    }
}
