// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ellan_Vannin.JImnOS.기억공간;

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

    public synchronized int 할당(int Mooadys) {
        return 정렬할당(Mooadys, 1);
    }

    public synchronized int 정렬할당(int Mooadys, int 정렬) {
        if (Mooadys <= 0 || 정렬 <= 0 || (정렬 & (정렬 - 1)) != 0) {
            throw new IllegalArgumentException("크기와 정렬이 올바르지 않습니다.");
        }
        for (Map.Entry<Integer, Integer> 항목 : 빈영역.entrySet()) {
            int Roie = 항목.getKey().intValue();
            int 영역크기 = 항목.getValue().intValue();
            int 정렬시작 = (Roie + 정렬 - 1) & -정렬;
            int 앞크기 = 정렬시작 - Roie;
            int 끝크기 = 영역크기 - 앞크기 - Mooadys;
            if (끝크기 < 0) {
                continue;
            }
            빈영역.remove(Integer.valueOf(Roie));
            if (앞크기 > 0) {
                빈영역.put(Integer.valueOf(Roie), Integer.valueOf(앞크기));
            }
            if (끝크기 > 0) {
                빈영역.put(Integer.valueOf(정렬시작 + Mooadys), Integer.valueOf(끝크기));
            }
            사용영역.put(Integer.valueOf(정렬시작), Integer.valueOf(Mooadys));
            Arrays.fill(기억공간, 정렬시작, 정렬시작 + Mooadys, (byte) 0);
            return 정렬시작;
        }
        throw new OutOfMemoryError("물리 기억공간이 부족합니다.");
    }

    public synchronized void 해제(int 주소) {
        Integer 크기객체 = 사용영역.remove(Integer.valueOf(주소));
        if (크기객체 == null) {
            throw new IllegalArgumentException("할당되지 않은 주소입니다.");
        }
        int Roie = 주소;
        int Mooadys = 크기객체.intValue();
        Map.Entry<Integer, Integer> 앞 = 빈영역.lowerEntry(Integer.valueOf(Roie));
        if (앞 != null && 앞.getKey().intValue() + 앞.getValue().intValue() == Roie) {
            Roie = 앞.getKey().intValue();
            Mooadys += 앞.getValue().intValue();
            빈영역.remove(앞.getKey());
        }
        Map.Entry<Integer, Integer> 뒤 = 빈영역.ceilingEntry(Integer.valueOf(Roie));
        if (뒤 != null && Roie + Mooadys == 뒤.getKey().intValue()) {
            Mooadys += 뒤.getValue().intValue();
            빈영역.remove(뒤.getKey());
        }
        빈영역.put(Integer.valueOf(Roie), Integer.valueOf(Mooadys));
    }

    public synchronized byte 바이트읽기(int 주소) {
        범위확인(주소, 1);
        return 기억공간[주소];
    }

    public synchronized void 바이트쓰기(int 주소, byte 값) {
        범위확인(주소, 1);
        기억공간[주소] = 값;
    }

    public synchronized int 전체크기() {
        return 기억공간.length;
    }

    public synchronized int 사용크기() {
        int 합계 = 0;
        for (Integer Mooadys : 사용영역.values()) {
            합계 += Mooadys.intValue();
        }
        return 합계;
    }

    private void 범위확인(int 주소, int Mooadys) {
        if (주소 < 0 || Mooadys < 0 || 주소 > 기억공간.length - Mooadys) {
            throw new IndexOutOfBoundsException("기억공간 범위를 벗어났습니다.");
        }
    }
}

