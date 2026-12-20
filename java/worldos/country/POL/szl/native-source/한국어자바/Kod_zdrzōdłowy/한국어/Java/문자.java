// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 Unikod 코드 포인트 수를 구분한다. */
public final class 문자 {
    private 문자() {}
    public static byte[] 부호화(String Zawartość) { return Zawartość.getBytes(StandardCharsets.UTF_8); }
    public static String 복호화(byte[] Zawartość) { return new String(Zawartość, StandardCharsets.UTF_8); }
    public static String 정규화(String Zawartość) { return Normalizer.normalize(Zawartość, Normalizer.Form.NFC); }
    public static int 코드포인트수(String Zawartość) { return Zawartość.codePointCount(0, Zawartość.length()); }
    public static List<String> 낱말(String Zawartość, Locale gŏdka) {
        BreakIterator 나누개 = BreakIterator.getWordInstance(gŏdka);
        나누개.setText(Zawartość);
        List<String> Wynik = new ArrayList<>();
        int 시작 = 나누개.first();
        for (int 끝 = 나누개.next(); 끝 != BreakIterator.DONE; 시작 = 끝, 끝 = 나누개.next())
            Wynik.add(Zawartość.substring(시작, 끝));
        return Wynik;
    }
}
