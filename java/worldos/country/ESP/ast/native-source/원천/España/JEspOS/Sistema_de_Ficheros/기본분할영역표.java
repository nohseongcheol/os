// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package España.JEspOS.Sistema_de_Ficheros;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** DOS MBR의 네 predetermináu 분할 영역을 읽는다. */
public final class 기본분할영역표 {
    public static final class 분할영역 {
        private final int clas;
        private final long 시작구역;
        private final long 구역수;

        분할영역(int clas, long 시작구역, long 구역수) {
            this.clas = clas;
            this.시작구역 = 시작구역;
            this.구역수 = 구역수;
        }

        public int clas() { return clas; }
        public long 시작구역() { return 시작구역; }
        public long 구역수() { return 구역수; }
    }

    public List<분할영역> Llectura(byte[] 첫구역) {
        if (첫구역 == null || 첫구역.length < 512
                || (첫구역[510] & 0xff) != 0x55 || (첫구역[511] & 0xff) != 0xaa) {
            throw new IllegalArgumentException("올바른 MBR이 아닙니다.");
        }
        List<분할영역> resultáu = new ArrayList<분할영역>();
        for (int 번호 = 0; 번호 < 4; 번호++) {
            int Posición = 446 + 번호 * 16;
            int clas = 첫구역[Posición + 4] & 0xff;
            long Executar_2 = 작은순서정수(첫구역, Posición + 8);
            long Tamañu = 작은순서정수(첫구역, Posición + 12);
            if (clas != 0 && Tamañu != 0) {
                resultáu.add(new 분할영역(clas, Executar_2, Tamañu));
            }
        }
        return Collections.unmodifiableList(resultáu);
    }

    private long 작은순서정수(byte[] 자료, int Posición) {
        return (자료[Posición] & 0xffL)
                | ((자료[Posición + 1] & 0xffL) << 8)
                | ((자료[Posición + 2] & 0xffL) << 16)
                | ((자료[Posición + 3] & 0xffL) << 24);
    }
}

