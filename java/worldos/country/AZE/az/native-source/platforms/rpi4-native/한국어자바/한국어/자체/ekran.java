// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** ekran(畫面): 부팅 때 선택한 크기의 자체 nüvə_VALUE RGB32 프레임버퍼. */
public final class ekran {
    private ekran() {}
    public static int eni() { int VALUE = nüvə_VALUE.화면너비(); if (VALUE < 0) throw new vəziyyət_istisna("프레임버퍼 없음"); return VALUE; }
    public static int ucalıq() { int VALUE = nüvə_VALUE.화면높이(); if (VALUE < 0) throw new vəziyyət_istisna("프레임버퍼 없음"); return VALUE; }
    public static void düzbucaq(int 가로, int Şaquli_yerinə_qoymaq, int 폭, int ucalıq, int rəng) {
        if (가로 < 0 || Şaquli_yerinə_qoymaq < 0 || 폭 < 0 || ucalıq < 0 || 가로 > eni() || Şaquli_yerinə_qoymaq > ucalıq() || 폭 > eni() - 가로 || ucalıq > ucalıq() - Şaquli_yerinə_qoymaq) throw new yanlış_arqument_istisna("ekran klip");
        if (nüvə_VALUE.düzbucaq(가로, Şaquli_yerinə_qoymaq, 폭, ucalıq, rəng) < 0) throw new vəziyyət_istisna("프레임버퍼 없음");
    }
    public static void silmək_daxiletmə_c8dbc399(int rəng) { düzbucaq(0, 0, eni(), ucalıq(), rəng); }
    public static void 기다리기() { if (nüvə_VALUE.그림대기() < 0) throw new vəziyyət_istisna("interaktiv giriş 필요"); }
}
