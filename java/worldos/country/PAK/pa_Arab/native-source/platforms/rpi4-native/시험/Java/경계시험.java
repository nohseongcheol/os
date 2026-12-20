// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int ناکامی_قدر() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ایرے_قدر 변환 검사"); }
        Object[] متن_فرست = new String[2];
        try { متن_فرست[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ایرے_قدر ٹائپ_کرو_قدر 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, متن_فرست, 0, 2); } catch (ArrayStoreException e) { System.out.println("نقل_قدر ٹائپ_کرو_قدر 검사"); }
        System.out.println((String)متن_فرست[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 تراشہ"); }
        Integer ہک = Integer.valueOf(127), دو = Integer.valueOf(127); System.out.println(ہک == دو);
        Object 잠금 = new Object(); try { synchronized (잠금) { ناکامی_قدر(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] کوائف = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("بائٹ_قدر.bin"); 출력.write(کوائف); 출력.flush(); 출력.close();
        FileInputStream 입력 = new FileInputStream("بائٹ_قدر.bin"); byte[] 읽음 = new byte[8];
        System.out.println(입력.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(입력.read(읽음)); System.out.println(입력.read(읽음, 0, 0)); 입력.close();
        try { 입력.read(); } catch (IOException e) { System.out.println("닫힌 فائل"); }
    }
}
