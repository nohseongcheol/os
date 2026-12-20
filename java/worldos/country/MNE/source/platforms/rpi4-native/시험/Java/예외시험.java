// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int crni_znak_za_deljenje(int n) { return 8 / n; }
    static int 마무리() { try { return crni_znak_za_deljenje(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 izuzetak"); }
        try { throw new IllegalArgumentException("잘못된 Argumenti 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 referenca"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("niz_VALUE klip"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("ceo_broj klip"); }
        try { Object x = "글"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("tip_VALUE CONVERT_VALUE"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("Datoteka izuzetak"); }
        System.out.println("izuzetak Proces_VALUE_stavka 완료");
    }
}
