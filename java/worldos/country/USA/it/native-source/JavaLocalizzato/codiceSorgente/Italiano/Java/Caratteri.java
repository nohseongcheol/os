// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 corrispondeAllaCostanteUTF8 CODICE_VALORE 포인트 수를 구분한다. */
public final class Caratteri {
    private Caratteri() {}
    public static byte[] codificare(String Contenuto_VALORE) { return Contenuto_VALORE.getBytes(StandardCharsets.UTF_8); }
    public static String decifrare_dati(byte[] Contenuto_VALORE) { return new String(Contenuto_VALORE, StandardCharsets.UTF_8); }
    public static String normalizzare_VALORE(String Contenuto_VALORE) { return Normalizer.normalize(Contenuto_VALORE, Normalizer.Form.NFC); }
    public static int punto_di_codice_CONTA_NUMERI(String Contenuto_VALORE) { return Contenuto_VALORE.codePointCount(0, Contenuto_VALORE.length()); }
    public static List<String> elementoLessicale(String Contenuto_VALORE, Locale Lingua) {
        BreakIterator valoreDelDivisore = BreakIterator.getWordInstance(Lingua);
        valoreDelDivisore.setText(Contenuto_VALORE);
        List<String> risultato = new ArrayList<>();
        int avvia = valoreDelDivisore.first();
        for (int estremoFinale = valoreDelDivisore.next(); estremoFinale != BreakIterator.DONE; avvia = estremoFinale, estremoFinale = valoreDelDivisore.next())
            risultato.add(Contenuto_VALORE.substring(avvia, estremoFinale));
        return risultato;
    }
}
