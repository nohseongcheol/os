// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int شکستهێنان_نرخ() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ڕیزی_داتا_نرخ ـگۆڕین 검사"); }
        Object[] دەق_لیست = new String[2];
        try { دەق_لیست[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ڕیزی_داتا_نرخ چاپکردن_نرخ 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, دەق_لیست, 0, 2); } catch (ArrayStoreException e) { System.out.println("کۆپی_نرخ چاپکردن_نرخ 검사"); }
        System.out.println((String)دەق_لیست[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 کلیپ"); }
        Integer یەک = Integer.valueOf(127), دوو = Integer.valueOf(127); System.out.println(یەک == دوو);
        Object 잠금 = new Object(); try { synchronized (잠금) { شکستهێنان_نرخ(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] دەیتا = {0, (byte)128, (byte)255, 10};
        FileOutputStream دەرخستە = new FileOutputStream("بایت_نرخ.bin"); دەرخستە.write(دەیتا); دەرخستە.flush(); دەرخستە.close();
        FileInputStream تێخستە = new FileInputStream("بایت_نرخ.bin"); byte[] 읽음 = new byte[8];
        System.out.println(تێخستە.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(تێخستە.read(읽음)); System.out.println(تێخستە.read(읽음, 0, 0)); تێخستە.close();
        try { تێخستە.read(); } catch (IOException e) { System.out.println("닫힌 فایل"); }
    }
}
