// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** پرده(畫面): 부팅 때 선택한 크기의 자체 نوغی_ارزښت RGB32 프레임버퍼. */
public final class پرده {
    private پرده() {}
    public static int پراخوالی() { int ارزښت = نوغی_ارزښت.화면너비(); if (ارزښت < 0) throw new 상태예외("프레임버퍼 없음"); return ارزښت; }
    public static int جگوالی() { int ارزښت = نوغی_ارزښت.화면높이(); if (ارزښت < 0) throw new 상태예외("프레임버퍼 없음"); return ارزښت; }
    public static void مستطيل(int 가로, int 세로, int 폭, int جگوالی, int رنگ) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || جگوالی < 0 || 가로 > پراخوالی() || 세로 > جگوالی() || 폭 > پراخوالی() - 가로 || جگوالی > جگوالی() - 세로) throw new 잘못된인수예외("پرده ټوټه");
        if (نوغی_ارزښت.مستطيل(가로, 세로, 폭, جگوالی, رنگ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void ړنګول(int رنگ) { مستطيل(0, 0, پراخوالی(), جگوالی(), رنگ); }
    public static void 기다리기() { if (نوغی_ارزښت.그림대기() < 0) throw new 상태예외("محاوره_يي 입력 필요"); }
}
