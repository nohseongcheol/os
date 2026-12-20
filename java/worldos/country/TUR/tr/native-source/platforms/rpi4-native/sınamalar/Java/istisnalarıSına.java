// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
public class istisnalarıSına {
    static int bölü_işareti(int n) { return 8 / n; }
    static int değeriSonlandır() { try { return bölü_işareti(0); } finally { System.out.println("değeriSonlandır"); } }
    public static void main(String[] a) {
        try { değeriSonlandır(); } catch (ArithmeticException e) { System.out.println("aritmetikDeğer özel_durum"); }
        try { throw new IllegalArgumentException("잘못된 bağımsız_değişkenler 한글😀"); } catch (RuntimeException e) { System.out.println(e.getMessage()); }
        try { String s = null; s.length(); } catch (NullPointerException e) { System.out.println("빈 Başvuru"); }
        try { int[] n = new int[1]; System.out.println(n[2]); } catch (IndexOutOfBoundsException e) { System.out.println("DİZİ_değer klip"); }
        try { Integer.parseInt("2147483648"); } catch (NumberFormatException e) { System.out.println("bilgi klip"); }
        try { Object x = "metin"; Integer n = (Integer)x; } catch (ClassCastException e) { System.out.println("TÜR_değer ÇEVİR_değer"); }
        try { java.io.FileInputStream f = new java.io.FileInputStream("없는파일"); } catch (java.io.IOException e) { System.out.println("dosya özel_durum"); }
        System.out.println("özel_durum işlem_değer_girdi tamamMı");
    }
}
