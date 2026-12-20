// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Јава;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Уникод 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String Садржај) { return Садржај.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Садржај) { return new String(Садржај, StandardCharsets.UTF_8); }
    public static String 정규화(String Садржај) { return Normalizer.normalize(Садржај, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Садржај) { return Садржај.codePointCount(0, Садржај.length()); }
    public static List<String> 낱말(String Садржај, Locale језик) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(језик);
        나누개.setText(Садржај);
        List<String> ИСХОД = new ArrayList<>();
        int Покрени = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; Покрени = 끝, 끝 = 나누개.next())
            ИСХОД.add(Садржај.substring(Покрени, 끝));
        return ИСХОД;
    }
}
