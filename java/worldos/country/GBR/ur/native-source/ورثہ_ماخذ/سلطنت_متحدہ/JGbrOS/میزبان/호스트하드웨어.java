// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package سلطنت_متحدہ.JGbrOS.میزبان;

import java.util.HashMap;
import java.util.Map;
import سلطنت_متحدہ.JGbrOS.کرنیل.ہارڈ_ویئر;

/** 일반 JVM에서 관리 커널을 결정적으로 시험하는 ہارڈ_ویئر 대역이다. */
public final class 호스트하드웨어 implements ہارڈ_ویئر {
    private final Map<Integer, Integer> 포트값 = new HashMap<Integer, Integer>();
    private final StringBuilder 직렬기록 = new StringBuilder();

    @Override
    public void 직렬출력(String مشمول_قدر) {
        직렬기록.append(مشمول_قدر);
        System.out.print(مشمول_قدر);
    }

    @Override
    public int 포트바이트읽기(int 포트번호) {
        Integer قدر = 포트값.get(Integer.valueOf(포트번호));
        return قدر == null ? 0 : قدر.intValue();
    }

    @Override
    public void لکھیں_پورٹ_بائٹ(int 포트번호, int قدر) {
        포트값.put(Integer.valueOf(포트번호), Integer.valueOf(قدر & 0xff));
    }

    @Override
    public void 중앙처리장치멈춤() {
        // میزبان 시험에서는 اگلا_شے 사건을 기다리지 않고 즉시 반환한다.
    }

    public String 직렬기록() {
        return 직렬기록.toString();
    }
}

