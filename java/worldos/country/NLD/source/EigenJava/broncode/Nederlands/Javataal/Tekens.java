// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Nederlands.Javataal;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 komtUTF8ConstanteOvereen CODE_WAARDE 포인트 수를 구분한다. */
public final class Tekens {
    private Tekens() {}
    public static byte[] coderen(String Inhoud_WAARDE) { return Inhoud_WAARDE.getBytes(StandardCharsets.UTF_8); }
    public static String ontsleutelen_gegevens(byte[] Inhoud_WAARDE) { return new String(Inhoud_WAARDE, StandardCharsets.UTF_8); }
    public static String normaliseren_WAARDE(String Inhoud_WAARDE) { return Normalizer.normalize(Inhoud_WAARDE, Normalizer.Form.NFC); }
    public static int codepoint_AANTAL(String Inhoud_WAARDE) { return Inhoud_WAARDE.codePointCount(0, Inhoud_WAARDE.length()); }
    public static List<String> lexicaleEenheid(String Inhoud_WAARDE, Locale Taal) {
        BreakIterator deler = BreakIterator.getWordInstance(Taal);
        deler.setText(Inhoud_WAARDE);
        List<String> resultaat = new ArrayList<>();
        int starten = deler.first();
        for (int einde = deler.next(); einde != BreakIterator.DONE; starten = einde, einde = deler.next())
            resultaat.add(Inhoud_WAARDE.substring(starten, einde));
        return resultaat;
    }
}
