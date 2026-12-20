// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int ناڪامي_قدر() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ترتيب_قدر_ed437109 변환 검사"); }
        Object[] متن_فهرست = new String[2];
        try { متن_فهرست[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ترتيب_قدر_ed437109 قسم_قدر 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, متن_فهرست, 0, 2); } catch (ArrayStoreException e) { System.out.println("نقل_قدر قسم_قدر 검사"); }
        System.out.println((String)متن_فهرست[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 تراشه"); }
        Integer هڪ = Integer.valueOf(127), ٻَه = Integer.valueOf(127); System.out.println(هڪ == ٻَه);
        Object 잠금 = new Object(); try { synchronized (잠금) { ناڪامي_قدر(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] ڪوائف = {0, (byte)128, (byte)255, 10};
        FileOutputStream آئوٽ_پٽ = new FileOutputStream("بائٽ_قدر.bin"); آئوٽ_پٽ.write(ڪوائف); آئوٽ_پٽ.flush(); آئوٽ_پٽ.close();
        FileInputStream اِن_پُٽ = new FileInputStream("بائٽ_قدر.bin"); byte[] 읽음 = new byte[8];
        System.out.println(اِن_پُٽ.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(اِن_پُٽ.read(읽음)); System.out.println(اِن_پُٽ.read(읽음, 0, 0)); اِن_پُٽ.close();
        try { اِن_پُٽ.read(); } catch (IOException e) { System.out.println("닫힌 فائل"); }
    }
}
