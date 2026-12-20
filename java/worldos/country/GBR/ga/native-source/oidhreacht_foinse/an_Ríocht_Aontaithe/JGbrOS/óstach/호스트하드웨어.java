// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package an_Ríocht_Aontaithe.JGbrOS.óstach;

import java.util.HashMap;
import java.util.Map;
import an_Ríocht_Aontaithe.JGbrOS.eithne.crua_earraí;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 crua_earraí 대역이다. */
public final class 호스트하드웨어 implements crua_earraí {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String Inneachar_VALUE) {
        직렬기록.append(Inneachar_VALUE);
        System.out.print(Inneachar_VALUE);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer VALUE = 포트값.get(Integer.valueOf(포트번호));
        return VALUE == null ? 0 : VALUE.intValue();
    }

    @Override
    public void scríobh_port_beart(int 포트번호, int VALUE) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(VALUE & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // óstach 시험에서는 Ar_aghaidh_mír 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

