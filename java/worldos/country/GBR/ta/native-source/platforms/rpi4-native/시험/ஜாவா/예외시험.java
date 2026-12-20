// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class 예외시험 {
    static int வகுத்தற்குறி(int n) { return 8 / n; }
    static int 마무리() { try { return வகுத்தற்குறி(0); } finally { System.out.println("마무리"); } }
    public static void main(String[] a) {
        try { 마무리(); } catch (ArithmeticException e) { System.out.println("산술 விதிவிலக்கு"); }
        try { throw new IllegalArgumentException("잘못된 செயலுருபுகள் 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 மேற்கோள்"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("கோவை_மதிப்பு_ed437109 கிளிப்"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("முழு_எண் கிளிப்"); }
        try { Object x = "உரை"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("வகை_மதிப்பு மாற்று"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("கோப்பின்_பெயர் விதிவிலக்கு"); }
        System.out.println("விதிவிலக்கு செயலகம்_மதிப்பு_உள்ளீடு 완료");
    }
}
