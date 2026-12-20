// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Unikodo kodo 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String enhavo) { return enhavo.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] enhavo) { return new String(enhavo, StandardCharsets.UTF_8); }
    public static String 정규화(String enhavo) { return Normalizer.normalize(enhavo, Normalizer.Form.NFC); }
    public static int 코드포인트수(String enhavo) { return enhavo.codePointCount(0, enhavo.length()); }
    public static List<String> 낱말(String enhavo, Locale Lingvo) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Lingvo);
        나누개.setText(enhavo);
        List<String> rezulto = new ArrayList<>();
        int Ruli = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; Ruli = 끝, 끝 = 나누개.next())
            rezulto.add(enhavo.substring(Ruli, 끝));
        return rezulto;
    }
}
