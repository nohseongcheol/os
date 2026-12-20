// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** עקראַן(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class עקראַן {
    private עקראַן() {}
    public static int ברייט() { int ווערט = 커널.화면너비(); if (ווערט < 0) throw new 상태예외("프레임버퍼 없음"); return ווערט; }
    public static int הייך() { int ווערט = 커널.화면높이(); if (ווערט < 0) throw new 상태예외("프레임버퍼 없음"); return ווערט; }
    public static void גראָדעק(int 가로, int 세로, int 폭, int הייך, int קאליר) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || הייך < 0 || 가로 > ברייט() || 세로 > הייך() || 폭 > ברייט() - 가로 || הייך > הייך() - 세로) throw new 잘못된인수예외("עקראַן 범위");
        if (커널.גראָדעק(가로, 세로, 폭, הייך, קאליר) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int קאליר) { גראָדעק(0, 0, ברייט(), הייך(), קאליר); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
