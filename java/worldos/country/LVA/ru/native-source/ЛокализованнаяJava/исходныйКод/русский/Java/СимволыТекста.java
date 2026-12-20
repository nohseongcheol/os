// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package русский.Java;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 совпадаетКонстантаUTF8 кодовое_значение 포인트 수를 구분한다. */
public final class СимволыТекста {
    private СимволыТекста() {}
    public static byte[] кодировать(String контент_ЗНАЧЕН) { return контент_ЗНАЧЕН.getBytes(StandardCharsets.UTF_8); }
    public static String расшифровать_данные(byte[] контент_ЗНАЧЕН) { return new String(контент_ЗНАЧЕН, StandardCharsets.UTF_8); }
    public static String нормализовать_ЗНАЧЕН(String контент_ЗНАЧЕН) { return Normalizer.normalize(контент_ЗНАЧЕН, Normalizer.Form.NFC); }
    public static int код_знака_СЧЁТ(String контент_ЗНАЧЕН) { return контент_ЗНАЧЕН.codePointCount(0, контент_ЗНАЧЕН.length()); }
    public static List<String> лексема(String контент_ЗНАЧЕН, Locale Язык) {
        BreakIterator значениеДелителя = BreakIterator.getWordInstance(Язык);
        значениеДелителя.setText(контент_ЗНАЧЕН);
        List<String> результат = new ArrayList<>();
        int запустить = значениеДелителя.first();
        for (int конец = значениеДелителя.next(); конец != BreakIterator.DONE; запустить = конец, конец = значениеДелителя.next())
            результат.add(контент_ЗНАЧЕН.substring(запустить, конец));
        return результат;
    }
}
