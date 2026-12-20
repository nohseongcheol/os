// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** экран(畫面): 부팅 때 선택한 크기의 자체 ҳаста_қимат RGB32 프레임버퍼. */
public final class экран {
    private экран() {}
    public static int бар() { int қимат = ҳаста_қимат.화면너비(); if (қимат < 0) throw new 상태예외("프레임버퍼 없음"); return қимат; }
    public static int баландӣ() { int қимат = ҳаста_қимат.화면높이(); if (қимат < 0) throw new 상태예외("프레임버퍼 없음"); return қимат; }
    public static void росткунҷа(int 가로, int 세로, int 폭, int баландӣ, int ранг) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || баландӣ < 0 || 가로 > бар() || 세로 > баландӣ() || 폭 > бар() - 가로 || баландӣ > баландӣ() - 세로) throw new 잘못된인수예외("экран клип");
        if (ҳаста_қимат.росткунҷа(가로, 세로, 폭, баландӣ, ранг) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Нест_кардан(int ранг) { росткунҷа(0, 0, бар(), баландӣ(), ранг); }
    public static void 기다리기() { if (ҳаста_қимат.그림대기() < 0) throw new 상태예외("интерактивӣ Дохилкунӣ 필요"); }
}
