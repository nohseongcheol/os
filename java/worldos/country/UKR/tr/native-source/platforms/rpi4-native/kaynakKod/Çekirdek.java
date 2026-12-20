// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** Öz Java 커널의 Pi4 başlangıç_durumu 이식판. Linux/JVM 위에서 실행하지 않는다. */
public final class Çekirdek {
    static int[] görevYinelemeleri = new int[3];
    static int[] Görev_SUM = new int[3];
    static int Görev_düzen;
    static int Görev_hata;
    static int rastgele_çekirdek_değer = 17;

    static void doğrulamak(boolean koşul, int Dizin) {
        if (!koşul) { UçbirimGirdiÇıktısı.Yazma("FAIL "); UçbirimGirdiÇıktısı.sayı(Dizin); Pano.Durdur(Dizin); }
    }
    static int dal(int değer) {
        switch (değer) { case -100: return 7; case 2: return 9; case 1000: return 11; default: return 3; }
    }
    static int yoğunDallanma(int değer) {
        switch (değer) { case 0: return 9; case 1: return 12; case 2: return 17; case 3: return 20; default: return -1; }
    }
    static int[] İade_DİZİ(int[] DİZİ_değer) { return DİZİ_değer; }
    static void aritmetiğiSına() {
        int değer = rastgele_çekirdek_değer;
        doğrulamak(değer * 7 - değer == 102 && değer / 3 == 5 && değer % 3 == 2, 1);
        int enKüçükTamsayı = 0x80000000, eksiBir = -1;
        doğrulamak(enKüçükTamsayı / eksiBir == enKüçükTamsayı && enKüçükTamsayı % eksiBir == 0, 2);
        doğrulamak(enKüçükTamsayı + enKüçükTamsayı == 0 && -enKüçükTamsayı == enKüçükTamsayı, 3);
        doğrulamak((-değer >> 2) == -5 && (-değer >>> 2) == 1073741819 && (değer << 33) == 34, 4);
        doğrulamak((byte)(değer * 16) == 16 && (short)65535 == -1 && (char)eksiBir == 65535, 5);
        int[] DİZİ_değer = new int[5];
        for (int Loop_Dizin = 0; Loop_Dizin < DİZİ_değer.length; Loop_Dizin++) DİZİ_değer[Loop_Dizin] = Loop_Dizin * değer;
        DİZİ_değer[2]++;
        doğrulamak(İade_DİZİ(DİZİ_değer) == DİZİ_değer && DİZİ_değer[2] == 35 && DİZİ_değer[4] == 68, 6);
        doğrulamak(dal(değer - 117) == 7 && dal(değer - 15) == 9 && dal(değer) == 3 && yoğunDallanma(değer - 15) == 17, 7);
        String metin = "한글 😀";
        doğrulamak(metin.length() == 5 && metin.charAt(0) == '한' && metin.charAt(3) == 0xd83d, 8);
        doğrulamak(Pano.CPU_izin_düzey() == 1, 9);
        UçbirimGirdiÇıktısı.Yazma("JAVA AOT PASS int32/ref64/array/string/switch EL1\n");
    }
    public static void göreviYap(int Dizin) {
        // ÖDEME_CPU 전후 yerel_Scope 변수가 보존되는지 Denetimler: 각 작업은 독립된 makine 스택을 쓴다.
        int yerel_değer = Dizin * 100;
        for (int Loop_Dizin = 0; Loop_Dizin < 10; Loop_Dizin++) {
            if (Görev_düzen % 2 + 1 != Dizin) Görev_hata++;
            Görev_düzen++;
            yerel_değer += Loop_Dizin + Dizin;
            Görev_SUM[Dizin] = yerel_değer;
            görevYinelemeleri[Dizin]++;
            Pano.ÖDEME_CPU();
            if (yerel_değer != Görev_SUM[Dizin]) Görev_hata++;
        }
    }
    static void test_Tasks() {
        Görev_düzen = 0; Görev_hata = 0;
        görevYinelemeleri[1] = 0; görevYinelemeleri[2] = 0;
        doğrulamak(Pano.açmak_Görev(1) == 0 && Pano.açmak_Görev(2) == 0, 20);
        int döndürme_BAĞ_DEĞ_SAY = 0;
        while (Pano.Görev_Durum(1) != 0 || Pano.Görev_Durum(2) != 0) {
            Pano.ÖDEME_CPU();
            doğrulamak(++döndürme_BAĞ_DEĞ_SAY < 100, 21);
        }
        doğrulamak(görevYinelemeleri[1] == 10 && görevYinelemeleri[2] == 10 && Görev_düzen == 20 && Görev_hata == 0, 22);
        doğrulamak(Görev_SUM[1] == 155 && Görev_SUM[2] == 265, 23);
        UçbirimGirdiÇıktısı.Yazma("TASK PASS two stacks / 20 alternating steps (cooperative)\n");
    }
    static void dikdörtgen(int yatayKonum, int Dikey_konum, int genişliği, int boyu, int renk) {
        for (int Y_koordinat = Dikey_konum; Y_koordinat < Dikey_konum + boyu; Y_koordinat++)
            for (int x_koordinatı = yatayKonum; x_koordinatı < yatayKonum + genişliği; x_koordinatı++) Pano.ekranPikseliYaz(x_koordinatı, Y_koordinat, renk);
    }
    static void ekran() {
        if (Pano.ekranıHazırla() == 0) { UçbirimGirdiÇıktısı.Yazma("FRAMEBUFFER unavailable\n"); return; }
        dikdörtgen(0, 0, Pano.ekranGenişliği(), Pano.ekranYüksekliği(), 0x302018);
        dikdörtgen(40, 40, 560, 400, 0xefe8e2);
        dikdörtgen(40, 40, 560, 40, 0x905020);
        dikdörtgen(60, 110, 240, 140, 0x90b050);
        dikdörtgen(320, 110, 260, 140, 0xd0a040);
        dikdörtgen(60, 290, 520, 120, 0xd8d0c8);
        UçbirimGirdiÇıktısı.Yazma("FRAMEBUFFER PASS "); UçbirimGirdiÇıktısı.sayı(Pano.ekranGenişliği()); UçbirimGirdiÇıktısı.Karakterler('x');
        UçbirimGirdiÇıktısı.sayı(Pano.ekranYüksekliği()); UçbirimGirdiÇıktısı.Yazma(" RGB32 (drawing only)\n");
    }
    static void test_C() {
        int sonuç = Pano.cppSına();
        doğrulamak(sonuç == 0, 100 + sonuç);
        UçbirimGirdiÇıktısı.Yazma("C++ POSIX-KOR PASS direct Java RAM file API\n");
    }
    static void kullanıcıProgramlarınıSına() {
        doğrulamak(Pano.çek_kullanıcı_program() == 0, 200);
        UçbirimGirdiÇıktısı.Yazma("ELF64 REJECT PASS malformed / ABI / bounds / W^X\n");
        int ilkSonuç = Pano.çalıştırma_kullanıcı_program(0);
        if (ilkSonuç != 0) { UçbirimGirdiÇıktısı.Yazma("USER DEMO RESULT "); UçbirimGirdiÇıktısı.sayı(ilkSonuç); UçbirimGirdiÇıktısı.Karakterler(10); }
        doğrulamak(ilkSonuç == 0, 201);
        UçbirimGirdiÇıktısı.Yazma("EL0 C++ PASS constructors / RAII / file / heap / syscall pointers\n");
        int[] beklenenDeğerler = new int[]{-1001, -1001, -1002, -1001, -1003, -1004, -1001, -1002};
        for (int Dizin = 0; Dizin < beklenenDeğerler.length; Dizin++) {
            UçbirimGirdiÇıktısı.Yazma("USER CHECK "); UçbirimGirdiÇıktısı.sayı(Dizin); UçbirimGirdiÇıktısı.Karakterler(10);
            int sonuç = Pano.çalıştırma_kullanıcı_program(Dizin + 1);
            if (sonuç != beklenenDeğerler[Dizin]) { UçbirimGirdiÇıktısı.Yazma("USER RESULT "); UçbirimGirdiÇıktısı.sayı(sonuç); UçbirimGirdiÇıktısı.Karakterler(10); }
            doğrulamak(sonuç == beklenenDeğerler[Dizin], 210 + Dizin);
        }
        doğrulamak(Pano.çalıştırma_kullanıcı_program(0) == 0, 220);
        UçbirimGirdiÇıktısı.Yazma("USER PROTECTION PASS kernel/text/MMIO/stack/NX/privilege/timer; kernel recovered\n");
    }
    static void test_Ağ() {
        int sonuç = Pano.çalıştırma_kullanıcı_program(9);
        if (sonuç != 0) { UçbirimGirdiÇıktısı.Yazma("UDP RESULT "); UçbirimGirdiÇıktısı.sayı(sonuç); UçbirimGirdiÇıktısı.Karakterler(10); }
        doğrulamak(sonuç == 0, 230);
    }
    static void msinfo32_exe() {
        UçbirimGirdiÇıktısı.Yazma("Own Java AOT kernel / AArch64 EL1 / Raspberry Pi 4\n");
        UçbirimGirdiÇıktısı.Yazma("No Linux kernel. Java subset + MicroPython; no full OpenJDK/CPython/Swing.\n");
        UçbirimGirdiÇıktısı.Yazma("EL0 ELF64 / MMU / W^X / SVC ABI v1 / 2-second user deadline\n");
        UçbirimGirdiÇıktısı.Yazma("IPv4 TCP/UDP: lwIP over auxiliary UART SLIP; guest FTP. No GENET/Wi-Fi/DNS/TLS yet.\n");
        UçbirimGirdiÇıktısı.Yazma("Guest TinyCC and static-subset jaot. No SD filesystem or full OpenJDK/pthread.\n");
    }
    public static void çalıştır() {
        UçbirimGirdiÇıktısı.Yazma("WorldOS tr · Merhaba · 😀\n");
        aritmetiğiSına();
        test_C();
        test_Tasks();
        ekran();
        kullanıcıProgramlarınıSına();
        test_Ağ();
        UçbirimGirdiÇıktısı.Yazma("NATIVE READY\n");
        KomutYorumlayıcı.yürütmek_komut();
    }
}
