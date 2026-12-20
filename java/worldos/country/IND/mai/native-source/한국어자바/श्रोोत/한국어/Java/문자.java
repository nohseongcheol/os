// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 यूनिकोड 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String विषय) { return विषय.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] विषय) { return new String(विषय, StandardCharsets.UTF_8); }
    public static String 정규화(String विषय) { return Normalizer.normalize(विषय, Normalizer.Form.NFC); }
    public static int 코드포인트수(String विषय) { return विषय.codePointCount(0, विषय.length()); }
    public static List<String> 낱말(String विषय, Locale भाषा) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(भाषा);
        나누개.setText(विषय);
        List<String> नतीजा = new ArrayList<>();
        int चलाबू = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; चलाबू = 끝, 끝 = 나누개.next())
            नतीजा.add(विषय.substring(चलाबू, 끝));
        return नतीजा;
    }
}
