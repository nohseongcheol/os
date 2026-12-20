// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int xəta_VALUE() { throw new IllegalStateException("작업 중 istisna"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] yanlış_ölçü = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ARRAY_VALUE CONVERT_VALUE 검사"); }
        Object[] SMS_Siyahı = new String[2];
        try { SMS_Siyahı[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ARRAY_VALUE TYPE_VALUE 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Siyahı, 0, 2); } catch (ArrayStoreException e) { System.out.println("nümunə_VALUE TYPE_VALUE 검사"); }
        System.out.println((String)SMS_Siyahı[0]);
        try { "Mətn".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 klip"); }
        Integer bir = Integer.valueOf(127), iki = Integer.valueOf(127); System.out.println(bir == iki);
        Object 잠금 = new Object(); try { synchronized (잠금) { xəta_VALUE(); } } catch (IllegalStateException e) { System.out.println("잠금 istisna"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] verilənlər = {0, (byte)128, (byte)255, 10};
        FileOutputStream çıxış = new FileOutputStream("bayt_VALUE.bin"); çıxış.write(verilənlər); çıxış.flush(); çıxış.close();
        FileInputStream giriş = new FileInputStream("bayt_VALUE.bin"); byte[] 읽음 = new byte[8];
        System.out.println(giriş.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(giriş.read(읽음)); System.out.println(giriş.read(읽음, 0, 0)); giriş.close();
        try { giriş.read(); } catch (IOException e) { System.out.println("닫힌 FAYL"); }
    }
}
