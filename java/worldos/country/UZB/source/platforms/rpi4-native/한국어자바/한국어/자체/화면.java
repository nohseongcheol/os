// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 o_zak_VALUE RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int kenglik() { int VALUE = o_zak_VALUE.화면너비(); if (VALUE < 0) throw new holat_istisno("프레임버퍼 없음"); return VALUE; }
    public static int balandlik() { int VALUE = o_zak_VALUE.화면높이(); if (VALUE < 0) throw new holat_istisno("프레임버퍼 없음"); return VALUE; }
    public static void toʻgʻriburchak(int 가로, int Vertikal_holat, int 폭, int balandlik, int rang) {
        if (가로 < 0 || Vertikal_holat < 0 || 폭 < 0 || balandlik < 0 || 가로 > kenglik() || Vertikal_holat > balandlik() || 폭 > kenglik() - 가로 || balandlik > balandlik() - Vertikal_holat) throw new xato_dalil_istisno("화면 klip");
        if (o_zak_VALUE.toʻgʻriburchak(가로, Vertikal_holat, 폭, balandlik, rang) < 0) throw new holat_istisno("프레임버퍼 없음");
    }
    public static void tozalash_kiritish(int rang) { toʻgʻriburchak(0, 0, kenglik(), balandlik(), rang); }
    public static void 기다리기() { if (o_zak_VALUE.그림대기() < 0) throw new holat_istisno("o_zaro_faol Kiritish 필요"); }
}
