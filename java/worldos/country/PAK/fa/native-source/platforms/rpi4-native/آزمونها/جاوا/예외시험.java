// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int تقسیم_کردن(int n) { return 8 / n; }
    static int 마무리() { try { return تقسیم_کردن(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 استثنا"); }
        try { throw new IllegalArgumentException("잘못된 نشانوندها 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 مرجع"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("آرايه_مقدار کلیپ"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("عدد_صحیح کلیپ"); }
        try { Object x = "متن"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("تایپ_کردن_مقدار تبدیل"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("پرونده استثنا"); }
        System.out.println("استثنا فرآیند_مقدار_ورودی 완료");
    }
}
