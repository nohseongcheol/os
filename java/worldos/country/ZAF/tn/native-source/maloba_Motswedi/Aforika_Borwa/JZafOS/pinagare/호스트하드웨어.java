// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Aforika_Borwa.JZafOS.pinagare;

import java.util.HashMap;
import java.util.Map;
import Aforika_Borwa.JZafOS.Khenele.하드웨어;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 하드웨어 대역이다. */
public final class 호스트하드웨어 implements 하드웨어 {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String Diteng_Boleng) {
        직렬기록.append(Diteng_Boleng);
        System.out.print(Diteng_Boleng);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer Boleng = 포트값.get(Integer.valueOf(포트번호));
        return Boleng == null ? 0 : Boleng.intValue();
    }

    @Override
    public void kwala_gorogisetsa_baete(int 포트번호, int Boleng) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(Boleng & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // pinagare 시험에서는 E_e_Latelang 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

