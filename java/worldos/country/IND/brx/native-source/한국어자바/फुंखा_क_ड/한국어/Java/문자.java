// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 इउनिक_ड 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String थानाय_आयदा) { return थानाय_आयदा.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] थानाय_आयदा) { return new String(थानाय_आयदा, StandardCharsets.UTF_8); }
    public static String 정규화(String थानाय_आयदा) { return Normalizer.normalize(थानाय_आयदा, Normalizer.Form.NFC); }
    public static int 코드포인트수(String थानाय_आयदा) { return थानाय_आयदा.codePointCount(0, थानाय_आयदा.length()); }
    public static List<String> 낱말(String थानाय_आयदा, Locale राव) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(राव);
        나누개.setText(थानाय_आयदा);
        List<String> फिथाय = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            फिथाय.add(थानाय_आयदा.substring(시작, 끝));
        return फिथाय;
    }
}
