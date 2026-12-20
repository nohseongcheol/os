// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int ਅਸਫਲ_ਕੀਮਤ() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] ਅਯੋਗ_ਮਾਪ = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ਤਰਤੀਬ_ਦੇਣਾ_ਕੀਮਤ ਬਦਲੋ 검사"); }
        Object[] ਪਾਠ_ਸੂਚੀ = new String[2];
        try { ਪਾਠ_ਸੂਚੀ[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ਤਰਤੀਬ_ਦੇਣਾ_ਕੀਮਤ ਟਾਈਪ_ਕਰੋ_ਕੀਮਤ 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, ਪਾਠ_ਸੂਚੀ, 0, 2); } catch (ArrayStoreException e) { System.out.println("ਇਨਸਟੈਂਸ_ਕੀਮਤ ਟਾਈਪ_ਕਰੋ_ਕੀਮਤ 검사"); }
        System.out.println((String)ਪਾਠ_ਸੂਚੀ[0]);
        try { "ਟੈਕਸਟ".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 ਕਲਿਪ"); }
        Integer ਇੱਕ = Integer.valueOf(127), ਦੋ = Integer.valueOf(127); System.out.println(ਇੱਕ == ਦੋ);
        Object 잠금 = new Object(); try { synchronized (잠금) { ਅਸਫਲ_ਕੀਮਤ(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] ਸਮੱਗਰੀ = {0, (byte)128, (byte)255, 10};
        FileOutputStream ਆਉਟਪੁੱਟ = new FileOutputStream("ਬਾਈਟ_ਕੀਮਤ.bin"); ਆਉਟਪੁੱਟ.write(ਸਮੱਗਰੀ); ਆਉਟਪੁੱਟ.flush(); ਆਉਟਪੁੱਟ.close();
        FileInputStream 입력 = new FileInputStream("ਬਾਈਟ_ਕੀਮਤ.bin"); byte[] 읽음 = new byte[8];
        System.out.println(입력.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(입력.read(읽음)); System.out.println(입력.read(읽음, 0, 0)); 입력.close();
        try { 입력.read(); } catch (IOException e) { System.out.println("닫힌 ਫਾਇਲ"); }
    }
}
