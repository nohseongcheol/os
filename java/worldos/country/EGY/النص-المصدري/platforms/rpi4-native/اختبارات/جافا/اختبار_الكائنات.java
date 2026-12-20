// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
interface يمكن_الحساب { int قيمة(); }
class خلفية_قيمة { static int إعداد = 7; int رقم; String اسم; خلفية_قيمة(int رقم) { this.رقم = رقم; اسم = "خلفية_قيمة"; } int قيمة() { return رقم; } }
class فرع_قيمة extends خلفية_قيمة implements يمكن_الحساب { فرع_قيمة(int رقم) { super(رقم); اسم = "فرع_قيمة"; } public int قيمة() { return رقم * إعداد; } }
public class اختبار_الكائنات {
    static int حالة_أولية = خلفية_قيمة.إعداد + 2;
    static int فرع(int رقم) { switch (رقم) { case 1: return 12; case 2: return 23; case 3: return 34; default: return -1; } }
    static int قيمة_متناثرة(int رقم) { switch (رقم) { case -1: return 91; case 100: return 92; default: return 90; } }
    public static void main(String[] وسائط) {
        فرع_قيمة المعامل_الثاني = new فرع_قيمة(6); خلفية_قيمة المعامل_الثالث = المعامل_الثاني; يمكن_الحساب المعامل_الرابع = المعامل_الثاني;
        System.out.println(حالة_أولية + ":" + المعامل_الثاني.اسم + ":" + المعامل_الثالث.قيمة() + ":" + المعامل_الرابع.قيمة());
        System.out.println((المعامل_الثالث instanceof فرع_قيمة) + ":" + (المعامل_الثالث instanceof يمكن_الحساب) + ":" + فرع(2) + ":" + قيمة_متناثرة(100));
        Object[] صفيف_قيمة = new Object[3]; صفيف_قيمة[0] = المعامل_الثاني; صفيف_قيمة[1] = "한글😀"; System.gc();
        System.out.println(((فرع_قيمة)صفيف_قيمة[0]).قيمة()); System.out.println((String)صفيف_قيمة[1]);
        int[] قائمة_الأعداد = {1, 2, 3, 4}; System.arraycopy(قائمة_الأعداد, 0, قائمة_الأعداد, 1, 3); System.out.println(قائمة_الأعداد[3]);
        byte[] بايت_قيمة = new byte[1]; بايت_قيمة[0] = (byte)255; char[] المحارف = {'한'}; short[] قيمته_قصيرة = {(short)65535}; boolean[] منطقي_قيمة = {true};
        System.out.println(بايت_قيمة[0] + ":" + المحارف[0] + ":" + قيمته_قصيرة[0] + ":" + منطقي_قيمة[0]);
    }
}
