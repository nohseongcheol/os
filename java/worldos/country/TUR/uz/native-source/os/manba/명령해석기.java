// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 디스크 Yozish 없이 동작하는 작은 직렬/PS2 명령해석기. */
public final class 명령해석기 {
    static int[] Kiritish = new int[128];
    static int uzunlik_VALUE = 0;
    static boolean 앞줄복귀 = false;
    static boolean satr_to_lib_ketish = false;

    static boolean Buyruq(String Nomi) {
        if (uzunlik_VALUE < Nomi.length()) return false;
        for (int INDEX = 0; INDEX < Nomi.length(); INDEX++)
            if (Kiritish[INDEX] != Nomi.charAt(INDEX)) return false;
        return uzunlik_VALUE == Nomi.length() || Kiritish[Nomi.length()] == ' ';
    }

    static void ko_rsatmoq_yordam() {
        SMS_Terminal.Yozish("help | info | mem | alloc | free N | echo TEXT | clear | test | halt\n");
        SMS_Terminal.Yozish("apps | run NAME [ARGS] | net\n");
        SMS_Terminal.Yozish("ls | cat FILE | edit FILE | rm FILE | javac FILE.java | java CLASS [ARGS]\n");
        SMS_Terminal.Yozish("sync (연결된 JKSTORE1 Store_VALUE 장치에 Fayl 보존)\n");
    }

    static void Jarayon_VALUE_kiritish() {
        if (uzunlik_VALUE == 0) return;
        if (Buyruq("help")) ko_rsatmoq_yordam();
        else if (Buyruq("sync")) {
            int o_lchov = 파일보존.sinxronlashtirish();
            SMS_Terminal.Yozish("Sync: "); SMS_Terminal.수쓰기(o_lchov); SMS_Terminal.문자(10);
        }
        else if (Buyruq("ls")) Xotira_fayllar_tizimi.kiritish_Ro_yxat();
        else if (Buyruq("edit")) Xotira_fayllar_tizimi.Buyruq(Kiritish, 4, uzunlik_VALUE, 0);
        else if (Buyruq("cat")) Xotira_fayllar_tizimi.Buyruq(Kiritish, 3, uzunlik_VALUE, 1);
        else if (Buyruq("rm")) Xotira_fayllar_tizimi.Buyruq(Kiritish, 2, uzunlik_VALUE, 2);
        else if (Buyruq("java") || Buyruq("javac")) {
            int o_lchov = 실행관리.bajarmoq_buyruq(Kiritish, 0, uzunlik_VALUE);
            SMS_Terminal.Yozish("Exit: "); SMS_Terminal.수쓰기(o_lchov); SMS_Terminal.문자(10);
        }
        else if (Buyruq("apps")) 실행관리.kiritish_Ro_yxat();
        else if (Buyruq("net")) Tarmoq_Stack.holat_VALUE_e10195a1();
        else if (Buyruq("run")) {
            int o_lchov = 실행관리.bajarmoq_buyruq(Kiritish, 3, uzunlik_VALUE);
            SMS_Terminal.Yozish("Exit: "); SMS_Terminal.수쓰기(o_lchov); SMS_Terminal.Yozish("\n");
        } else if (Buyruq("info")) {
            SMS_Terminal.Yozish("JKOROS: Java AOT / x86 32-bit / embedded subset JVM / polling kernel\n");
        } else if (Buyruq("mem")) {
            SMS_Terminal.Yozish("위쪽 Xotira_VALUE 공간(KiB): "); SMS_Terminal.수쓰기(기억공간.UPPER_Xotira_o_lcham());
            SMS_Terminal.Yozish("\n배열 동적 Xotira_VALUE 공간(bayt_VALUE): "); SMS_Terminal.수쓰기(qurilma_VALUE.ARRAY_foydalanish());
            SMS_Terminal.Yozish(" / 262144\n작업 공간 bo_lim_VALUE_366e0bfa: "); SMS_Terminal.수쓰기(기억공간.사용개수());
            SMS_Terminal.Yozish(" / 8 (각 4096바이트)\n");
        } else if (Buyruq("alloc")) {
            int INDEX = 기억공간.joylashtirmoq_Xotira();
            SMS_Terminal.Yozish("bo_lim_VALUE_366e0bfa INDEX: "); SMS_Terminal.수쓰기(INDEX); SMS_Terminal.Yozish("\n");
        } else if (Buyruq("free")) {
            if (uzunlik_VALUE == 6 && Kiritish[4] == ' ' && Kiritish[5] >= '0' && Kiritish[5] <= '7') {
                SMS_Terminal.Yozish(기억공간.qaytarish_o_lchov(Kiritish[5] - '0') ? "반환됨\n" : "할당되지 않은 bo_lim_VALUE_366e0bfa\n");
            } else SMS_Terminal.Yozish("사용법: free 0..7\n");
        } else if (Buyruq("echo")) {
            for (int INDEX = 5; INDEX < uzunlik_VALUE; INDEX++) SMS_Terminal.문자(Kiritish[INDEX]);
            SMS_Terminal.문자(10);
        } else if (Buyruq("clear")) SMS_Terminal.tozalash_kiritish();
        else if (Buyruq("test")) o_zak.시험();
        else if (Buyruq("halt")) {
            SMS_Terminal.Yozish("HALTED\n");
            qurilma_VALUE.정지();
        } else SMS_Terminal.Yozish("알 수 없는 명령입니다. help를 입력하세요.\n");
    }

    static void qabul_qilish_AND_yozmoq(int VALUE) {
        if (VALUE == 10 && 앞줄복귀) { 앞줄복귀 = false; return; }
        앞줄복귀 = VALUE == 13;
        if (VALUE == 10 || VALUE == 13) {
            SMS_Terminal.문자(10);
            if (Xotira_fayllar_tizimi.편집중) Xotira_fayllar_tizimi.편집줄(Kiritish, uzunlik_VALUE, satr_to_lib_ketish);
            else Jarayon_VALUE_kiritish();
            uzunlik_VALUE = 0;
            satr_to_lib_ketish = false;
            SMS_Terminal.Yozish(Xotira_fayllar_tizimi.편집중 ? "...> " : "jkoros> ");
        } else if (VALUE == 8 || VALUE == 127) {
            if (uzunlik_VALUE > 0) {
                uzunlik_VALUE--;
                SMS_Terminal.직렬바이트(8); SMS_Terminal.직렬바이트(32); SMS_Terminal.직렬바이트(8);
                SMS_Terminal.화면문자(8);
            }
        } else if (VALUE >= 32 && VALUE < 127 && uzunlik_VALUE < Kiritish.length) {
            Kiritish[uzunlik_VALUE++] = VALUE;
            SMS_Terminal.문자(VALUE);
        } else if (VALUE >= 32 && VALUE < 127) satr_to_lib_ketish = true;
    }

    static void Bajarish() {
        ko_rsatmoq_yordam();
        SMS_Terminal.Yozish("READY\njkoros> ");
        while (true) {
            int VALUE = SMS_Terminal.직렬읽기();
            if (VALUE < 0) VALUE = klaviatura.Oʻqish();
            if (VALUE >= 0) qabul_qilish_AND_yozmoq(VALUE);
            else { Tarmoq_Stack.tasdiqlamoq(); qurilma_VALUE.잠시양보(); }
        }
    }
}
