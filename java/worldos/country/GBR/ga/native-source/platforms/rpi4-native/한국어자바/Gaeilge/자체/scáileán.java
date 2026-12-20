// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;
/** scáileán(畫面): 부팅 때 선택한 크기의 자체 eithne_VALUE RGB32 프레임버퍼. */
public final class scáileán {
    private scáileán() {}
    public static int leithead() { int VALUE = eithne_VALUE.화면너비(); if (VALUE < 0) throw new staid_eisceacht("프레임버퍼 없음"); return VALUE; }
    public static int airde() { int VALUE = eithne_VALUE.화면높이(); if (VALUE < 0) throw new staid_eisceacht("프레임버퍼 없음"); return VALUE; }
    public static void dronuilleog(int 가로, int Ingearach_suíomh, int 폭, int airde, int dath) {
        if (가로 < 0 || Ingearach_suíomh < 0 || 폭 < 0 || airde < 0 || 가로 > leithead() || Ingearach_suíomh > airde() || 폭 > leithead() - 가로 || airde > airde() - Ingearach_suíomh) throw new neamhbhailí_argóint_eisceacht("scáileán gearrthóg");
        if (eithne_VALUE.dronuilleog(가로, Ingearach_suíomh, 폭, airde, dath) < 0) throw new staid_eisceacht("프레임버퍼 없음");
    }
    public static void 지우기(int dath) { dronuilleog(0, 0, leithead(), airde(), dath); }
    public static void 기다리기() { if (eithne_VALUE.그림대기() < 0) throw new staid_eisceacht("idirghníomhach ionchur 필요"); }
}
