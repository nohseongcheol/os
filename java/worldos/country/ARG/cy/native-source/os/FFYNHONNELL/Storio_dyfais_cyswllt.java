// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 첫 IDE 장치의 512바이트 논리 adran_VALUE. 이 계층은 포맷을 만들거나 임의 장치를 지우지 않는다. */
public final class Storio_dyfais_cyswllt {
    static boolean technoleg_gwybodaeth_Ar_gael_9e72441a = false;
    static int[] adran_data = new int[512];
    static void 잠깐기다리기() {
        for (int INDEX = 0; INDEX < 4; INDEX++) dyfais_VALUE.입출력바이트읽기(0x3f6);
    }
    static int 준비기다리기(boolean 자료필요) {
        int Gweithredu_2 = dyfais_VALUE.milieiliad();
        while (dyfais_VALUE.milieiliad() - Gweithredu_2 < 500) {
            int cyflwr_VALUE = dyfais_VALUE.입출력바이트읽기(0x1f7);
            if (cyflwr_VALUE == 0 || cyflwr_VALUE == 255) return -19;
            if ((cyflwr_VALUE & 128) == 0) {
                if ((cyflwr_VALUE & 33) != 0) return -5;
                if (!자료필요 || (cyflwr_VALUE & 8) != 0) return 0;
            }
            dyfais_VALUE.잠시양보();
        }
        return -110;
    }
    static int cais_HTTP(int adran_VALUE, int Gorchymyn) {
        if (adran_VALUE < 0 || adran_VALUE >= 2048) return -22;
        dyfais_VALUE.입출력바이트쓰기(0x3f6, 2); // polling; IDE IRQ 사용 안 함
        dyfais_VALUE.입출력바이트쓰기(0x1f6, 0xe0); 잠깐기다리기();
        int mesur = 준비기다리기(false);
        if (mesur < 0) return mesur;
        dyfais_VALUE.입출력바이트쓰기(0x1f2, 1);
        dyfais_VALUE.입출력바이트쓰기(0x1f3, adran_VALUE & 255);
        dyfais_VALUE.입출력바이트쓰기(0x1f4, (adran_VALUE >>> 8) & 255);
        dyfais_VALUE.입출력바이트쓰기(0x1f5, 0);
        dyfais_VALUE.입출력바이트쓰기(0x1f7, Gorchymyn); 잠깐기다리기();
        return 준비기다리기(true);
    }
    static int Darllen(int adran_VALUE) {
        int mesur = cais_HTTP(adran_VALUE, 0x20);
        if (mesur < 0) return mesur;
        for (int INDEX = 0; INDEX < 256; INDEX++) {
            int VALUE = dyfais_VALUE.입출력짧은수읽기(0x1f0);
            adran_data[INDEX * 2] = VALUE & 255; adran_data[INDEX * 2 + 1] = VALUE >>> 8;
        }
        잠깐기다리기(); return 준비기다리기(false);
    }
    static int Ysgrifennu(int adran_VALUE) {
        if (!technoleg_gwybodaeth_Ar_gael_9e72441a || adran_VALUE < 1 || adran_VALUE > 518) return -19;
        int mesur = cais_HTTP(adran_VALUE, 0x30);
        if (mesur < 0) return mesur;
        for (int INDEX = 0; INDEX < 256; INDEX++)
            dyfais_VALUE.입출력짧은수쓰기(0x1f0, adran_data[INDEX * 2] | adran_data[INDEX * 2 + 1] << 8);
        잠깐기다리기(); return 준비기다리기(false);
    }
    static int 밀어쓰기() {
        if (!technoleg_gwybodaeth_Ar_gael_9e72441a) return -19;
        dyfais_VALUE.입출력바이트쓰기(0x1f7, 0xe7); 잠깐기다리기();
        return 준비기다리기(false);
    }
    static int dosrannu_cyfanrif(int safle) {
        return adran_data[safle] | adran_data[safle + 1] << 8 | adran_data[safle + 2] << 16 | adran_data[safle + 3] << 24;
    }
    static void ysgrifennu_cyfanrif_VALUE(int safle, int VALUE) {
        for (int INDEX = 0; INDEX < 4; INDEX++) adran_data[safle + INDEX] = (VALUE >>> (INDEX * 8)) & 255;
    }
}
