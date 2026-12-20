// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int ହରଣ_କରିବା(int n) { return 8 / n; }
    static int 마무리() { try { return ହରଣ_କରିବା(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 ବ୍ୟତିକ୍ରମ"); }
        try { throw new IllegalArgumentException("잘못된 ସ୍ୱତନ୍ତ୍ରଚରଗୁଡ଼ିକ 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 ପ୍ରସଙ୍ଗ"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("ଆରେ_ମୂଲ୍ୟ କ୍ଲିପ୍"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("ଇଣ୍ଟିଜର କ୍ଲିପ୍"); }
        try { Object x = "ପାଠ୍ଯ"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("ଟାଇପ୍_କରିବା_ମୂଲ୍ୟ ରୂପାନ୍ତରିତ_କରନ୍ତୁ"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("ଫାଇଲ ବ୍ୟତିକ୍ରମ"); }
        System.out.println("ବ୍ୟତିକ୍ରମ ପ୍ରୋସେସ୍_ମୂଲ୍ୟ_ଏଣ୍ଟ୍ରି 완료");
    }
}
