// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 kiini_thamani_0611a8a8 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int upana() { int thamani = kiini_thamani_0611a8a8.화면너비(); if (thamani < 0) throw new hali_vighairi("프레임버퍼 없음"); return thamani; }
    public static int Urefu() { int thamani = kiini_thamani_0611a8a8.화면높이(); if (thamani < 0) throw new hali_vighairi("프레임버퍼 없음"); return thamani; }
    public static void mstatili(int 가로, int 세로, int 폭, int Urefu, int rangi) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Urefu < 0 || 가로 > upana() || 세로 > Urefu() || 폭 > upana() - 가로 || Urefu > Urefu() - 세로) throw new batili_hoja_vighairi("화면 dondoo");
        if (kiini_thamani_0611a8a8.mstatili(가로, 세로, 폭, Urefu, rangi) < 0) throw new hali_vighairi("프레임버퍼 없음");
    }
    public static void futa_ingizo(int rangi) { mstatili(0, 0, upana(), Urefu(), rangi); }
    public static void 기다리기() { if (kiini_thamani_0611a8a8.그림대기() < 0) throw new hali_vighairi("ingiliani 입력 필요"); }
}
