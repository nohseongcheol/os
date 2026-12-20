// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Nederlands.Eigen.Venster;
import Nederlands.Eigen.Etiket;
import Nederlands.Eigen.tekstveld;
import Nederlands.Eigen.knop;
import Nederlands.Eigen.gebeurtenis_wachtrij;
import Nederlands.Eigen.tekstuitvoer;
import Nederlands.Eigen.UitvoerbareTaak;
import Nederlands.Eigen.Actieontvanger;
import Nederlands.Eigen.Actie_kennisgeving;

/** Eigen 커널의 Swing Venster: Nederlands invoer_WAARDE → knop → LEESMIJ_eb81d7d9 tekst vernieuwen. */
public class Venstervoorbeeld implements UitvoerbareTaak, Actieontvanger {
    private Venster begroetingsvenster;
    private tekstveld naam_veld;
    private Etiket begroeting;
    private int aantalBegroetingen;

    public void open_venster() {
        begroetingsvenster = new Venster("Nederlands Swing", 460, 300);
        begroetingsvenster.Toevoegen_element(new Etiket("Hallo", 20, 20, 420, 28));
        naam_veld = new tekstveld("Nederlands", 20, 64, 420, 30);
        begroeting = new Etiket("Hallo", 20, 152, 420, 28);
        begroetingsvenster.Toevoegen_element(naam_veld);
        begroetingsvenster.Toevoegen_element(new knop("begroet", 20, 108, 180, 32, this));
        begroetingsvenster.Toevoegen_element(begroeting);
        begroetingsvenster.Toevoegen_element(new Etiket("F9 / Shift+Space | X", 20, 204, 420, 28));
        begroetingsvenster.weergeven_venster();
        tekstuitvoer.schrijven_lijn("GUI voorbeeld Bereid_voor: Venstervoorbeeld");
    }

    public void begroet() {
        aantalBegroetingen++;
        begroeting.schrijven_sms("Hallo, " + naam_veld.leesTekst() + "님! (" + aantalBegroetingen + ")");
        tekstuitvoer.schrijven_lijn("GUI Begroeting: " + begroeting.leesTekst());
    }

    public void Uitvoeren() { open_venster(); }
    public void ontvangen_Actie(Actie_kennisgeving kennisgeving) {
        tekstuitvoer.schrijven_lijn("Actie kennisgeving: " + kennisgeving.opdracht_sms());
        begroet();
    }
    public static void starten() {
        gebeurtenis_wachtrij.roepLaterAan(new Venstervoorbeeld());
    }
}
