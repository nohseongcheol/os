// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Frañs.JFraOS.Ostiz;

import java.util.HashMap;
import java.util.Map;
import Frañs.JFraOS.핵심.periant;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 periant 대역이다. */
public final class 호스트하드웨어 implements periant {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String Endalc_had) {
        직렬기록.append(Endalc_had);
        System.out.print(Endalc_had);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer Talvoud = 포트값.get(Integer.valueOf(포트번호));
        return Talvoud == null ? 0 : Talvoud.intValue();
    }

    @Override
    public void 포트바이트쓰기(int 포트번호, int Talvoud) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(Talvoud & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // Ostiz 시험에서는 War_lerc_h 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

