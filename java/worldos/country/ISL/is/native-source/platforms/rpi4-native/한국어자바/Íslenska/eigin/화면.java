// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Íslenska.eigin;
/** 화면(畫面): 부팅 때 선택한 크기의 eigin kjarni_VALUE RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int breidd() { int VALUE = kjarni_VALUE.화면너비(); if (VALUE < 0) throw new staða_undantekning("프레임버퍼 없음"); return VALUE; }
    public static int hæð() { int VALUE = kjarni_VALUE.화면높이(); if (VALUE < 0) throw new staða_undantekning("프레임버퍼 없음"); return VALUE; }
    public static void rétthyrningur(int 가로, int Lóðrétt_staða, int 폭, int hæð, int litur) {
        if (가로 < 0 || Lóðrétt_staða < 0 || 폭 < 0 || hæð < 0 || 가로 > breidd() || Lóðrétt_staða > hæð() || 폭 > breidd() - 가로 || hæð > hæð() - Lóðrétt_staða) throw new ógilt_frumbreyta_undantekning("화면 miðlaskrá");
        if (kjarni_VALUE.rétthyrningur(가로, Lóðrétt_staða, 폭, hæð, litur) < 0) throw new staða_undantekning("프레임버퍼 없음");
    }
    public static void eyða_færsla(int litur) { rétthyrningur(0, 0, breidd(), hæð(), litur); }
    public static void 기다리기() { if (kjarni_VALUE.그림대기() < 0) throw new staða_undantekning("gagnvirkur Inntak 필요"); }
}
