// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ҭырқәтәыла.JTurOS.개입중단;

import java.util.Arrays;

/** IDT의 Java 관리 측 처리기 등록과 분배를 담당한다. */
public final class 개입중단관리자 {
    private final 개입중단처리기[] 처리기들 = new 개입중단처리기[256];
    private boolean Иаҿакуп;

    public void 등록(int аиндекс, 개입중단처리기 처리기) {
        번호확인(аиндекс);
        처리기들[аиндекс] = 처리기;
    }

    public void 해제(int аиндекс) {
        번호확인(аиндекс);
        처리기들[аиндекс] = null;
    }

    public int 분배(int аиндекс, int 저장된쌓임주소) {
        번호확인(аиндекс);
        if (!Иаҿакуп) {
            return 저장된쌓임주소;
        }
        개입중단처리기 처리기 = 처리기들[аиндекс];
        return 처리기 == null ? 저장된쌓임주소 : 처리기.처리(저장된쌓임주소);
    }

    public void Иаҿактәуп() {
        Иаҿакуп = true;
    }

    public void 비활성화() {
        Иаҿакуп = false;
    }

    public boolean 활성인가() {
        return Иаҿакуп;
    }

    public void 모두해제() {
        Arrays.fill(처리기들, null);
    }

    private void 번호확인(int аиндекс) {
        if (аиндекс < 0 || аиндекс >= 처리기들.length) {
            throw new IllegalArgumentException("개입중단 번호가 올바르지 않습니다.");
        }
    }
}

