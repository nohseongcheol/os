// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package ગુજરાતી.자체;
/** સ્ક્રીન(畫面): 부팅 때 선택한 크기의 자체 કર્નેલ_મૂલ્ય RGB32 프레임버퍼. */
public final class સ્ક્રીન {
    private સ્ક્રીન() {}
    public static int પહોળાઈ() { int મૂલ્ય = કર્નેલ_મૂલ્ય.화면너비(); if (મૂલ્ય < 0) throw new 상태예외("프레임버퍼 없음"); return મૂલ્ય; }
    public static int ઉંચાઈ() { int મૂલ્ય = કર્નેલ_મૂલ્ય.화면높이(); if (મૂલ્ય < 0) throw new 상태예외("프레임버퍼 없음"); return મૂલ્ય; }
    public static void લંબચોરસ(int 가로, int ઊભી_સ્થિતિ, int 폭, int ઉંચાઈ, int રંગ) {
        if (가로 < 0 || ઊભી_સ્થિતિ < 0 || 폭 < 0 || ઉંચાઈ < 0 || 가로 > પહોળાઈ() || ઊભી_સ્થિતિ > ઉંચાઈ() || 폭 > પહોળાઈ() - 가로 || ઉંચાઈ > ઉંચાઈ() - ઊભી_સ્થિતિ) throw new 잘못된인수예외("સ્ક્રીન ક્લિપ");
        if (કર્નેલ_મૂલ્ય.લંબચોરસ(가로, ઊભી_સ્થિતિ, 폭, ઉંચાઈ, રંગ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int રંગ) { લંબચોરસ(0, 0, પહોળાઈ(), ઉંચાઈ(), રંગ); }
    public static void 기다리기() { if (કર્નેલ_મૂલ્ય.그림대기() < 0) throw new 상태예외("સહભાગી ઈનપુટ 필요"); }
}
