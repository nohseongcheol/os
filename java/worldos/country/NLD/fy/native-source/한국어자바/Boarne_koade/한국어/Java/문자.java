// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Unykoade 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String Ynhâld) { return Ynhâld.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Ynhâld) { return new String(Ynhâld, StandardCharsets.UTF_8); }
    public static String 정규화(String Ynhâld) { return Normalizer.normalize(Ynhâld, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Ynhâld) { return Ynhâld.codePointCount(0, Ynhâld.length()); }
    public static List<String> 낱말(String Ynhâld, Locale Taal) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Taal);
        나누개.setText(Ynhâld);
        List<String> ôfrin = new ArrayList<>();
        int Start = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; Start = 끝, 끝 = 나누개.next())
            ôfrin.add(Ynhâld.substring(Start, 끝));
        return ôfrin;
    }
}
