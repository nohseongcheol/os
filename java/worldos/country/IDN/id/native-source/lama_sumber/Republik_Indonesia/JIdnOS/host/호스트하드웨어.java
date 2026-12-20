// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Republik_Indonesia.JIdnOS.host;

import java.util.HashMap;
import java.util.Map;
import Republik_Indonesia.JIdnOS.Inti.perangkat_keras;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 perangkat_keras 대역이다. */
public final class 호스트하드웨어 implements perangkat_keras {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String Isi_VALUE) {
        직렬기록.append(Isi_VALUE);
        System.out.print(Isi_VALUE);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer VALUE = 포트값.get(Integer.valueOf(포트번호));
        return VALUE == null ? 0 : VALUE.intValue();
    }

    @Override
    public void tulis_port_byte(int 포트번호, int VALUE) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(VALUE & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // host 시험에서는 Berikutnya_item 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

