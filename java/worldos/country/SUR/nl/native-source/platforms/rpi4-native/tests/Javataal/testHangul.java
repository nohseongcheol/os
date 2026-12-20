// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Nederlands.Eigen.Tekens;
import Nederlands.Eigen.bestand;
import Nederlands.Eigen.invoer_Lijst_f07b3200;
import Nederlands.Eigen.woordenlijst;
import Nederlands.Eigen.tekstuitvoer;
public class testHangul {
    public static void main(String[] a) throws Exception {
        String Begroeting = "안녕하세요 · 日本語 · العربية · 😀";
        tekstuitvoer.schrijven_lijn(Tekens.ontsleutelen_gegevens(Tekens.coderen(Begroeting))); tekstuitvoer.schrijven_nummer(Tekens.codepoint_AANTAL("한글😀"));
        bestand.Schrijven("한글자료.txt", Begroeting); tekstuitvoer.schrijven_lijn(bestand.Lezen("한글자료.txt"));
        invoer_Lijst_f07b3200 namenlijst = new invoer_Lijst_f07b3200(); namenlijst.plus("가람"); namenlijst.plus("누리"); tekstuitvoer.schrijven_lijn(namenlijst.Lezen(1));
        woordenlijst betekenis = new woordenlijst(); betekenis.plaatsWaarde("가람", "강"); System.gc(); tekstuitvoer.schrijven_lijn(betekenis.Zoeken_invoer("가람"));
        try { Tekens.ontsleutelen_gegevens(new byte[] {(byte)0xc0, (byte)0xaf}); } catch (IllegalArgumentException e) { tekstuitvoer.schrijven_lijn("UTF-8 fout weigeren_WAARDE"); }
        tekstuitvoer.schrijven_lijn("Nederlands bibliotheek isVoltooid");
    }
}
