// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int হৰণ(int n) { return 8 / n; }
    static int 마무리() { try { return হৰণ(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 예외"); }
        try { throw new IllegalArgumentException("잘못된 তৰ্কসমূহ 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 참조"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("শৃঙ্খলা_মান ক্লিপ"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("পূর্ণ_সংখ্যা ক্লিপ"); }
        try { Object x = "টেক্সট"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("প্ৰকাৰ_মান ৰূপান্তৰ_কৰক"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("নথিপত্ৰ 예외"); }
        System.out.println("예외 প্ৰক্ৰিয়া_মান_প্রবিষ্ট 완료");
    }
}
