// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 자체 Java 커널의 Pi4 초기 이식판. Linux/JVM 위에서 실행하지 않는다. */
public final class 핵심 {
    static int[] 작업횟수 = new int[3];
    static int[] 작업합 = new int[3];
    static int 작업순서;
    static int 작업오류;
    static int 난수씨 = 17;

    static void 확인(boolean Kondiĉo, int indekso) {
        if (!Kondiĉo) { terminalo.Skribo("FAIL "); terminalo.nombro(indekso); 보드.Halti(indekso); }
    }
    static int 분기(int Valoro) {
        switch (Valoro) { case -100: return 7; case 2: return 9; case 1000: return 11; default: return 3; }
    }
    static int 촘촘분기(int Valoro) {
        switch (Valoro) { case 0: return 9; case 1: return 12; case 2: return 17; case 3: return 20; default: return -1; }
    }
    static int[] 배열돌려주기(int[] tabelo) { return tabelo; }
    static void 계산시험() {
        int Valoro = 난수씨;
        확인(Valoro * 7 - Valoro == 102 && Valoro / 3 == 5 && Valoro % 3 == 2, 1);
        int 작은수 = 0x80000000, 마이너스 = -1;
        확인(작은수 / 마이너스 == 작은수 && 작은수 % 마이너스 == 0, 2);
        확인(작은수 + 작은수 == 0 && -작은수 == 작은수, 3);
        확인((-Valoro >> 2) == -5 && (-Valoro >>> 2) == 1073741819 && (Valoro << 33) == 34, 4);
        확인((byte)(Valoro * 16) == 16 && (short)65535 == -1 && (char)마이너스 == 65535, 5);
        int[] tabelo = new int[5];
        for (int 반복자리 = 0; 반복자리 < tabelo.length; 반복자리++) tabelo[반복자리] = 반복자리 * Valoro;
        tabelo[2]++;
        확인(배열돌려주기(tabelo) == tabelo && tabelo[2] == 35 && tabelo[4] == 68, 6);
        확인(분기(Valoro - 117) == 7 && 분기(Valoro - 15) == 9 && 분기(Valoro) == 3 && 촘촘분기(Valoro - 15) == 17, 7);
        String Teksto = "한글 😀";
        확인(Teksto.length() == 5 && Teksto.charAt(0) == '한' && Teksto.charAt(3) == 0xd83d, 8);
        확인(보드.시피유권한() == 1, 9);
        terminalo.Skribo("JAVA AOT PASS int32/ref64/array/string/switch EL1\n");
    }
    public static void 작업(int indekso) {
        // 양보 전후 지역 변수가 보존되는지 검사: 각 작업은 독립된 maŝino 스택을 쓴다.
        int 지역값 = indekso * 100;
        for (int 반복자리 = 0; 반복자리 < 10; 반복자리++) {
            if (작업순서 % 2 + 1 != indekso) 작업오류++;
            작업순서++;
            지역값 += 반복자리 + indekso;
            작업합[indekso] = 지역값;
            작업횟수[indekso]++;
            보드.양보();
            if (지역값 != 작업합[indekso]) 작업오류++;
        }
    }
    static void 작업시험() {
        작업순서 = 0; 작업오류 = 0;
        작업횟수[1] = 0; 작업횟수[2] = 0;
        확인(보드.작업만들기(1) == 0 && 보드.작업만들기(2) == 0, 20);
        int rotaciado = 0;
        while (보드.작업상태(1) != 0 || 보드.작업상태(2) != 0) {
            보드.양보();
            확인(++rotaciado < 100, 21);
        }
        확인(작업횟수[1] == 10 && 작업횟수[2] == 10 && 작업순서 == 20 && 작업오류 == 0, 22);
        확인(작업합[1] == 155 && 작업합[2] == 265, 23);
        terminalo.Skribo("TASK PASS two stacks / 20 alternating steps (cooperative)\n");
    }
    static void ortangulo(int 가로, int 세로, int larĝeco, int alteco, int koloro) {
        for (int 세로좌표 = 세로; 세로좌표 < 세로 + alteco; 세로좌표++)
            for (int 가로좌표 = 가로; 가로좌표 < 가로 + larĝeco; 가로좌표++) 보드.화면점(가로좌표, 세로좌표, koloro);
    }
    static void ekrano() {
        if (보드.화면준비() == 0) { terminalo.Skribo("FRAMEBUFFER unavailable\n"); return; }
        ortangulo(0, 0, 보드.화면너비(), 보드.화면높이(), 0x302018);
        ortangulo(40, 40, 560, 400, 0xefe8e2);
        ortangulo(40, 40, 560, 40, 0x905020);
        ortangulo(60, 110, 240, 140, 0x90b050);
        ortangulo(320, 110, 260, 140, 0xd0a040);
        ortangulo(60, 290, 520, 120, 0xd8d0c8);
        terminalo.Skribo("FRAMEBUFFER PASS "); terminalo.nombro(보드.화면너비()); terminalo.문자('x');
        terminalo.nombro(보드.화면높이()); terminalo.Skribo(" RGB32 (drawing only)\n");
    }
    static void 씨시험() {
        int rezulto = 보드.씨플러스시험();
        확인(rezulto == 0, 100 + rezulto);
        terminalo.Skribo("C++ POSIX-KOR PASS direct Java RAM file API\n");
    }
    static void 사용자시험() {
        확인(보드.사용자검사() == 0, 200);
        terminalo.Skribo("ELF64 REJECT PASS malformed / ABI / bounds / W^X\n");
        int 처음결과 = 보드.사용자실행(0);
        if (처음결과 != 0) { terminalo.Skribo("USER DEMO RESULT "); terminalo.nombro(처음결과); terminalo.문자(10); }
        확인(처음결과 == 0, 201);
        terminalo.Skribo("EL0 C++ PASS constructors / RAII / file / heap / syscall pointers\n");
        int[] 예상 = new int[]{-1001, -1001, -1002, -1001, -1003, -1004, -1001, -1002};
        for (int indekso = 0; indekso < 예상.length; indekso++) {
            terminalo.Skribo("USER CHECK "); terminalo.nombro(indekso); terminalo.문자(10);
            int rezulto = 보드.사용자실행(indekso + 1);
            if (rezulto != 예상[indekso]) { terminalo.Skribo("USER RESULT "); terminalo.nombro(rezulto); terminalo.문자(10); }
            확인(rezulto == 예상[indekso], 210 + indekso);
        }
        확인(보드.사용자실행(0) == 0, 220);
        terminalo.Skribo("USER PROTECTION PASS kernel/text/MMIO/stack/NX/privilege/timer; kernel recovered\n");
    }
    static void 통신시험() {
        int rezulto = 보드.사용자실행(9);
        if (rezulto != 0) { terminalo.Skribo("UDP RESULT "); terminalo.nombro(rezulto); terminalo.문자(10); }
        확인(rezulto == 0, 230);
    }
    static void 정보() {
        terminalo.Skribo("Own Java AOT kernel / AArch64 EL1 / Raspberry Pi 4\n");
        terminalo.Skribo("No Linux kernel. Java subset + MicroPython; no full OpenJDK/CPython/Swing.\n");
        terminalo.Skribo("EL0 ELF64 / MMU / W^X / SVC ABI v1 / 2-second user deadline\n");
        terminalo.Skribo("IPv4 TCP/UDP: lwIP over auxiliary UART SLIP; guest FTP. No GENET/Wi-Fi/DNS/TLS yet.\n");
        terminalo.Skribo("Guest TinyCC and static-subset jaot. No SD filesystem or full OpenJDK/pthread.\n");
    }
    public static void Ruli() {
        terminalo.Skribo("WorldOS eo · eo · 😀\n");
        계산시험();
        씨시험();
        작업시험();
        ekrano();
        사용자시험();
        통신시험();
        terminalo.Skribo("NATIVE READY\n");
        ŝelo.실행();
    }
}
