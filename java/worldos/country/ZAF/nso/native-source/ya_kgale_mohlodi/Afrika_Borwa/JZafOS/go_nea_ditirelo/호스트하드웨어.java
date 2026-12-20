// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Afrika_Borwa.JZafOS.go_nea_ditirelo;

import java.util.HashMap;
import java.util.Map;
import Afrika_Borwa.JZafOS.khenele.하드웨어;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 하드웨어 대역이다. */
public final class 호스트하드웨어 implements 하드웨어 {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String Diteng_boleng) {
        직렬기록.append(Diteng_boleng);
        System.out.print(Diteng_boleng);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer boleng = 포트값.get(Integer.valueOf(포트번호));
        return boleng == null ? 0 : boleng.intValue();
    }

    @Override
    public void ngwala_phote_paete(int 포트번호, int boleng) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(boleng & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // go_nea_ditirelo 시험에서는 Latelago 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

