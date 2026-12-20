// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class testarExceções {
    static int dividirOperandos(int n) { return 8 / n; }
    static int finalizarValor() { try { return dividirOperandos(0); } finally { System.out.println("finalizarValor"); } }
    public static void main(String[] a) {
        try { finalizarValor(); } catch (ArithmeticException e) { System.out.println("valorAritmético exceção"); }
        try { throw new IllegalArgumentException("잘못된 argumentos 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 Referência"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("MATRIZ_VALOR recortar"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("inteiro recortar"); }
        try { Object x = "texto"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("TIPO_VALOR CONVERTER_VALOR"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("ficheiro exceção"); }
        System.out.println("exceção Processo_VALOR_entrada estáConcluído");
    }
}
