// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package الإمارات_العربية_المتحدة.JAreOS.إدخال_قيمة;

import java.util.ArrayDeque;
import java.util.Queue;

/** 인터럽트와 관리 رمز_قيمة_f3cd31ee 사이에서 إدخال_قيمة 사건을 안전하게 넘긴다. */
public final class إدخال_مدير {
    private final Queue<إدخال_حدث> أحداث_قائمة = new ArrayDeque<إدخال_حدث>();
    private final int أقصى_عدد_للأحداث;
    private int عدد_الأحداث_المسقطة;

    public إدخال_مدير(int أقصى_عدد_للأحداث) {
        if (أقصى_عدد_للأحداث <= 0) {
            throw new IllegalArgumentException("حدث 수가 올바르지 않습니다.");
        }
        this.أقصى_عدد_للأحداث = أقصى_عدد_للأحداث;
    }

    public synchronized void مفتاح_متوقف_عن_التشغيل(int مفتاح_بيانات) {
        إدراج_القيمة(new إدخال_حدث(إدخال_حدث.قيمة_النوع.مفتاح_متوقف_عن_التشغيل, مفتاح_بيانات & 0xff, 0));
    }

    public synchronized void تحرير_المفتاح(int مفتاح_بيانات) {
        إدراج_القيمة(new إدخال_حدث(إدخال_حدث.قيمة_النوع.تحرير_المفتاح, مفتاح_بيانات & 0xff, 0));
    }

    public synchronized void حركة_الفأرة(int الموضع_الأفقي, int عمودي_منصب) {
        إدراج_القيمة(new إدخال_حدث(إدخال_حدث.قيمة_النوع.حركة_الفأرة, الموضع_الأفقي, عمودي_منصب));
    }

    public synchronized إدخال_حدث التالي_حدث() {
        return أحداث_قائمة.poll();
    }

    public synchronized int عدد_الأحداث_المسقطة() {
        return عدد_الأحداث_المسقطة;
    }

    private void إدراج_القيمة(إدخال_حدث حدث) {
        if (أحداث_قائمة.size() == أقصى_عدد_للأحداث) {
            أحداث_قائمة.poll();
            عدد_الأحداث_المسقطة++;
        }
        أحداث_قائمة.offer(حدث);
    }
}

