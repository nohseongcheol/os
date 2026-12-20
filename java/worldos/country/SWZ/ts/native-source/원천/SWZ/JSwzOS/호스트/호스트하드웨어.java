// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package SWZ.JSwzOS.호스트;

import java.util.HashMap;
import java.util.Map;
import SWZ.JSwzOS.핵심.하드웨어;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 하드웨어 대역이다. */
public final class 호스트하드웨어 implements 하드웨어 {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String Leswi_nga_endzeni) {
        직렬기록.append(Leswi_nga_endzeni);
        System.out.print(Leswi_nga_endzeni);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer Ntikelo = 포트값.get(Integer.valueOf(포트번호));
        return Ntikelo == null ? 0 : Ntikelo.intValue();
    }

    @Override
    public void 포트바이트쓰기(int 포트번호, int Ntikelo) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(Ntikelo & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // 호스트 시험에서는 Landzelaka 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

