// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Nederlands.Eigen.*;

/** 동일 바이트코드를 OpenJDK와 Eigen JVM에서 실행하는 communicatie 계약 tests. */
public class testKoreaansNetwerk {
    public static void main(String[] argumenten) throws I_O_uitzondering {
        ontvangen_poort poort_WAARDE = verbinding_transport.openOntvanger(0);
        verbinding gast_WAARDE = verbinding_transport.Openen("127.0.0.1", poort_WAARDE.poortnummer());
        verbinding eigenaar_id = poort_WAARDE.ontvangen();
        gast_WAARDE.TIMEOUT(200); eigenaar_id.TIMEOUT(200);
        Controles.vereisVoorwaarde(gast_WAARDE.Verbonden() && !gast_WAARDE.informatie_afgesloten(), "Verbinden Status_WAARDE");
        Controles.vereisVoorwaarde(eigenaar_id.poortnummer() == gast_WAARDE.lokaal_poortnummer(), "peer_WAARDE poortnummer");
        Controles.vereisVoorwaarde(gast_WAARDE.poortnummer() == eigenaar_id.lokaal_poortnummer(), "lokaal_scope poortnummer");
        invoerstroom invoer_WAARDE = eigenaar_id.invoer_WAARDE(); uitvoerstroom uitvoer_page = gast_WAARDE.tekstuitvoer();
        byte[] e_mail = Tekens.coderen("한글 Stream_WAARDE");
        uitvoer_page.Schrijven(e_mail, 0, e_mail.length); uitvoer_page.geefWaardeUit();
        byte[] OPBRENGST_sms = new byte[e_mail.length];
        int aantalGelezenElementen = 0;
        while (aantalGelezenElementen < OPBRENGST_sms.length) {
            int aanvullendeLeesbewerking = invoer_WAARDE.Lezen(OPBRENGST_sms, aantalGelezenElementen, OPBRENGST_sms.length - aantalGelezenElementen);
            Controles.vereisVoorwaarde(aanvullendeLeesbewerking > 0, "예상하지 않은 bestand einde"); aantalGelezenElementen += aanvullendeLeesbewerking;
        }
        Controles.vereisVoorwaarde(Tekens.gelijkeTekst(Tekens.ontsleutelen_gegevens(OPBRENGST_sms), "한글 Stream_WAARDE"), "deelwaarde 읽기와 Schrijven");
        uitvoer_page.Schrijven(new byte[] {17, 18});
        byte[] leesKortGeheelGetal = new byte[2];
        int eersteLeesbewerking = invoer_WAARDE.Lezen(leesKortGeheelGetal);
        Controles.vereisVoorwaarde(eersteLeesbewerking > 0 && leesKortGeheelGetal[0] == 17, "MATRIX_WAARDE Lezen");
        if (eersteLeesbewerking == 1) leesKortGeheelGetal[1] = (byte)invoer_WAARDE.Lezen();
        Controles.vereisVoorwaarde(leesKortGeheelGetal[1] == 18, "restNaDeling Lezen");
        eigenaar_id.tekstuitvoer().Schrijven(255);
        Controles.vereisVoorwaarde(gast_WAARDE.invoer_WAARDE().Lezen() == 255, "Encoding_WAARDE 없는 한 byte_WAARDE");
        uitvoer_page.Sluiten();
        Controles.vereisVoorwaarde(gast_WAARDE.informatie_afgesloten() && invoer_WAARDE.Lezen() == -1, "닫기와 bestand einde");
        invoer_WAARDE.Sluiten(); Controles.vereisVoorwaarde(eigenaar_id.informatie_afgesloten(), "invoer_WAARDE Stream_WAARDE Sluiten");
        gast_WAARDE.Sluiten(); eigenaar_id.Sluiten();
        poort_WAARDE.TIMEOUT(15);
        boolean uitvoerbewerking_TIMEOUT = false;
        try { poort_WAARDE.ontvangen(); } catch (wachten_TIMEOUT_uitzondering verwachteFout) { uitvoerbewerking_TIMEOUT = true; }
        Controles.vereisVoorwaarde(uitvoerbewerking_TIMEOUT, "ontvangen_WAARDE TIMEOUT");
        poort_WAARDE.Sluiten(); Controles.vereisVoorwaarde(poort_WAARDE.informatie_afgesloten(), "ontvangen_poort Sluiten");
        datagram_Kanaal ontvangendEindpunt = datagram_Kanaal.Openen(0), verzendendEindpunt = datagram_Kanaal.Openen(0);
        ontvangendEindpunt.TIMEOUT(200);
        verzendendEindpunt.e_mailen("127.0.0.1", ontvangendEindpunt.poortnummer(), "datagram 한글");
        Controles.vereisVoorwaarde(Tekens.gelijkeTekst(ontvangendEindpunt.ontvangen(), "datagram 한글"), "datagram 송수신");
        verzendendEindpunt.Sluiten(); ontvangendEindpunt.Sluiten();
        Controles.vereisVoorwaarde(verzendendEindpunt.informatie_afgesloten() && ontvangendEindpunt.informatie_afgesloten(), "datagram Sluiten");
        tekstuitvoer.schrijven_lijn("Nederlands communicatie bevestigen: Verbinden datagram Stream_WAARDE uitvoerbewerking_TIMEOUT Sluiten");
    }
}
