// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int отказ_стойност() { throw new IllegalStateException("작업 중 изключение"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] невалиден_мярка = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("масив_стойност преобразувам_стойност 검사"); }
        Object[] Текст_Списък = new String[2];
        try { Текст_Списък[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("масив_стойност Тип_стойност 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, Текст_Списък, 0, 2); } catch (ArrayStoreException e) { System.out.println("копирам_стойност Тип_стойност 검사"); }
        System.out.println((String)Текст_Списък[0]);
        try { "Текст".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 клип"); }
        Integer едно = Integer.valueOf(127), два = Integer.valueOf(127); System.out.println(едно == два);
        Object заключване_стойност = new Object(); try { synchronized (заключване_стойност) { отказ_стойност(); } } catch (IllegalStateException e) { System.out.println("заключване_стойност изключение"); }
        synchronized (заключване_стойност) { System.out.println("заключване_стойност 회수"); }
        byte[] данни = {0, (byte)128, (byte)255, 10};
        FileOutputStream Изход = new FileOutputStream("байт_стойност.bin"); Изход.write(данни); Изход.flush(); Изход.close();
        FileInputStream Вход = new FileInputStream("байт_стойност.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Вход.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Вход.read(읽음)); System.out.println(Вход.read(읽음, 0, 0)); Вход.close();
        try { Вход.read(); } catch (IOException e) { System.out.println("닫힌 Файл"); }
    }
}
