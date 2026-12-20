// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int división(int n) { return 8 / n; }
    static int 마무리() { try { return división(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 excepción"); }
        try { throw new IllegalArgumentException("잘못된 Argumentos 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 Material_de_referencia"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("MATRIZ_VALOR clip"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("número_enteiro clip"); }
        try { Object x = "Texto"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("TIPO_VALOR CONVERTER_VALOR"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("Ficheiro excepción"); }
        System.out.println("excepción Proceso_VALOR_introdución 완료");
    }
}
