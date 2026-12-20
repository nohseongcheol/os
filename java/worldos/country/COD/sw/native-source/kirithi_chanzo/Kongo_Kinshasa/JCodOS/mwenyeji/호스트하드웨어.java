// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Kongo_Kinshasa.JCodOS.mwenyeji;

import java.util.HashMap;
import java.util.Map;
import Kongo_Kinshasa.JCodOS.kiini.maunzi_ngumu;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 maunzi_ngumu 대역이다. */
public final class 호스트하드웨어 implements maunzi_ngumu {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String maudhui_thamani) {
        직렬기록.append(maudhui_thamani);
        System.out.print(maudhui_thamani);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer thamani = 포트값.get(Integer.valueOf(포트번호));
        return thamani == null ? 0 : thamani.intValue();
    }

    @Override
    public void andika_kituo_baiti(int 포트번호, int thamani) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(thamani & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // mwenyeji 시험에서는 Mbele 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

