// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
/** 화면 kes_baha·띠 합성·görkeziji 밑그림을 관리한다. hakyky_maglumat 화면 ýat_maglumat 접근은 보드가 담당한다. */
public final class 화면합성 {
    static int 너비, beýiklik, 합성중, 왼경계, 위경계, 오른경계, 아래경계;
    static int 포인터가로, 포인터세로, görkeziji_şekil;
    static int 기록아래낱말, 기록위낱말;
    static int[] 완성그림 = new int[32 * 1920];
    static int[] görkeziji_Fon = new int[21 * 21];
    static int[] 잘린범위 = new int[4];
    public static void Taýýarla(int 폭, int dowamlylyk_baha) {
        너비 = 폭; beýiklik = dowamlylyk_baha; 합성중 = 0; görkeziji_şekil = 0;
        기록아래낱말 = 0; 기록위낱말 = 0;
    }
    public static int 너비얻기() { return 너비; }
    public static int 높이얻기() { return beýiklik; }
    public static int 기록아래얻기() { return 기록아래낱말; }
    public static int 기록위얻기() { return 기록위낱말; }
    public static int klip_baha(int 순번) { return 잘린범위[순번]; }
    static int 양의길이더하기(int başlat_baha, int dowamlylyk_baha) {
        if (başlat_baha > 2147483647 - dowamlylyk_baha) return 2147483647;
        return başlat_baha + dowamlylyk_baha;
    }
    public static int klip(int 가로, int 세로, int 폭, int dowamlylyk_baha) {
        if (너비 == 0 || 폭 <= 0 || dowamlylyk_baha <= 0) return 0;
        int sag = 양의길이더하기(가로, 폭), 아래쪽 = 양의길이더하기(세로, dowamlylyk_baha);
        int çep = 합성중 != 0 ? 왼경계 : 0, 위쪽 = 합성중 != 0 ? 위경계 : 0;
        int 최대가로 = 합성중 != 0 ? 오른경계 : 너비, 최대세로 = 합성중 != 0 ? 아래경계 : beýiklik;
        if (가로 < çep) 가로 = çep;
        if (세로 < 위쪽) 세로 = 위쪽;
        if (sag > 최대가로) sag = 최대가로;
        if (아래쪽 > 최대세로) 아래쪽 = 최대세로;
        if (sag <= 가로 || 아래쪽 <= 세로) return 0;
        잘린범위[0] = 가로; 잘린범위[1] = 세로;
        잘린범위[2] = sag - 가로; 잘린범위[3] = 아래쪽 - 세로;
        return 1;
    }
    public static int Bitir(int 가로, int 세로, int 폭, int dowamlylyk_baha) {
        if (합성중 != 0 || dowamlylyk_baha > 32 || klip(가로, 세로, 폭, dowamlylyk_baha) == 0) return 0;
        왼경계 = 잘린범위[0]; 위경계 = 잘린범위[1];
        오른경계 = 왼경계 + 잘린범위[2]; 아래경계 = 위경계 + 잘린범위[3];
        합성중 = 1; return 1;
    }
    static boolean görkeziji_bit(int 가로, int 세로, int şekil_baha) {
        if (şekil_baha == 1) return 가로 >= 0 && 가로 <= 세로 / 2 && 세로 < 16;
        if (şekil_baha == 3) 가로 = 20 - 가로;
        int 차이 = 가로 - 세로; if (차이 < 0) 차이 = -차이;
        return (차이 <= 1 && 가로 >= 3 && 가로 <= 17) ||
            (가로 >= 2 && 가로 <= 8 && 세로 >= 2 && 세로 <= 8 && (가로 <= 3 || 세로 <= 3)) ||
            (가로 >= 12 && 가로 <= 18 && 세로 >= 12 && 세로 <= 18 && (가로 >= 17 || 세로 >= 17));
    }
    static int görkeziji_pel(int 가로, int 세로) {
        if (görkeziji_bit(가로, 세로, görkeziji_şekil)) return 2;
        for (int setir = -1; setir <= 1; setir++) for (int ýer_girizmeklik = -1; ýer_girizmeklik <= 1; ýer_girizmeklik++)
            if (görkeziji_bit(가로 + ýer_girizmeklik, 세로 + setir, görkeziji_şekil)) return 1;
        return 0;
    }
    static void ekran_pel(int 가로, int 세로, int reňk) {
        int ýer_girizmeklik = 가로 - 포인터가로, setir = 세로 - 포인터세로;
        if (görkeziji_şekil != 0 && ýer_girizmeklik >= 0 && setir >= 0 && ýer_girizmeklik < 21 && setir < 21) {
            görkeziji_Fon[setir * 21 + ýer_girizmeklik] = reňk;
            int utuk_baha = görkeziji_pel(ýer_girizmeklik, setir); if (utuk_baha != 0) reňk = utuk_baha == 2 ? 0xffffff : 0x101010;
        }
        if (보드.표시화소읽기(가로, 세로) != reňk) {
            보드.ýaz_ekran_pel(가로, 세로, reňk);
            기록아래낱말++; if (기록아래낱말 == 0) 기록위낱말++;
        }
    }
    public static void Tamamla() {
        if (합성중 == 0) return;
        for (int setir = 위경계; setir < 아래경계; setir++) for (int ýer_girizmeklik = 왼경계; ýer_girizmeklik < 오른경계; ýer_girizmeklik++)
            ekran_pel(ýer_girizmeklik, setir, 완성그림[(setir - 위경계) * 1920 + ýer_girizmeklik]);
        합성중 = 0;
    }
    public static int pel(int 가로, int 세로, int reňk) {
        if (가로 < 0 || 세로 < 0 || 가로 >= 너비 || 세로 >= beýiklik) return 0;
        if (합성중 != 0) {
            if (가로 >= 왼경계 && 가로 < 오른경계 && 세로 >= 위경계 && 세로 < 아래경계)
                완성그림[(세로 - 위경계) * 1920 + 가로] = reňk;
        } else ekran_pel(가로, 세로, reňk);
        return 0;
    }
    public static void 사각그림(int 가로, int 세로, int 폭, int dowamlylyk_baha, int reňk) {
        if (klip(가로, 세로, 폭, dowamlylyk_baha) == 0) return;
        가로 = 잘린범위[0]; 세로 = 잘린범위[1]; 폭 = 잘린범위[2]; dowamlylyk_baha = 잘린범위[3];
        for (int setir = 세로; setir < 세로 + dowamlylyk_baha; setir++) for (int ýer_girizmeklik = 가로; ýer_girizmeklik < 가로 + 폭; ýer_girizmeklik++) {
            if (합성중 != 0) 완성그림[(setir - 위경계) * 1920 + ýer_girizmeklik] = reňk;
            else ekran_pel(ýer_girizmeklik, setir, reňk);
        }
    }
    public static void görkeziji(int 가로, int 세로, int şekil_baha) {
        if (너비 == 0) return;
        int 새가로 = 가로 - (şekil_baha >= 2 ? 10 : 0), 새세로 = 세로 - (şekil_baha >= 2 ? 10 : 0);
        if (görkeziji_şekil == şekil_baha && 포인터가로 == 새가로 && 포인터세로 == 새세로) return;
        if (görkeziji_şekil != 0) for (int setir = 0; setir < 21; setir++) for (int ýer_girizmeklik = 0; ýer_girizmeklik < 21; ýer_girizmeklik++) {
            int 가 = 포인터가로 + ýer_girizmeklik, 세 = 포인터세로 + setir;
            if (가 >= 0 && 세 >= 0 && 가 < 너비 && 세 < beýiklik) 보드.ýaz_ekran_pel(가, 세, görkeziji_Fon[setir * 21 + ýer_girizmeklik]);
        }
        görkeziji_şekil = şekil_baha; 포인터가로 = 새가로; 포인터세로 = 새세로;
        if (şekil_baha != 0) for (int setir = 0; setir < 21; setir++) for (int ýer_girizmeklik = 0; ýer_girizmeklik < 21; ýer_girizmeklik++) {
            int 가 = 포인터가로 + ýer_girizmeklik, 세 = 포인터세로 + setir;
            if (가 >= 0 && 세 >= 0 && 가 < 너비 && 세 < beýiklik) {
                görkeziji_Fon[setir * 21 + ýer_girizmeklik] = 보드.표시화소읽기(가, 세);
                int utuk_baha = görkeziji_pel(ýer_girizmeklik, setir); if (utuk_baha != 0) 보드.ýaz_ekran_pel(가, 세, utuk_baha == 2 ? 0xffffff : 0x101010);
            }
        }
    }
}
