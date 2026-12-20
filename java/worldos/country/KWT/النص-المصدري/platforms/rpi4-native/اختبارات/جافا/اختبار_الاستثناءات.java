// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class اختبار_الاستثناءات {
    static int قسمة_القيم(int n) { return 8 / n; }
    static int إنهاء_القيمة() { try { return قسمة_القيم(0); } finally { System.out.println("إنهاء_القيمة"); } }
    public static void main(String[] a) {
        try { إنهاء_القيمة(); } catch (ArithmeticException e) { System.out.println("قيمة_حسابية استثناء"); }
        try { throw new IllegalArgumentException("잘못된 وسائط 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 مرجع"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("صفيف_قيمة يقص"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("عدد_صحيح يقص"); }
        try { Object x = "نص"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("نوع_قيمة تحويل_قيمة"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("ملف استثناء"); }
        System.out.println("استثناء عملية_قيمة_إدخال مكتمل");
    }
}
