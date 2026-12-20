// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 kern_VALUE RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int breedte() { int VALUE = kern_VALUE.화면너비(); if (VALUE < 0) throw new stand_uitsondering("프레임버퍼 없음"); return VALUE; }
    public static int hoogte() { int VALUE = kern_VALUE.화면높이(); if (VALUE < 0) throw new stand_uitsondering("프레임버퍼 없음"); return VALUE; }
    public static void 사각형(int 가로, int Vertikaal_plaas, int 폭, int hoogte, int kleur) {
        if (가로 < 0 || Vertikaal_plaas < 0 || 폭 < 0 || hoogte < 0 || 가로 > breedte() || Vertikaal_plaas > hoogte() || 폭 > breedte() - 가로 || hoogte > hoogte() - Vertikaal_plaas) throw new ongeldig_argument_uitsondering("화면 snit");
        if (kern_VALUE.사각형(가로, Vertikaal_plaas, 폭, hoogte, kleur) < 0) throw new stand_uitsondering("프레임버퍼 없음");
    }
    public static void vee_uit_inskrywing(int kleur) { 사각형(0, 0, breedte(), hoogte(), kleur); }
    public static void 기다리기() { if (kern_VALUE.그림대기() < 0) throw new stand_uitsondering("interaktief toevoer 필요"); }
}
