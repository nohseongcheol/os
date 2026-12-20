// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int signe_de_dividir(int n) { return 8 / n; }
    static int 마무리() { try { return signe_de_dividir(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 excepció"); }
        try { throw new IllegalArgumentException("잘못된 argument 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 Referència"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("MATRIU_VALOR clip"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("nombre_enter clip"); }
        try { Object x = "글"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("TIPUS_VALOR CONVERT_VALOR"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("Fitxer excepció"); }
        System.out.println("excepció Procés_VALOR_introducció 완료");
    }
}
