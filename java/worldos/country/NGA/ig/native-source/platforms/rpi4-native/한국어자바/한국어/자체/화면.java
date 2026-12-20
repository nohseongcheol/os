// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 mkpụrụobī_kọmpùta_valuu RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int obosara() { int valuu = mkpụrụobī_kọmpùta_valuu.화면너비(); if (valuu < 0) throw new 상태예외("프레임버퍼 없음"); return valuu; }
    public static int Ogo_Ogologo() { int valuu = mkpụrụobī_kọmpùta_valuu.화면높이(); if (valuu < 0) throw new 상태예외("프레임버퍼 없음"); return valuu; }
    public static void 사각형(int 가로, int 세로, int 폭, int Ogo_Ogologo, int àgwà) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Ogo_Ogologo < 0 || 가로 > obosara() || 세로 > Ogo_Ogologo() || 폭 > obosara() - 가로 || Ogo_Ogologo > Ogo_Ogologo() - 세로) throw new 잘못된인수예외("화면 ntipanye");
        if (mkpụrụobī_kọmpùta_valuu.사각형(가로, 세로, 폭, Ogo_Ogologo, àgwà) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Hichapụ(int àgwà) { 사각형(0, 0, obosara(), Ogo_Ogologo(), àgwà); }
    public static void 기다리기() { if (mkpụrụobī_kọmpùta_valuu.그림대기() < 0) throw new 상태예외("kèmmekọrịta 입력 필요"); }
}
