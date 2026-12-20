// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Indonesia.Asli;
/** layar(畫面): awal_mesin 때 선택한 크기의 Asli kernel_VALUE RGB32 프레임버퍼. */
public final class layar {
    private layar() {}
    public static int lebar() { int VALUE = kernel_VALUE.화면너비(); if (VALUE < 0) throw new Status_pengecualian("프레임버퍼 없음"); return VALUE; }
    public static int tinggi() { int VALUE = kernel_VALUE.화면높이(); if (VALUE < 0) throw new Status_pengecualian("프레임버퍼 없음"); return VALUE; }
    public static void persegi(int 가로, int Vertikal_posisi, int 폭, int tinggi, int warna) {
        if (가로 < 0 || Vertikal_posisi < 0 || 폭 < 0 || tinggi < 0 || 가로 > lebar() || Vertikal_posisi > tinggi() || 폭 > lebar() - 가로 || tinggi > tinggi() - Vertikal_posisi) throw new tidak_sahih_argumen_pengecualian("layar klip");
        if (kernel_VALUE.persegi(가로, Vertikal_posisi, 폭, tinggi, warna) < 0) throw new Status_pengecualian("프레임버퍼 없음");
    }
    public static void hapus_entri_c8dbc399(int warna) { persegi(0, 0, lebar(), tinggi(), warna); }
    public static void 기다리기() { if (kernel_VALUE.그림대기() < 0) throw new Status_pengecualian("interaktif Masukan 필요"); }
}
