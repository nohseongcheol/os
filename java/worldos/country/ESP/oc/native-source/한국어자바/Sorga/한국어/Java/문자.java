// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Unicode còdi 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String Contengut) { return Contengut.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Contengut) { return new String(Contengut, StandardCharsets.UTF_8); }
    public static String 정규화(String Contengut) { return Normalizer.normalize(Contengut, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Contengut) { return Contengut.codePointCount(0, Contengut.length()); }
    public static List<String> 낱말(String Contengut, Locale Lenga) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Lenga);
        나누개.setText(Contengut);
        List<String> resultat = new ArrayList<>();
        int Executar_2 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; Executar_2 = 끝, 끝 = 나누개.next())
            resultat.add(Contengut.substring(Executar_2, 끝));
        return resultat;
    }
}
