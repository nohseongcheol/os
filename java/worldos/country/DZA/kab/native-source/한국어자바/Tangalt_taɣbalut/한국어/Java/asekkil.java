// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Unicode 코드 포인트 수를 구분한다. */
public final class asekkil {
    private asekkil() {}
    public static byte[] 부호화(String Agbur) { return Agbur.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Agbur) { return new String(Agbur, StandardCharsets.UTF_8); }
    public static String 정규화(String Agbur) { return Normalizer.normalize(Agbur, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Agbur) { return Agbur.codePointCount(0, Agbur.length()); }
    public static List<String> 낱말(String Agbur, Locale Tutlayt) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Tutlayt);
        나누개.setText(Agbur);
        List<String> Agmuḍ = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            Agmuḍ.add(Agbur.substring(시작, 끝));
        return Agmuḍ;
    }
}
