// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** තිරය(畫面): 부팅 때 선택한 크기의 자체 කර්නලය_අගය RGB32 프레임버퍼. */
public final class තිරය {
    private තිරය() {}
    public static int පළල() { int අගය = කර්නලය_අගය.화면너비(); if (අගය < 0) throw new 상태예외("프레임버퍼 없음"); return අගය; }
    public static int උස() { int අගය = කර්නලය_අගය.화면높이(); if (අගය < 0) throw new 상태예외("프레임버퍼 없음"); return අගය; }
    public static void 사각형(int 가로, int 세로, int 폭, int උස, int පාට) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || උස < 0 || 가로 > පළල() || 세로 > උස() || 폭 > පළල() - 가로 || උස > උස() - 세로) throw new 잘못된인수예외("තිරය පසුර");
        if (කර්නලය_අගය.사각형(가로, 세로, 폭, උස, පාට) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int පාට) { 사각형(0, 0, පළල(), උස(), පාට); }
    public static void 기다리기() { if (කර්නලය_අගය.그림대기() < 0) throw new 상태예외("අන්තර්ක්_රියාකාරී ආදානය 필요"); }
}
