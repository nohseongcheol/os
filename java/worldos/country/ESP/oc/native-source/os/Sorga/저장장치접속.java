// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 첫 IDE 장치의 512바이트 논리 구역. 이 계층은 포맷을 만들거나 임의 장치를 지우지 않는다. */
public final class 저장장치접속 {
    static boolean 사용가능 = false;
    static int[] 구역자료 = new int[512];
    static void 잠깐기다리기() {
        for (int 번호 = 0; 번호 < 4; 번호++) Aparelh.입출력바이트읽기(0x3f6);
    }
    static int 준비기다리기(boolean 자료필요) {
        int Executar_2 = Aparelh.밀리초();
        while (Aparelh.밀리초() - Executar_2 < 500) {
            int Estat = Aparelh.입출력바이트읽기(0x1f7);
            if (Estat == 0 || Estat == 255) return -19;
            if ((Estat & 128) == 0) {
                if ((Estat & 33) != 0) return -5;
                if (!자료필요 || (Estat & 8) != 0) return 0;
            }
            Aparelh.잠시양보();
        }
        return -110;
    }
    static int 요청(int 구역, int Comanda) {
        if (구역 < 0 || 구역 >= 2048) return -22;
        Aparelh.입출력바이트쓰기(0x3f6, 2); // polling; IDE IRQ 사용 안 함
        Aparelh.입출력바이트쓰기(0x1f6, 0xe0); 잠깐기다리기();
        int resultat = 준비기다리기(false);
        if (resultat < 0) return resultat;
        Aparelh.입출력바이트쓰기(0x1f2, 1);
        Aparelh.입출력바이트쓰기(0x1f3, 구역 & 255);
        Aparelh.입출력바이트쓰기(0x1f4, (구역 >>> 8) & 255);
        Aparelh.입출력바이트쓰기(0x1f5, 0);
        Aparelh.입출력바이트쓰기(0x1f7, Comanda); 잠깐기다리기();
        return 준비기다리기(true);
    }
    static int Lectura(int 구역) {
        int resultat = 요청(구역, 0x20);
        if (resultat < 0) return resultat;
        for (int 번호 = 0; 번호 < 256; 번호++) {
            int Valor = Aparelh.입출력짧은수읽기(0x1f0);
            구역자료[번호 * 2] = Valor & 255; 구역자료[번호 * 2 + 1] = Valor >>> 8;
        }
        잠깐기다리기(); return 준비기다리기(false);
    }
    static int Escritura(int 구역) {
        if (!사용가능 || 구역 < 1 || 구역 > 518) return -19;
        int resultat = 요청(구역, 0x30);
        if (resultat < 0) return resultat;
        for (int 번호 = 0; 번호 < 256; 번호++)
            Aparelh.입출력짧은수쓰기(0x1f0, 구역자료[번호 * 2] | 구역자료[번호 * 2 + 1] << 8);
        잠깐기다리기(); return 준비기다리기(false);
    }
    static int 밀어쓰기() {
        if (!사용가능) return -19;
        Aparelh.입출력바이트쓰기(0x1f7, 0xe7); 잠깐기다리기();
        return 준비기다리기(false);
    }
    static int 정수읽기(int Posicion) {
        return 구역자료[Posicion] | 구역자료[Posicion + 1] << 8 | 구역자료[Posicion + 2] << 16 | 구역자료[Posicion + 3] << 24;
    }
    static void 정수쓰기(int Posicion, int Valor) {
        for (int 번호 = 0; 번호 < 4; 번호++) 구역자료[Posicion + 번호] = (Valor >>> (번호 * 8)) & 255;
    }
}
