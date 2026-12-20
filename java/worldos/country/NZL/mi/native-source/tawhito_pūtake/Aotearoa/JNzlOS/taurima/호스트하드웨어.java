// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Aotearoa.JNzlOS.taurima;

import java.util.HashMap;
import java.util.Map;
import Aotearoa.JNzlOS.kākano.pūmārō;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 pūmārō 대역이다. */
public final class 호스트하드웨어 implements pūmārō {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String Ihirangi_uara) {
        직렬기록.append(Ihirangi_uara);
        System.out.print(Ihirangi_uara);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer uara = 포트값.get(Integer.valueOf(포트번호));
        return uara == null ? 0 : uara.intValue();
    }

    @Override
    public void tuhi_kawe_paita(int 포트번호, int uara) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(uara & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // taurima 시험에서는 Panuku_tuemi 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

