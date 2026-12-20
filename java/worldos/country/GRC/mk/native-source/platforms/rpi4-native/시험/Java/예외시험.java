// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int делење(int n) { return 8 / n; }
    static int 마무리() { try { return делење(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 исклучок"); }
        try { throw new IllegalArgumentException("잘못된 Аргументи 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 Референци"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("низа_VALUE клип"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("цел_број клип"); }
        try { Object x = "Текст"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("TYPE_VALUE CONVERT_VALUE"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("Датотека исклучок"); }
        System.out.println("исклучок Процес_VALUE_внес 완료");
    }
}
