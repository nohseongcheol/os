// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int סימן_חילוק(int n) { return 8 / n; }
    static int 마무리() { try { return סימן_חילוק(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 חריגה"); }
        try { throw new IllegalArgumentException("잘못된 ארגומנטים 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 הפנה"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("מערך_ערך לגזור"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("מספר_שלם לגזור"); }
        try { Object x = "טקסט"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("כתב_ערך המר_ערך"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("קובץ חריגה"); }
        System.out.println("חריגה תהליך_ערך_ערך 완료");
    }
}
