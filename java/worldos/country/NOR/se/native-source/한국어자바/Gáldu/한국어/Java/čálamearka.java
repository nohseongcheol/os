// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 유니코드 코드 포인트 수를 구분한다. */
public final class čálamearka {
    private čálamearka() {}
    public static byte[] 부호화(String sisdoallu) { return sisdoallu.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] sisdoallu) { return new String(sisdoallu, StandardCharsets.UTF_8); }
    public static String 정규화(String sisdoallu) { return Normalizer.normalize(sisdoallu, Normalizer.Form.NFC); }
    public static int 코드포인트수(String sisdoallu) { return sisdoallu.codePointCount(0, sisdoallu.length()); }
    public static List<String> 낱말(String sisdoallu, Locale Giella) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Giella);
        나누개.setText(sisdoallu);
        List<String> boađus = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            boađus.add(sisdoallu.substring(시작, 끝));
        return boađus;
    }
}
