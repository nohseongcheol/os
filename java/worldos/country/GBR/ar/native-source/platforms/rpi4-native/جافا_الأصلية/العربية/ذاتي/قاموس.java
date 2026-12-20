// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package العربية.ذاتي;
import java.util.HashMap;
/** قاموس(辭典): 찾는 الكلمات_نص(مادة_المفتاح)에 값을 대응시킨다. */
public final class قاموس {
    private final HashMap<String, String> إدخال_قيمة_962f286b = new HashMap<String, String>();
    public String إدراج_القيمة(String مادة_المفتاح, String قيمة) { return إدخال_قيمة_962f286b.put(مادة_المفتاح, قيمة); }
    public String بحث_إدخال(String مادة_المفتاح) { return إدخال_قيمة_962f286b.get(مادة_المفتاح); }
    public boolean موجود_بالفعل(String مادة_المفتاح) { return إدخال_قيمة_962f286b.containsKey(مادة_المفتاح); }
    public String مسح_إدخال(String مادة_المفتاح) { return إدخال_قيمة_962f286b.remove(مادة_المفتاح); }
    public int حجم() { return إدخال_قيمة_962f286b.size(); }
    public void مسح_المحتويات() { إدخال_قيمة_962f286b.clear(); }
}
