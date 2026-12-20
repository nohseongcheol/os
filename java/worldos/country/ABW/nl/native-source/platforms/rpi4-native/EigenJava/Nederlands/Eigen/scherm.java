// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** scherm(畫面): machineopstart 때 선택한 크기의 Eigen kernel_WAARDE RGB32 프레임버퍼. */
public final class scherm {
    private scherm() {}
    public static int breedte() { int WAARDE = kernel_WAARDE.schermbreedte(); if (WAARDE < 0) throw new Status_uitzondering("프레임버퍼 없음"); return WAARDE; }
    public static int hoogte_WAARDE() { int WAARDE = kernel_WAARDE.scherm_hoogte(); if (WAARDE < 0) throw new Status_uitzondering("프레임버퍼 없음"); return WAARDE; }
    public static void rechthoek(int horizontalePositie, int Verticaal_functie, int breedtebereik, int hoogte_WAARDE, int kleur) {
        if (horizontalePositie < 0 || Verticaal_functie < 0 || breedtebereik < 0 || hoogte_WAARDE < 0 || horizontalePositie > breedte() || Verticaal_functie > hoogte_WAARDE() || breedtebereik > breedte() - horizontalePositie || hoogte_WAARDE > hoogte_WAARDE() - Verticaal_functie) throw new nietig_argument_uitzondering("scherm clip");
        if (kernel_WAARDE.rechthoek(horizontalePositie, Verticaal_functie, breedtebereik, hoogte_WAARDE, kleur) < 0) throw new Status_uitzondering("프레임버퍼 없음");
    }
    public static void wissen_invoer(int kleur) { rechthoek(0, 0, breedte(), hoogte_WAARDE(), kleur); }
    public static void wachtTotGereed() { if (kernel_WAARDE.wachtOpBeeld() < 0) throw new Status_uitzondering("interactief invoer_WAARDE benodigdeWaarde"); }
}
