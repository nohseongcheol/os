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
    public static byte[] 부호화(String эстәлек) { return эстәлек.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] эстәлек) { return new String(эстәлек, StandardCharsets.UTF_8); }
    public static String 정규화(String эстәлек) { return Normalizer.normalize(эстәлек, Normalizer.Form.NFC); }
    public static int 코드포인트수(String эстәлек) { return эстәлек.codePointCount(0, эстәлек.length()); }
    public static List<String> 낱말(String эстәлек, Locale Тел) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Тел);
        나누개.setText(эстәлек);
        List<String> һөҙөмтә = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            һөҙөмтә.add(эстәлек.substring(시작, 끝));
        return һөҙөмтә;
    }
}
