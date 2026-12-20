// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Македонски.자체;
/** екра́н(畫面): 부팅 때 선택한 크기의 자체 јадро_VALUE RGB32 프레임버퍼. */
public final class екра́н {
    private екра́н() {}
    public static int ширина() { int VALUE = јадро_VALUE.화면너비(); if (VALUE < 0) throw new статус_исклучок("프레임버퍼 없음"); return VALUE; }
    public static int висина() { int VALUE = јадро_VALUE.화면높이(); if (VALUE < 0) throw new статус_исклучок("프레임버퍼 없음"); return VALUE; }
    public static void правоа́голник(int 가로, int вертикала_позиционирање, int 폭, int висина, int боја) {
        if (가로 < 0 || вертикала_позиционирање < 0 || 폭 < 0 || висина < 0 || 가로 > ширина() || вертикала_позиционирање > висина() || 폭 > ширина() - 가로 || висина > висина() - вертикала_позиционирање) throw new неважечки_аргумент_исклучок("екра́н клип");
        if (јадро_VALUE.правоа́голник(가로, вертикала_позиционирање, 폭, висина, боја) < 0) throw new статус_исклучок("프레임버퍼 없음");
    }
    public static void избриши_внес(int боја) { правоа́голник(0, 0, ширина(), висина(), боја); }
    public static void 기다리기() { if (јадро_VALUE.그림대기() < 0) throw new статус_исклучок("интерактивен внос 필요"); }
}
