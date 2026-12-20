// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ਪੰਜਾਬੀ.자체;
/** ਸਕਰੀਨ(畫面): 부팅 때 선택한 크기의 자체 ਪੱਕੇ_ਹੋਣਾ_ਕੀਮਤ RGB32 프레임버퍼. */
public final class ਸਕਰੀਨ {
    private ਸਕਰੀਨ() {}
    public static int ਚੌੜਾਈ() { int ਕੀਮਤ = ਪੱਕੇ_ਹੋਣਾ_ਕੀਮਤ.화면너비(); if (ਕੀਮਤ < 0) throw new 상태예외("프레임버퍼 없음"); return ਕੀਮਤ; }
    public static int ਉਚਾਈ() { int ਕੀਮਤ = ਪੱਕੇ_ਹੋਣਾ_ਕੀਮਤ.화면높이(); if (ਕੀਮਤ < 0) throw new 상태예외("프레임버퍼 없음"); return ਕੀਮਤ; }
    public static void ਆਇਤ(int 가로, int ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ, int 폭, int ਉਚਾਈ, int ਰੰਗ) {
        if (가로 < 0 || ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ < 0 || 폭 < 0 || ਉਚਾਈ < 0 || 가로 > ਚੌੜਾਈ() || ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ > ਉਚਾਈ() || 폭 > ਚੌੜਾਈ() - 가로 || ਉਚਾਈ > ਉਚਾਈ() - ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ) throw new 잘못된인수예외("ਸਕਰੀਨ ਕਲਿਪ");
        if (ਪੱਕੇ_ਹੋਣਾ_ਕੀਮਤ.ਆਇਤ(가로, ਲੰਬਵਤ_ਸਥਿਤੀ_ਬਦਲੋ, 폭, ਉਚਾਈ, ਰੰਗ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int ਰੰਗ) { ਆਇਤ(0, 0, ਚੌੜਾਈ(), ਉਚਾਈ(), ਰੰਗ); }
    public static void 기다리기() { if (ਪੱਕੇ_ਹੋਣਾ_ਕੀਮਤ.그림대기() < 0) throw new 상태예외("ਪਰਸਪਰਸਕ੍ਰਿਆਸ਼ੀਲ 입력 필요"); }
}
