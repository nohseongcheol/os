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
    public static byte[] 부호화(String Wobsah) { return Wobsah.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Wobsah) { return new String(Wobsah, StandardCharsets.UTF_8); }
    public static String 정규화(String Wobsah) { return Normalizer.normalize(Wobsah, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Wobsah) { return Wobsah.codePointCount(0, Wobsah.length()); }
    public static List<String> 낱말(String Wobsah, Locale Rěč) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(Rěč);
        나누개.setText(Wobsah);
        List<String> Wuslědk = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            Wuslědk.add(Wobsah.substring(시작, 끝));
        return Wuslědk;
    }
}
