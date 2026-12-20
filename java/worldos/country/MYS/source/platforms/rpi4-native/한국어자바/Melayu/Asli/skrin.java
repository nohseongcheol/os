// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Melayu.Asli;
/** skrin(畫面): permulaan_mesin 때 선택한 크기의 Asli kernel_VALUE RGB32 프레임버퍼. */
public final class skrin {
    private skrin() {}
    public static int lebar() { int VALUE = kernel_VALUE.화면너비(); if (VALUE < 0) throw new status_pengecualian("프레임버퍼 없음"); return VALUE; }
    public static int tinggi() { int VALUE = kernel_VALUE.화면높이(); if (VALUE < 0) throw new status_pengecualian("프레임버퍼 없음"); return VALUE; }
    public static void segi_empat_tepat(int 가로, int Menegak_jawatan, int 폭, int tinggi, int warna) {
        if (가로 < 0 || Menegak_jawatan < 0 || 폭 < 0 || tinggi < 0 || 가로 > lebar() || Menegak_jawatan > tinggi() || 폭 > lebar() - 가로 || tinggi > tinggi() - Menegak_jawatan) throw new tak_sah_argumen_pengecualian("skrin klip");
        if (kernel_VALUE.segi_empat_tepat(가로, Menegak_jawatan, 폭, tinggi, warna) < 0) throw new status_pengecualian("프레임버퍼 없음");
    }
    public static void padam_pemasukan(int warna) { segi_empat_tepat(0, 0, lebar(), tinggi(), warna); }
    public static void 기다리기() { if (kernel_VALUE.그림대기() < 0) throw new status_pengecualian("interaktif 입력 필요"); }
}
