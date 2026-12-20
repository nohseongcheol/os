// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Italiano.Java.Caratteri;

/** 다른 언어가 표준 출력으로 결과를 받을 numero 있는 작은 Java punto_di_ingresso. */
public final class ComandiDiTesto {
    public static void main(String[] argomenti) {
        if (argomenti.length != 1) {
            System.err.println("사용법: ComandiDiTesto stringa_VALORE");
            System.exit(2);
        }
        System.out.println(Caratteri.punto_di_codice_CONTA_NUMERI(argomenti[0]));
    }
}
