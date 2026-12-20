// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int عدم_موفقیت_مقدار() { throw new IllegalStateException("작업 중 استثنا"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] بی_اعتبار_سنجش = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("آرايه_مقدار تبدیل 검사"); }
        Object[] متن_لیست = new String[2];
        try { متن_لیست[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("آرايه_مقدار تایپ_کردن_مقدار 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, متن_لیست, 0, 2); } catch (ArrayStoreException e) { System.out.println("کپی_مقدار تایپ_کردن_مقدار 검사"); }
        System.out.println((String)متن_لیست[0]);
        try { "متن".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 کلیپ"); }
        Integer یَک = Integer.valueOf(127), دُو = Integer.valueOf(127); System.out.println(یَک == دُو);
        Object 잠금 = new Object(); try { synchronized (잠금) { عدم_موفقیت_مقدار(); } } catch (IllegalStateException e) { System.out.println("잠금 استثنا"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] داده_ها = {0, (byte)128, (byte)255, 10};
        FileOutputStream خروجی = new FileOutputStream("بایت_مقدار.bin"); خروجی.write(داده_ها); خروجی.flush(); خروجی.close();
        FileInputStream ورودی = new FileInputStream("بایت_مقدار.bin"); byte[] 읽음 = new byte[8];
        System.out.println(ورودی.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(ورودی.read(읽음)); System.out.println(ورودی.read(읽음, 0, 0)); ورودی.close();
        try { ورودی.read(); } catch (IOException e) { System.out.println("닫힌 پرونده"); }
    }
}
