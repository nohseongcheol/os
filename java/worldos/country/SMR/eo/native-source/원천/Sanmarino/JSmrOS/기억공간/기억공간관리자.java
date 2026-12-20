// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.기억공간;

import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;

/** 물리 기억공간의 정렬 할당, 해제, 병합을 담당한다. */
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

    public synchronized int 할당(int Amplekso) {
        return 정렬할당(Amplekso, 1);
    }

    public synchronized int 정렬할당(int Amplekso, int 정렬) {
        if (Amplekso <= 0 || 정렬 <= 0 || (정렬 & (정렬 - 1)) != 0) {
            throw new IllegalArgumentException("크기와 정렬이 올바르지 않습니다.");
        }
        for (Map.Entry<Integer, Integer> 항목 : 빈영역.entrySet()) {
            int Ruli = 항목.getKey().intValue();
            int 영역크기 = 항목.getValue().intValue();
            int 정렬시작 = (Ruli + 정렬 - 1) & -정렬;
            int 앞크기 = 정렬시작 - Ruli;
            int 끝크기 = 영역크기 - 앞크기 - Amplekso;
            if (끝크기 < 0) {
                continue;
            }
            빈영역.remove(Integer.valueOf(Ruli));
            if (앞크기 > 0) {
                빈영역.put(Integer.valueOf(Ruli), Integer.valueOf(앞크기));
            }
            if (끝크기 > 0) {
                빈영역.put(Integer.valueOf(정렬시작 + Amplekso), Integer.valueOf(끝크기));
            }
            사용영역.put(Integer.valueOf(정렬시작), Integer.valueOf(Amplekso));
            Arrays.fill(기억공간, 정렬시작, 정렬시작 + Amplekso, (byte) 0);
            return 정렬시작;
        }
        throw new OutOfMemoryError("물리 기억공간이 부족합니다.");
    }

    public synchronized void 해제(int adreso) {
        Integer 크기객체 = 사용영역.remove(Integer.valueOf(adreso));
        if (크기객체 == null) {
            throw new IllegalArgumentException("할당되지 않은 주소입니다.");
        }
        int Ruli = adreso;
        int Amplekso = 크기객체.intValue();
        Map.Entry<Integer, Integer> 앞 = 빈영역.lowerEntry(Integer.valueOf(Ruli));
        if (앞 != null && 앞.getKey().intValue() + 앞.getValue().intValue() == Ruli) {
            Ruli = 앞.getKey().intValue();
            Amplekso += 앞.getValue().intValue();
            빈영역.remove(앞.getKey());
        }
        Map.Entry<Integer, Integer> 뒤 = 빈영역.ceilingEntry(Integer.valueOf(Ruli));
        if (뒤 != null && Ruli + Amplekso == 뒤.getKey().intValue()) {
            Amplekso += 뒤.getValue().intValue();
            빈영역.remove(뒤.getKey());
        }
        빈영역.put(Integer.valueOf(Ruli), Integer.valueOf(Amplekso));
    }

    public synchronized byte 바이트읽기(int adreso) {
        범위확인(adreso, 1);
        return 기억공간[adreso];
    }

    public synchronized void 바이트쓰기(int adreso, byte Valoro) {
        범위확인(adreso, 1);
        기억공간[adreso] = Valoro;
    }

    public synchronized int 전체크기() {
        return 기억공간.length;
    }

    public synchronized int 사용크기() {
        int 합계 = 0;
        for (Integer Amplekso : 사용영역.values()) {
            합계 += Amplekso.intValue();
        }
        return 합계;
    }

    private void 범위확인(int adreso, int Amplekso) {
        if (adreso < 0 || Amplekso < 0 || adreso > 기억공간.length - Amplekso) {
            throw new IndexOutOfBoundsException("기억공간 범위를 벗어났습니다.");
        }
    }
}

