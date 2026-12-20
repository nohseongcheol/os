// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int paryškintas_dalybos_ženklas(int n) { return 8 / n; }
    static int 마무리() { try { return paryškintas_dalybos_ženklas(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 išimtis"); }
        try { throw new IllegalArgumentException("잘못된 Argumentai 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 nuoroda"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("ARRAY_VALUE klipas"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("sveikasis_skaičius klipas"); }
        try { Object x = "Tekstas"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("TYPE_VALUE CONVERT_VALUE"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("Failas išimtis"); }
        System.out.println("išimtis Procesas_VALUE_įrašas 완료");
    }
}
