// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int неуспјех_вриједност() { throw new IllegalStateException("작업 중 изузетак"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] неважеће_мера = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("низ_вриједност конвертовати_вриједност 검사"); }
        Object[] Текст_Листа = new String[2];
        try { Текст_Листа[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("низ_вриједност тип_вриједност 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, Текст_Листа, 0, 2); } catch (ArrayStoreException e) { System.out.println("инстанца_вриједност тип_вриједност 검사"); }
        System.out.println((String)Текст_Листа[0]);
        try { "Текст".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 клип"); }
        Integer један = Integer.valueOf(127), два = Integer.valueOf(127); System.out.println(један == два);
        Object 잠금 = new Object(); try { synchronized (잠금) { неуспјех_вриједност(); } } catch (IllegalStateException e) { System.out.println("잠금 изузетак"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] подаци = {0, (byte)128, (byte)255, 10};
        FileOutputStream Излаз = new FileOutputStream("бајт_вриједност.bin"); Излаз.write(подаци); Излаз.flush(); Излаз.close();
        FileInputStream Унос = new FileInputStream("бајт_вриједност.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Унос.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Унос.read(읽음)); System.out.println(Унос.read(읽음, 0, 0)); Унос.close();
        try { Унос.read(); } catch (IOException e) { System.out.println("닫힌 Датотека"); }
    }
}
