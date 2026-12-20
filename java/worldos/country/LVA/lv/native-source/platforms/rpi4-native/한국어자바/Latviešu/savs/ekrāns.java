// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latviešu.savs;
/** ekrāns(畫面): 부팅 때 선택한 크기의 savs kodols_VALUE RGB32 프레임버퍼. */
public final class ekrāns {
    private ekrāns() {}
    public static int platums() { int VALUE = kodols_VALUE.화면너비(); if (VALUE < 0) throw new Statuss_izņēmums("프레임버퍼 없음"); return VALUE; }
    public static int augstums() { int VALUE = kodols_VALUE.화면높이(); if (VALUE < 0) throw new Statuss_izņēmums("프레임버퍼 없음"); return VALUE; }
    public static void taisnstūris(int 가로, int vertikāle_amats, int 폭, int augstums, int krāsa) {
        if (가로 < 0 || vertikāle_amats < 0 || 폭 < 0 || augstums < 0 || 가로 > platums() || vertikāle_amats > augstums() || 폭 > platums() - 가로 || augstums > augstums() - vertikāle_amats) throw new nederīgs_arg_izņēmums("ekrāns klips");
        if (kodols_VALUE.taisnstūris(가로, vertikāle_amats, 폭, augstums, krāsa) < 0) throw new Statuss_izņēmums("프레임버퍼 없음");
    }
    public static void dzēst_ievade(int krāsa) { taisnstūris(0, 0, platums(), augstums(), krāsa); }
    public static void 기다리기() { if (kodols_VALUE.그림대기() < 0) throw new Statuss_izņēmums("대화형 Ievade 필요"); }
}
