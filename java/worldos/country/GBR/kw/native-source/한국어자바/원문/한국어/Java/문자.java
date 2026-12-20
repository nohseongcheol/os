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
    public static byte[] 부호화(String dalgh) { return dalgh.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] dalgh) { return new String(dalgh, StandardCharsets.UTF_8); }
    public static String 정규화(String dalgh) { return Normalizer.normalize(dalgh, Normalizer.Form.NFC); }
    public static int 코드포인트수(String dalgh) { return dalgh.codePointCount(0, dalgh.length()); }
    public static List<String> 낱말(String dalgh, Locale yeth) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(yeth);
        나누개.setText(dalgh);
        List<String> holyans = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            holyans.add(dalgh.substring(시작, 끝));
        return holyans;
    }
}
