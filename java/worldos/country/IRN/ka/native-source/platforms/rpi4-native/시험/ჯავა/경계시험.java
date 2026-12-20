// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int მარცხი_მნიშვნელობა() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] არასწორი_გაზომვა = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("მასივი_მნიშვნელობა გარდაქმნა 검사"); }
        Object[] ტექსტი_სია = new String[2];
        try { ტექსტი_სია[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("მასივი_მნიშვნელობა აკრეფა_მნიშვნელობა 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, ტექსტი_სია, 0, 2); } catch (ArrayStoreException e) { System.out.println("ასლი_მნიშვნელობა აკრეფა_მნიშვნელობა 검사"); }
        System.out.println((String)ტექსტი_სია[0]);
        try { "ტექსტი".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 კლიპი"); }
        Integer ერთი = Integer.valueOf(127), ორი = Integer.valueOf(127); System.out.println(ერთი == ორი);
        Object 잠금 = new Object(); try { synchronized (잠금) { მარცხი_მნიშვნელობა(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] მონაცემები = {0, (byte)128, (byte)255, 10};
        FileOutputStream გამოტანა = new FileOutputStream("ბაიტი_მნიშვნელობა.bin"); გამოტანა.write(მონაცემები); გამოტანა.flush(); გამოტანა.close();
        FileInputStream 입력 = new FileInputStream("ბაიტი_მნიშვნელობა.bin"); byte[] 읽음 = new byte[8];
        System.out.println(입력.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(입력.read(읽음)); System.out.println(입력.read(읽음, 0, 0)); 입력.close();
        try { 입력.read(); } catch (IOException e) { System.out.println("닫힌 ფაილი"); }
    }
}
