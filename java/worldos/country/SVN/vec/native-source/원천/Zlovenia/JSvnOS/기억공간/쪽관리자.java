// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Zlovenia.JSvnOS.기억공간;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** 4 KiB Pàjina 연결과 쓰기 시 복사를 제공한다. */
public final class 쪽관리자 {
    public static final int 쪽크기 = 4096;

    private static final class Pàjina {
        private byte[] 자료 = new byte[쪽크기];
        private int 참조수 = 1;
        private boolean 쓰기가능 = true;
        private boolean 쓰기시복사;
    }

    public static final class 주소공간 {
        private final Map<Integer, Pàjina> 쪽표 = new HashMap<Integer, Pàjina>();
    }

    public 주소공간 새주소공간() {
        return new 주소공간();
    }

    public void 쪽연결(주소공간 공간, int 가상주소, boolean 쓰기가능) {
        int 번호 = 쪽번호(가상주소);
        Pàjina 새쪽 = new Pàjina();
        새쪽.쓰기가능 = 쓰기가능;
        공간.쪽표.put(Integer.valueOf(번호), 새쪽);
    }

    public 주소공간 쓰기시복사복제(주소공간 원본) {
        주소공간 복제본 = new 주소공간();
        for (Map.Entry<Integer, Pàjina> 항목 : 원본.쪽표.entrySet()) {
            Pàjina 공유쪽 = 항목.getValue();
            공유쪽.참조수++;
            if (공유쪽.쓰기가능) {
                공유쪽.쓰기가능 = false;
                공유쪽.쓰기시복사 = true;
            }
            복제본.쪽표.put(항목.getKey(), 공유쪽);
        }
        return 복제본;
    }

    public byte 바이트읽기(주소공간 공간, int 가상주소) {
        Pàjina Destinasion = 쪽찾기(공간, 가상주소);
        return Destinasion.자료[Math.floorMod(가상주소, 쪽크기)];
    }

    public void 바이트쓰기(주소공간 공간, int 가상주소, byte Vałore) {
        int 번호 = 쪽번호(가상주소);
        Pàjina Destinasion = 쪽찾기(공간, 가상주소);
        if (!Destinasion.쓰기가능) {
            if (!Destinasion.쓰기시복사) {
                throw new IllegalStateException("읽기 전용 쪽입니다.");
            }
            Destinasion = 개인쪽만들기(공간, 번호, Destinasion);
        }
        Destinasion.자료[Math.floorMod(가상주소, 쪽크기)] = Vałore;
    }

    public void 범위개인쓰기(주소공간 공간, int 시작주소, int Dimension_in_byte) {
        if (Dimension_in_byte < 0) {
            throw new IllegalArgumentException("크기가 음수입니다.");
        }
        int 끝주소 = Math.addExact(시작주소, Dimension_in_byte);
        for (int Indariso = 시작주소; Indariso < 끝주소; Indariso = (쪽번호(Indariso) + 1) * 쪽크기) {
            int 번호 = 쪽번호(Indariso);
            Pàjina Destinasion = 쪽찾기(공간, Indariso);
            if (Destinasion.쓰기시복사) {
                개인쪽만들기(공간, 번호, Destinasion);
            } else {
                Destinasion.쓰기가능 = true;
            }
        }
    }

    public void 범위쓰기(주소공간 공간, int 시작주소, byte[] 자료) {
        for (int 번호 = 0; 번호 < 자료.length; 번호++) {
            바이트쓰기(공간, 시작주소 + 번호, 자료[번호]);
        }
    }

    private Pàjina 개인쪽만들기(주소공간 공간, int 번호, Pàjina 공유쪽) {
        Pàjina 개인쪽 = new Pàjina();
        개인쪽.자료 = Arrays.copyOf(공유쪽.자료, 공유쪽.자료.length);
        개인쪽.쓰기가능 = true;
        개인쪽.쓰기시복사 = false;
        공유쪽.참조수--;
        공간.쪽표.put(Integer.valueOf(번호), 개인쪽);
        return 개인쪽;
    }

    private Pàjina 쪽찾기(주소공간 공간, int Indariso) {
        Pàjina Destinasion = 공간.쪽표.get(Integer.valueOf(쪽번호(Indariso)));
        if (Destinasion == null) {
            throw new IllegalStateException("연결되지 않은 가상 주소입니다.");
        }
        return Destinasion;
    }

    private int 쪽번호(int Indariso) {
        if (Indariso < 0) {
            throw new IllegalArgumentException("주소가 음수입니다.");
        }
        return Indariso / 쪽크기;
    }
}

