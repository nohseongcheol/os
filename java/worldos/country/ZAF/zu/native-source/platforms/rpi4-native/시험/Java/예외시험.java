// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int uphawu_lokwahlukanisa_oluwugqinsi(int n) { return 8 / n; }
    static int 마무리() { try { return uphawu_lokwahlukanisa_oluwugqinsi(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 예외"); }
        try { throw new IllegalArgumentException("잘못된 인수 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 Ireferensi"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("AMALUNGU_AFANAYO_inani isiqeshana"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("inamba isiqeshana"); }
        try { Object x = "Itekisi"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("thayipha_inani 변환"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("Ihele 예외"); }
        System.out.println("예외 Inqubo_inani_okufakwayo 완료");
    }
}
