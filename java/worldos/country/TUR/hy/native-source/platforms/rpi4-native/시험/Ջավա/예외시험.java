// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int բաժանում(int n) { return 8 / n; }
    static int 마무리() { try { return բաժանում(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 예외"); }
        try { throw new IllegalArgumentException("잘못된 արգումենտ 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 Տեղեկատուներ"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("ԶԱՆԳՎԱԾ_արժեք հոլովակ"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("ամբողջ_թիվ հոլովակ"); }
        try { Object x = "Տեքստ"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("մուտքագրել_արժեք 변환"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("Ֆայլ 예외"); }
        System.out.println("예외 Ընթացք_արժեք_մուտքագրում 완료");
    }
}
