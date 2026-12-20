// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** ekran(畫面): 부팅 때 선택한 크기의 자체 bërthamë_VALUE RGB32 프레임버퍼. */
public final class ekran {
    private ekran() {}
    public static int gjerësia() { int VALUE = bërthamë_VALUE.화면너비(); if (VALUE < 0) throw new status_përjashtim("프레임버퍼 없음"); return VALUE; }
    public static int lartësia() { int VALUE = bërthamë_VALUE.화면높이(); if (VALUE < 0) throw new status_përjashtim("프레임버퍼 없음"); return VALUE; }
    public static void drejtkëndësh(int 가로, int Vertikal_pozicioni, int 폭, int lartësia, int ngjyrë) {
        if (가로 < 0 || Vertikal_pozicioni < 0 || 폭 < 0 || lartësia < 0 || 가로 > gjerësia() || Vertikal_pozicioni > lartësia() || 폭 > gjerësia() - 가로 || lartësia > lartësia() - Vertikal_pozicioni) throw new i_pavlefshëm_argument_përjashtim("ekran fragment");
        if (bërthamë_VALUE.drejtkëndësh(가로, Vertikal_pozicioni, 폭, lartësia, ngjyrë) < 0) throw new status_përjashtim("프레임버퍼 없음");
    }
    public static void spastroj_futje(int ngjyrë) { drejtkëndësh(0, 0, gjerësia(), lartësia(), ngjyrë); }
    public static void 기다리기() { if (bërthamë_VALUE.그림대기() < 0) throw new status_përjashtim("ndërvepruese Hyrje 필요"); }
}
