// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nimska.JDeuOS.기억공간;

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

    public synchronized int 할당(int Wjelikosć_byte) {
        return 정렬할당(Wjelikosć_byte, 1);
    }

    public synchronized int 정렬할당(int Wjelikosć_byte, int 정렬) {
        if (Wjelikosć_byte <= 0 || 정렬 <= 0 || (정렬 & (정렬 - 1)) != 0) {
            throw new IllegalArgumentException("크기와 정렬이 올바르지 않습니다.");
        }
        for (Map.Entry<Integer, Integer> 항목 : 빈영역.entrySet()) {
            int 시작 = 항목.getKey().intValue();
            int 영역크기 = 항목.getValue().intValue();
            int 정렬시작 = (시작 + 정렬 - 1) & -정렬;
            int 앞크기 = 정렬시작 - 시작;
            int 끝크기 = 영역크기 - 앞크기 - Wjelikosć_byte;
            if (끝크기 < 0) {
                continue;
            }
            빈영역.remove(Integer.valueOf(시작));
            if (앞크기 > 0) {
                빈영역.put(Integer.valueOf(시작), Integer.valueOf(앞크기));
            }
            if (끝크기 > 0) {
                빈영역.put(Integer.valueOf(정렬시작 + Wjelikosć_byte), Integer.valueOf(끝크기));
            }
            사용영역.put(Integer.valueOf(정렬시작), Integer.valueOf(Wjelikosć_byte));
            Arrays.fill(기억공간, 정렬시작, 정렬시작 + Wjelikosć_byte, (byte) 0);
            return 정렬시작;
        }
        throw new OutOfMemoryError("물리 기억공간이 부족합니다.");
    }

    public synchronized void 해제(int Adresa) {
        Integer 크기객체 = 사용영역.remove(Integer.valueOf(Adresa));
        if (크기객체 == null) {
            throw new IllegalArgumentException("할당되지 않은 주소입니다.");
        }
        int 시작 = Adresa;
        int Wjelikosć_byte = 크기객체.intValue();
        Map.Entry<Integer, Integer> 앞 = 빈영역.lowerEntry(Integer.valueOf(시작));
        if (앞 != null && 앞.getKey().intValue() + 앞.getValue().intValue() == 시작) {
            시작 = 앞.getKey().intValue();
            Wjelikosć_byte += 앞.getValue().intValue();
            빈영역.remove(앞.getKey());
        }
        Map.Entry<Integer, Integer> 뒤 = 빈영역.ceilingEntry(Integer.valueOf(시작));
        if (뒤 != null && 시작 + Wjelikosć_byte == 뒤.getKey().intValue()) {
            Wjelikosć_byte += 뒤.getValue().intValue();
            빈영역.remove(뒤.getKey());
        }
        빈영역.put(Integer.valueOf(시작), Integer.valueOf(Wjelikosć_byte));
    }

    public synchronized byte 바이트읽기(int Adresa) {
        범위확인(Adresa, 1);
        return 기억공간[Adresa];
    }

    public synchronized void 바이트쓰기(int Adresa, byte Gódnota) {
        범위확인(Adresa, 1);
        기억공간[Adresa] = Gódnota;
    }

    public synchronized int 전체크기() {
        return 기억공간.length;
    }

    public synchronized int 사용크기() {
        int 합계 = 0;
        for (Integer Wjelikosć_byte : 사용영역.values()) {
            합계 += Wjelikosć_byte.intValue();
        }
        return 합계;
    }

    private void 범위확인(int Adresa, int Wjelikosć_byte) {
        if (Adresa < 0 || Wjelikosć_byte < 0 || Adresa > 기억공간.length - Wjelikosć_byte) {
            throw new IndexOutOfBoundsException("기억공간 범위를 벗어났습니다.");
        }
    }
}

