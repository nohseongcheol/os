// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Asli Java 커널의 Pi4 keadaan_awal 이식판. Linux/JVM 위에서 실행하지 않는다. */
public final class Inti {
    static int[] 작업횟수 = new int[3];
    static int[] tugas_SUM = new int[3];
    static int tugas_urutan;
    static int tugas_kesalahan;
    static int acak_seed = 17;

    static void periksa(boolean kondisi, int INDEX) {
        if (!kondisi) { 단말.Tulis("FAIL "); 단말.수(INDEX); Papan.Hentikan(INDEX); }
    }
    static int cabang(int VALUE) {
        switch (VALUE) { case -100: return 7; case 2: return 9; case 1000: return 11; default: return 3; }
    }
    static int 촘촘분기(int VALUE) {
        switch (VALUE) { case 0: return 9; case 1: return 12; case 2: return 17; case 3: return 20; default: return -1; }
    }
    static int[] kembalikan_ARRAY(int[] ARRAY_VALUE) { return ARRAY_VALUE; }
    static void 계산시험() {
        int VALUE = acak_seed;
        periksa(VALUE * 7 - VALUE == 102 && VALUE / 3 == 5 && VALUE % 3 == 2, 1);
        int 작은수 = 0x80000000, 마이너스 = -1;
        periksa(작은수 / 마이너스 == 작은수 && 작은수 % 마이너스 == 0, 2);
        periksa(작은수 + 작은수 == 0 && -작은수 == 작은수, 3);
        periksa((-VALUE >> 2) == -5 && (-VALUE >>> 2) == 1073741819 && (VALUE << 33) == 34, 4);
        periksa((byte)(VALUE * 16) == 16 && (short)65535 == -1 && (char)마이너스 == 65535, 5);
        int[] ARRAY_VALUE = new int[5];
        for (int Loop_INDEX = 0; Loop_INDEX < ARRAY_VALUE.length; Loop_INDEX++) ARRAY_VALUE[Loop_INDEX] = Loop_INDEX * VALUE;
        ARRAY_VALUE[2]++;
        periksa(kembalikan_ARRAY(ARRAY_VALUE) == ARRAY_VALUE && ARRAY_VALUE[2] == 35 && ARRAY_VALUE[4] == 68, 6);
        periksa(cabang(VALUE - 117) == 7 && cabang(VALUE - 15) == 9 && cabang(VALUE) == 3 && 촘촘분기(VALUE - 15) == 17, 7);
        String teks = "한글 😀";
        periksa(teks.length() == 5 && teks.charAt(0) == '한' && teks.charAt(3) == 0xd83d, 8);
        periksa(Papan.CPU_izin_tingkat() == 1, 9);
        단말.Tulis("JAVA AOT PASS int32/ref64/array/string/switch EL1\n");
    }
    public static void 작업(int INDEX) {
        // YIELD_CPU 전후 lokal_Cakupan 변수가 보존되는지 검사: 각 작업은 독립된 mesin 스택을 쓴다.
        int lokal_VALUE = INDEX * 100;
        for (int Loop_INDEX = 0; Loop_INDEX < 10; Loop_INDEX++) {
            if (tugas_urutan % 2 + 1 != INDEX) tugas_kesalahan++;
            tugas_urutan++;
            lokal_VALUE += Loop_INDEX + INDEX;
            tugas_SUM[INDEX] = lokal_VALUE;
            작업횟수[INDEX]++;
            Papan.YIELD_CPU();
            if (lokal_VALUE != tugas_SUM[INDEX]) tugas_kesalahan++;
        }
    }
    static void 작업시험() {
        tugas_urutan = 0; tugas_kesalahan = 0;
        작업횟수[1] = 0; 작업횟수[2] = 0;
        periksa(Papan.Buat_tugas(1) == 0 && Papan.Buat_tugas(2) == 0, 20);
        int rotasi_COUNT = 0;
        while (Papan.tugas_Status(1) != 0 || Papan.tugas_Status(2) != 0) {
            Papan.YIELD_CPU();
            periksa(++rotasi_COUNT < 100, 21);
        }
        periksa(작업횟수[1] == 10 && 작업횟수[2] == 10 && tugas_urutan == 20 && tugas_kesalahan == 0, 22);
        periksa(tugas_SUM[1] == 155 && tugas_SUM[2] == 265, 23);
        단말.Tulis("TASK PASS two stacks / 20 alternating steps (cooperative)\n");
    }
    static void persegi(int 가로, int Vertikal_posisi, int lebar, int tinggi, int warna) {
        for (int Y_koordinat = Vertikal_posisi; Y_koordinat < Vertikal_posisi + tinggi; Y_koordinat++)
            for (int koordinat_x = 가로; koordinat_x < 가로 + lebar; koordinat_x++) Papan.화면점(koordinat_x, Y_koordinat, warna);
    }
    static void layar() {
        if (Papan.화면준비() == 0) { 단말.Tulis("FRAMEBUFFER unavailable\n"); return; }
        persegi(0, 0, Papan.화면너비(), Papan.화면높이(), 0x302018);
        persegi(40, 40, 560, 400, 0xefe8e2);
        persegi(40, 40, 560, 40, 0x905020);
        persegi(60, 110, 240, 140, 0x90b050);
        persegi(320, 110, 260, 140, 0xd0a040);
        persegi(60, 290, 520, 120, 0xd8d0c8);
        단말.Tulis("FRAMEBUFFER PASS "); 단말.수(Papan.화면너비()); 단말.문자('x');
        단말.수(Papan.화면높이()); 단말.Tulis(" RGB32 (drawing only)\n");
    }
    static void 씨시험() {
        int hasil = Papan.씨플러스시험();
        periksa(hasil == 0, 100 + hasil);
        단말.Tulis("C++ POSIX-KOR PASS direct Java RAM file API\n");
    }
    static void 사용자시험() {
        periksa(Papan.cek_pengguna_apl() == 0, 200);
        단말.Tulis("ELF64 REJECT PASS malformed / ABI / bounds / W^X\n");
        int 처음결과 = Papan.eksekusi_pengguna_apl(0);
        if (처음결과 != 0) { 단말.Tulis("USER DEMO RESULT "); 단말.수(처음결과); 단말.문자(10); }
        periksa(처음결과 == 0, 201);
        단말.Tulis("EL0 C++ PASS constructors / RAII / file / heap / syscall pointers\n");
        int[] 예상 = new int[]{-1001, -1001, -1002, -1001, -1003, -1004, -1001, -1002};
        for (int INDEX = 0; INDEX < 예상.length; INDEX++) {
            단말.Tulis("USER CHECK "); 단말.수(INDEX); 단말.문자(10);
            int hasil = Papan.eksekusi_pengguna_apl(INDEX + 1);
            if (hasil != 예상[INDEX]) { 단말.Tulis("USER RESULT "); 단말.수(hasil); 단말.문자(10); }
            periksa(hasil == 예상[INDEX], 210 + INDEX);
        }
        periksa(Papan.eksekusi_pengguna_apl(0) == 0, 220);
        단말.Tulis("USER PROTECTION PASS kernel/text/MMIO/stack/NX/privilege/timer; kernel recovered\n");
    }
    static void 통신시험() {
        int hasil = Papan.eksekusi_pengguna_apl(9);
        if (hasil != 0) { 단말.Tulis("UDP RESULT "); 단말.수(hasil); 단말.문자(10); }
        periksa(hasil == 0, 230);
    }
    static void msinfo32_exe() {
        단말.Tulis("Own Java AOT kernel / AArch64 EL1 / Raspberry Pi 4\n");
        단말.Tulis("No Linux kernel. Java subset + MicroPython; no full OpenJDK/CPython/Swing.\n");
        단말.Tulis("EL0 ELF64 / MMU / W^X / SVC ABI v1 / 2-second user deadline\n");
        단말.Tulis("IPv4 TCP/UDP: lwIP over auxiliary UART SLIP; guest FTP. No GENET/Wi-Fi/DNS/TLS yet.\n");
        단말.Tulis("Guest TinyCC and static-subset jaot. No SD filesystem or full OpenJDK/pthread.\n");
    }
    public static void jalankan() {
        단말.Tulis("WorldOS id · Halo · 😀\n");
        계산시험();
        씨시험();
        작업시험();
        layar();
        사용자시험();
        통신시험();
        단말.Tulis("NATIVE READY\n");
        PenafsirPerintah.Jalankan_perintah();
    }
}
