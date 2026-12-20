// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** ARM64 vél jaðar. 포인터를 Java int로 잘라 넘기지 않는다. */
public final class bretti {
    public static native int 표시화소읽기(int 가로, int Lóðrétt_staða);
    public static native void skrifa_birta_díll(int 가로, int Lóðrétt_staða, int litur);
    public static native int fjarvöktun(int stíll, int Aðgerð);
    public static native void ljúka_fjartengdur_skipun(int staða_VALUE_e10195a1);
    public static native void fjartengdur_Bíddu(int staða_VALUE_e10195a1);
    public static native void 직렬쓰기(int VALUE);
    public static native int 직렬읽기();
    public static native int millisekúnda();
    public static native int örgjörvi_heimild_stig();
    public static native int 화면준비();
    public static native int 화면너비();
    public static native int 화면높이();
    public static native void 화면점(int 가로, int Lóðrétt_staða, int litur);
    public static native void YIELD_örgjörvi();
    public static native int stofna_verk(int INDEX);
    public static native int verk_staða(int INDEX);
    public static native void Stopp(int staða_VALUE_e10195a1);
    public static native int 씨플러스시험();
    public static native int runa_notandi_forrit(int INDEX);
    public static native int athuga_notandi_forrit();
    public static native int 인수준비(int vara_COUNT);
    public static native int keyra_notandi_skrá();
    public static native int 리눅스파일실행();
    public static native int frumbreyta_bæti(int INDEX, int Staðsetning, int VALUE);
    public static native int Skjáhermir(int Aðgerð);
    public static native int stýring_notandi_forrit(int Aðgerð);
    public static native void 입출력전환(int Aðgerð);
    public static native int skrá_flytja_þjónusta(int Aðgerð);
    public static native int Net_staða(int færsla_VALUE, int INDEX);
    public static native int Net_Stillingar(int Aðgerð, int slóð, int sía_VALUE_3fef50ae, int gátt_VALUE_cfee51e8);
    public static native int 응답보내기(int slóð, int röð_VALUE);
    public static native int 응답읽기(int færsla_VALUE);
    public static native int fyrirspurn_kerfi(int færsla_VALUE, int INDEX);
    public static native void 전원끄기();
}
