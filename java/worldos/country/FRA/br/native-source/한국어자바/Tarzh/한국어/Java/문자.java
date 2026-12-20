// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Unicode 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String Endalc_had) { return Endalc_had.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Endalc_had) { return new String(Endalc_had, StandardCharsets.UTF_8); }
    public static String 정규화(String Endalc_had) { return Normalizer.normalize(Endalc_had, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Endalc_had) { return Endalc_had.codePointCount(0, Endalc_had.length()); }
    public static List<String> 낱말(String Endalc_had, Locale Yezh) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Yezh);
        나누개.setText(Endalc_had);
        List<String> disoc_h = new ArrayList<>();
        int Seveniñ_2 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; Seveniñ_2 = 끝, 끝 = 나누개.next())
            disoc_h.add(Endalc_had.substring(Seveniñ_2, 끝));
        return disoc_h;
    }
}
