// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class testUitzonderingen {
    static int delen(int n) { return 8 / n; }
    static int voltooiWaarde() { try { return delen(0); } finally { System.out.println("voltooiWaarde"); } }
    public static void main(String[] a) {
        try { voltooiWaarde(); } catch (ArithmeticException e) { System.out.println("rekenwaarde uitzondering"); }
        try { throw new IllegalArgumentException("잘못된 argumenten 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 verwijzen"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("MATRIX_WAARDE clip"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("geheel_getal clip"); }
        try { Object x = "tekst"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("TYPE_WAARDE CONVERTEREN_WAARDE"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("bestand uitzondering"); }
        System.out.println("uitzondering Proces_WAARDE_invoer isVoltooid");
    }
}
