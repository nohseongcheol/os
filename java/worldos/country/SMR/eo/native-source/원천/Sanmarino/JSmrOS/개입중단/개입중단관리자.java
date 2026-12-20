// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Sanmarino.JSmrOS.개입중단;

import java.util.Arrays;

/** IDT의 Java 관리 측 처리기 등록과 분배를 담당한다. */
public final class 개입중단관리자 {
    private final 개입중단처리기[] 처리기들 = new 개입중단처리기[256];
    private boolean Aktive;

    public void 등록(int indekso, 개입중단처리기 처리기) {
        번호확인(indekso);
        처리기들[indekso] = 처리기;
    }

    public void 해제(int indekso) {
        번호확인(indekso);
        처리기들[indekso] = null;
    }

    public int 분배(int indekso, int 저장된쌓임주소) {
        번호확인(indekso);
        if (!Aktive) {
            return 저장된쌓임주소;
        }
        개입중단처리기 처리기 = 처리기들[indekso];
        return 처리기 == null ? 저장된쌓임주소 : 처리기.처리(저장된쌓임주소);
    }

    public void Ŝalti() {
        Aktive = true;
    }

    public void 비활성화() {
        Aktive = false;
    }

    public boolean 활성인가() {
        return Aktive;
    }

    public void 모두해제() {
        Arrays.fill(처리기들, null);
    }

    private void 번호확인(int indekso) {
        if (indekso < 0 || indekso >= 처리기들.length) {
            throw new IllegalArgumentException("개입중단 번호가 올바르지 않습니다.");
        }
    }
}

