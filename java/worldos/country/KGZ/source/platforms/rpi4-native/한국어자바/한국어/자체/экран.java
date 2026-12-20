// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** экран(畫面): 부팅 때 선택한 크기의 자체 өзөк_маани RGB32 프레임버퍼. */
public final class экран {
    private экран() {}
    public static int эн() { int маани = өзөк_маани.화면너비(); if (маани < 0) throw new 상태예외("프레임버퍼 없음"); return маани; }
    public static int бийиктик() { int маани = өзөк_маани.화면높이(); if (маани < 0) throw new 상태예외("프레임버퍼 없음"); return маани; }
    public static void тик_бурчтук(int 가로, int 세로, int 폭, int бийиктик, int түс) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || бийиктик < 0 || 가로 > эн() || 세로 > бийиктик() || 폭 > эн() - 가로 || бийиктик > бийиктик() - 세로) throw new 잘못된인수예외("экран клип");
        if (өзөк_маани.тик_бурчтук(가로, 세로, 폭, бийиктик, түс) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int түс) { тик_бурчтук(0, 0, эн(), бийиктик(), түс); }
    public static void 기다리기() { if (өзөк_маани.그림대기() < 0) throw new 상태예외("интерактивдүү 입력 필요"); }
}
