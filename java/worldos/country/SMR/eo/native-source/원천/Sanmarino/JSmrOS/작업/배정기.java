// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.작업;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import Sanmarino.JSmrOS.기억공간.쪽관리자;
import Sanmarino.JSmrOS.Dosiersistemo.파일서술자표;

/** 과정 식별자와 라운드로빈 준비 대기열을 관리한다. */
public final class 배정기 {
    private final 쪽관리자 쪽관리;
    private final Map<Integer, 과정> 과정들 = new HashMap<Integer, 과정>();
    private final Queue<과정> 준비대기열 = new ArrayDeque<과정>();
    private int 다음식별자 = 1;

    public 배정기(쪽관리자 쪽관리) {
        this.쪽관리 = 쪽관리;
    }

    public 과정 첫과정(파일서술자표 파일서술자) {
        과정 새과정 = new 과정(식별자할당(), 0, 쪽관리.새주소공간(), 파일서술자);
        과정들.put(Integer.valueOf(새과정.식별자()), 새과정);
        준비대기열.offer(새과정);
        return 새과정;
    }

    public 과정 복제(과정 부모) {
        과정 자식 = new 과정(
                식별자할당(),
                부모.식별자(),
                쪽관리.쓰기시복사복제(부모.주소공간()),
                부모.파일서술자().복제());
        자식.프로그램끝설정(부모.프로그램끝());
        과정들.put(Integer.valueOf(자식.식별자()), 자식);
        준비대기열.offer(자식);
        return 자식;
    }

    public 과정 다음과정() {
        int 검사수 = 준비대기열.size();
        for (int indekso = 0; indekso < 검사수; indekso++) {
            과정 Antaŭen = 준비대기열.poll();
            if (Antaŭen != null && (Antaŭen.Stato() == 과정상태.준비 || Antaŭen.Stato() == 과정상태.실행)) {
                Antaŭen.상태설정(과정상태.실행);
                준비대기열.offer(Antaŭen);
                return Antaŭen;
            }
        }
        return null;
    }

    public int 자식기다리기(과정 부모, int 자식식별자, boolean 기다리지않음) {
        for (과정 kandidato : 과정들.values()) {
            if (kandidato.부모식별자() != 부모.식별자()) {
                continue;
            }
            if (자식식별자 > 0 && kandidato.식별자() != 자식식별자) {
                continue;
            }
            if (kandidato.Stato() == 과정상태.종료) {
                int rezulto = (kandidato.종료값() & 0xff) << 8;
                과정들.remove(Integer.valueOf(kandidato.식별자()));
                return rezulto;
            }
            return 기다리지않음 ? 0 : -11;
        }
        return -10;
    }

    public 과정 과정찾기(int 식별자) {
        return 과정들.get(Integer.valueOf(식별자));
    }

    private int 식별자할당() {
        return 다음식별자++;
    }
}
