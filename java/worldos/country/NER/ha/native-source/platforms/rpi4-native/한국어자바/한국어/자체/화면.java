// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 Kwara_Daraja RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int 너비() { int Daraja = Kwara_Daraja.화면너비(); if (Daraja < 0) throw new Matsayi_banbanchi("프레임버퍼 없음"); return Daraja; }
    public static int 높이() { int Daraja = Kwara_Daraja.화면높이(); if (Daraja < 0) throw new Matsayi_banbanchi("프레임버퍼 없음"); return Daraja; }
    public static void 사각형(int 가로, int 세로, int 폭, int 높이, int launi) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || 높이 < 0 || 가로 > 너비() || 세로 > 높이() || 폭 > 너비() - 가로 || 높이 > 높이() - 세로) throw new mara_ƙarfi_Tubalin_aiki_banbanchi("화면 darfi");
        if (Kwara_Daraja.사각형(가로, 세로, 폭, 높이, launi) < 0) throw new Matsayi_banbanchi("프레임버퍼 없음");
    }
    public static void share_Mashigar_bayanai(int launi) { 사각형(0, 0, 너비(), 높이(), launi); }
    public static void 기다리기() { if (Kwara_Daraja.그림대기() < 0) throw new Matsayi_banbanchi("Shigar_da_umarni_na_kwamfuta 입력 필요"); }
}
