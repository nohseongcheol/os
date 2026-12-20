// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Nederlands.Eigen.Venster;
import Nederlands.Eigen.schermelement;
import Nederlands.Eigen.*;

public class testHangulVenster implements UitvoerbareTaak, Actieontvanger {
    Venster scherm;
    Etiket LEESMIJ_eb81d7d9;
    tekstveld invoer_WAARDE;
    public void Uitvoeren() {
        Controles.vereisVoorwaarde(gebeurtenis_wachtrij.verdeeltGebeurtenissen(), "Nederlands scherm voerTaakUit 큐");
        scherm = new Venster("Nederlands bibliotheek Venster", 400, 280);
        LEESMIJ_eb81d7d9 = schermelement.tag_WAARDE("한글로 Java 코딩", 20, 20, 340, 30);
        invoer_WAARDE = schermelement.tekstveld("Naam", 20, 65, 340, 30);
        scherm.Toevoegen_element(LEESMIJ_eb81d7d9);
        scherm.Toevoegen_element(invoer_WAARDE);
        scherm.Toevoegen_element(schermelement.knop("begroet", 20, 110, 180, 32, this));
        scherm.weergeven_venster();
        tekstuitvoer.schrijven_lijn("KOREAN SWING READY");
    }
    public void ontvangen_Actie(Actie_kennisgeving Gebeurtenis) {
        Controles.vereisVoorwaarde(gebeurtenis_wachtrij.verdeeltGebeurtenissen(), "Nederlands Actie 되부름");
        Controles.vereisVoorwaarde(Gebeurtenis.INDEX() == 1001 && Gebeurtenis.gebeurtenisbron() instanceof knop, "Nederlands Gebeurtenis 객체와 oorsprong_WAARDE");
        Controles.vereisVoorwaarde(!((Object)Gebeurtenis.gebeurtenisbron() instanceof javax.swing.JButton), "표준 단추와 독립된 opmaak_WAARDE");
        Controles.vereisVoorwaarde(!((Object)Gebeurtenis instanceof java.awt.event.ActionEvent), "표준 사건과 독립된 opmaak_WAARDE");
        LEESMIJ_eb81d7d9.schrijven_sms("안녕하세요 " + invoer_WAARDE.leesTekst());
        tekstuitvoer.schrijven_lijn("KOREAN SWING CLICK " + invoer_WAARDE.leesTekst());
    }
    public static void main(String[] argumenten) {
        gebeurtenis_wachtrij.roepLaterAan(new testHangulVenster());
    }
}
