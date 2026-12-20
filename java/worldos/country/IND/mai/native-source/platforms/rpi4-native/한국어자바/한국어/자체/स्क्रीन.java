// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** स्क्रीन(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class स्क्रीन {
    private स्क्रीन() {}
    public static int चओड़ाइ() { int मूल्य = 커널.화면너비(); if (मूल्य < 0) throw new 상태예외("프레임버퍼 없음"); return मूल्य; }
    public static int उचाई() { int मूल्य = 커널.화면높이(); if (मूल्य < 0) throw new 상태예외("프레임버퍼 없음"); return मूल्य; }
    public static void 사각형(int 가로, int 세로, int 폭, int उचाई, int रङ्ग) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || उचाई < 0 || 가로 > चओड़ाइ() || 세로 > उचाई() || 폭 > चओड़ाइ() - 가로 || उचाई > उचाई() - 세로) throw new 잘못된인수예외("स्क्रीन 범위");
        if (커널.사각형(가로, 세로, 폭, उचाई, रङ्ग) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int रङ्ग) { 사각형(0, 0, चओड़ाइ(), उचाई(), रङ्ग); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 इनपुट 필요"); }
}
