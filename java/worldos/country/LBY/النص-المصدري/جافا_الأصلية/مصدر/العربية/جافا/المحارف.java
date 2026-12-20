// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.جافا;

import java.nio.charset.StandardCharsets;
import java.text.BreakIterator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** UTF-16 char 수와 يطابق_ثابت_UTF8 رمز_قيمة_f3cd31ee 포인트 수를 구분한다. */
public final class المحارف {
    private المحارف() {}
    public static byte[] يرمّز(String محتوى_قيمة) { return محتوى_قيمة.getBytes(StandardCharsets.UTF_8); }
    public static String يفك_التشفير_بيانات(byte[] محتوى_قيمة) { return new String(محتوى_قيمة, StandardCharsets.UTF_8); }
    public static String يقلل_التكرار_قيمة(String محتوى_قيمة) { return Normalizer.normalize(محتوى_قيمة, Normalizer.Form.NFC); }
    public static int عدد_نقاط_الترميز(String محتوى_قيمة) { return محتوى_قيمة.codePointCount(0, محتوى_قيمة.length()); }
    public static List<String> وحدة_معجمية(String محتوى_قيمة, Locale لغة) {
        BreakIterator قيمة_المقسوم_عليه = BreakIterator.getWordInstance(لغة);
        قيمة_المقسوم_عليه.setText(محتوى_قيمة);
        List<String> نتيجة = new ArrayList<>();
        int تشغيل = قيمة_المقسوم_عليه.first();
        for (int النهاية = قيمة_المقسوم_عليه.next(); النهاية != BreakIterator.DONE; تشغيل = النهاية, النهاية = قيمة_المقسوم_عليه.next())
            نتيجة.add(محتوى_قيمة.substring(تشغيل, النهاية));
        return نتيجة;
    }
}
