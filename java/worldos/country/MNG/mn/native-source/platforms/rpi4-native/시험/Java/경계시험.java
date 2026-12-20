// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int гэмтэл_утга() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("олонлог_утга 변환 검사"); }
        Object[] Бичвэр_Жагсаалт = new String[2];
        try { Бичвэр_Жагсаалт[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("олонлог_утга бичих_утга 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, Бичвэр_Жагсаалт, 0, 2); } catch (ArrayStoreException e) { System.out.println("хуулах_утга бичих_утга 검사"); }
        System.out.println((String)Бичвэр_Жагсаалт[0]);
        try { "Бичвэр".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 клип"); }
        Integer нэг = Integer.valueOf(127), хоёр = Integer.valueOf(127); System.out.println(нэг == хоёр);
        Object 잠금 = new Object(); try { synchronized (잠금) { гэмтэл_утга(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] өгөгдөл = {0, (byte)128, (byte)255, 10};
        FileOutputStream Хариу = new FileOutputStream("байт_утга.bin"); Хариу.write(өгөгдөл); Хариу.flush(); Хариу.close();
        FileInputStream Оролт = new FileInputStream("байт_утга.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Оролт.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Оролт.read(읽음)); System.out.println(Оролт.read(읽음, 0, 0)); Оролт.close();
        try { Оролт.read(); } catch (IOException e) { System.out.println("닫힌 Файл"); }
    }
}
