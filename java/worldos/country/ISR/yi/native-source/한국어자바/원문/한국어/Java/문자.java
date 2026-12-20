// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 유니코드 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String אינהאַלט) { return אינהאַלט.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] אינהאַלט) { return new String(אינהאַלט, StandardCharsets.UTF_8); }
    public static String 정규화(String אינהאַלט) { return Normalizer.normalize(אינהאַלט, Normalizer.Form.NFC); }
    public static int 코드포인트수(String אינהאַלט) { return אינהאַלט.codePointCount(0, אינהאַלט.length()); }
    public static List<String> 낱말(String אינהאַלט, Locale שפּראַך) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(שפּראַך);
        나누개.setText(אינהאַלט);
        List<String> רעזולטאַט = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            רעזולטאַט.add(אינהאַלט.substring(시작, 끝));
        return רעזולטאַט;
    }
}
