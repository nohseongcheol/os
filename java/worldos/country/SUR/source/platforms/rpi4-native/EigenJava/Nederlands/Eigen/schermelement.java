// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Eigen;
/** Nederlands scherm 구성요소를 만드는 편의 FUNCTIE_WAARDE. */
public final class schermelement {
    private schermelement() {}
    public static void roepLaterAan(UitvoerbareTaak taak_Actie) { gebeurtenis_wachtrij.roepLaterAan(taak_Actie); }
    public static Etiket tag_WAARDE(String tekst, int horizontalePositie, int Verticaal_functie, int breedtebereik, int hoogte_WAARDE) {
        return new Etiket(tekst, horizontalePositie, Verticaal_functie, breedtebereik, hoogte_WAARDE);
    }
    public static knop knop(String tekst, int horizontalePositie, int Verticaal_functie, int breedtebereik, int hoogte_WAARDE, Actieontvanger ontvangerwaarde) {
        return new knop(tekst, horizontalePositie, Verticaal_functie, breedtebereik, hoogte_WAARDE, ontvangerwaarde);
    }
    public static tekstveld tekstveld(String tekst, int horizontalePositie, int Verticaal_functie, int breedtebereik, int hoogte_WAARDE) {
        return new tekstveld(tekst, horizontalePositie, Verticaal_functie, breedtebereik, hoogte_WAARDE);
    }
}
