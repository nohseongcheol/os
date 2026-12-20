// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Yunikhodi 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String Leswi_nga_endzeni) { return Leswi_nga_endzeni.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Leswi_nga_endzeni) { return new String(Leswi_nga_endzeni, StandardCharsets.UTF_8); }
    public static String 정규화(String Leswi_nga_endzeni) { return Normalizer.normalize(Leswi_nga_endzeni, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Leswi_nga_endzeni) { return Leswi_nga_endzeni.codePointCount(0, Leswi_nga_endzeni.length()); }
    public static List<String> 낱말(String Leswi_nga_endzeni, Locale ririmi) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(ririmi);
        나누개.setText(Leswi_nga_endzeni);
        List<String> 결과 = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            결과.add(Leswi_nga_endzeni.substring(시작, 끝));
        return 결과;
    }
}
