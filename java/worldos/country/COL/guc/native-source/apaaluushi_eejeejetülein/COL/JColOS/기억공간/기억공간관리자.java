// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package COL.JColOS.기억공간;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

/** 물리 기억공간의 aliniaajaa_ajutuu 할당, 해제, 병합을 담당한다. */
public final class 기억공간관리자 {
    private final byte[] 기억공간;
    private final TreeMap<Integer, Integer> 빈영역 = new TreeMap<Integer, Integer>();
    private final TreeMap<Integer, Integer> 사용영역 = new TreeMap<Integer, Integer>();

    public 기억공간관리자(int 전체크기) {
        if (전체크기 < 8192) {
            throw new IllegalArgumentException("기억공간이 너무 작습니다.");
        }
        기억공간 = new byte[전체크기];
        빈영역.put(Integer.valueOf(4096), Integer.valueOf(전체크기 - 4096));
    }

    public synchronized int 할당(int Ajaꞌapüin) {
        return 정렬할당(Ajaꞌapüin, 1);
    }

    public synchronized int 정렬할당(int Ajaꞌapüin, int aliniaajaa_ajutuu) {
        if (Ajaꞌapüin <= 0 || aliniaajaa_ajutuu <= 0 || (aliniaajaa_ajutuu & (aliniaajaa_ajutuu - 1)) != 0) {
            throw new IllegalArgumentException("크기와 정렬이 올바르지 않습니다.");
        }
        for (Map.Entry<Integer, Integer> ekeroliaa_ajutuu : 빈영역.entrySet()) {
            int 시작 = ekeroliaa_ajutuu.getKey().intValue();
            int 영역크기 = ekeroliaa_ajutuu.getValue().intValue();
            int 정렬시작 = (시작 + aliniaajaa_ajutuu - 1) & -aliniaajaa_ajutuu;
            int 앞크기 = 정렬시작 - 시작;
            int 끝크기 = 영역크기 - 앞크기 - Ajaꞌapüin;
            if (끝크기 < 0) {
                continue;
            }
            빈영역.remove(Integer.valueOf(시작));
            if (앞크기 > 0) {
                빈영역.put(Integer.valueOf(시작), Integer.valueOf(앞크기));
            }
            if (끝크기 > 0) {
                빈영역.put(Integer.valueOf(정렬시작 + Ajaꞌapüin), Integer.valueOf(끝크기));
            }
            사용영역.put(Integer.valueOf(정렬시작), Integer.valueOf(Ajaꞌapüin));
            Arrays.fill(기억공간, 정렬시작, 정렬시작 + Ajaꞌapüin, (byte) 0);
            return 정렬시작;
        }
        throw new OutOfMemoryError("물리 기억공간이 부족합니다.");
    }

    public synchronized void 해제(int ejepüsee) {
        Integer 크기객체 = 사용영역.remove(Integer.valueOf(ejepüsee));
        if (크기객체 == null) {
            throw new IllegalArgumentException("할당되지 않은 주소입니다.");
        }
        int 시작 = ejepüsee;
        int Ajaꞌapüin = 크기객체.intValue();
        Map.Entry<Integer, Integer> 앞 = 빈영역.lowerEntry(Integer.valueOf(시작));
        if (앞 != null && 앞.getKey().intValue() + 앞.getValue().intValue() == 시작) {
            시작 = 앞.getKey().intValue();
            Ajaꞌapüin += 앞.getValue().intValue();
            빈영역.remove(앞.getKey());
        }
        Map.Entry<Integer, Integer> 뒤 = 빈영역.ceilingEntry(Integer.valueOf(시작));
        if (뒤 != null && 시작 + Ajaꞌapüin == 뒤.getKey().intValue()) {
            Ajaꞌapüin += 뒤.getValue().intValue();
            빈영역.remove(뒤.getKey());
        }
        빈영역.put(Integer.valueOf(시작), Integer.valueOf(Ajaꞌapüin));
    }

    public synchronized byte 바이트읽기(int ejepüsee) {
        범위확인(ejepüsee, 1);
        return 기억공간[ejepüsee];
    }

    public synchronized void ashajaa_waai_ajutuu(int ejepüsee, byte ajutuu) {
        범위확인(ejepüsee, 1);
        기억공간[ejepüsee] = ajutuu;
    }

    public synchronized int 전체크기() {
        return 기억공간.length;
    }

    public synchronized int 사용크기() {
        int 합계 = 0;
        for (Integer Ajaꞌapüin : 사용영역.values()) {
            합계 += Ajaꞌapüin.intValue();
        }
        return 합계;
    }

    private void 범위확인(int ejepüsee, int Ajaꞌapüin) {
        if (ejepüsee < 0 || Ajaꞌapüin < 0 || ejepüsee > 기억공간.length - Ajaꞌapüin) {
            throw new IndexOutOfBoundsException("기억공간 범위를 벗어났습니다.");
        }
    }
}

