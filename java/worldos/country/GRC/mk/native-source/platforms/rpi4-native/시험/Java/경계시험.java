// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int неуспех_VALUE() { throw new IllegalStateException("작업 중 исклучок"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] неважечки_мерка = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("низа_VALUE CONVERT_VALUE 검사"); }
        Object[] СМС_Список = new String[2];
        try { СМС_Список[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("низа_VALUE TYPE_VALUE 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, СМС_Список, 0, 2); } catch (ArrayStoreException e) { System.out.println("копирај_VALUE TYPE_VALUE 검사"); }
        System.out.println((String)СМС_Список[0]);
        try { "Текст".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 клип"); }
        Integer еден = Integer.valueOf(127), два = Integer.valueOf(127); System.out.println(еден == два);
        Object 잠금 = new Object(); try { synchronized (잠금) { неуспех_VALUE(); } } catch (IllegalStateException e) { System.out.println("잠금 исклучок"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] податоци = {0, (byte)128, (byte)255, 10};
        FileOutputStream излезен_податок = new FileOutputStream("бајт_VALUE.bin"); излезен_податок.write(податоци); излезен_податок.flush(); излезен_податок.close();
        FileInputStream внос = new FileInputStream("бајт_VALUE.bin"); byte[] 읽음 = new byte[8];
        System.out.println(внос.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(внос.read(읽음)); System.out.println(внос.read(읽음, 0, 0)); внос.close();
        try { внос.read(); } catch (IOException e) { System.out.println("닫힌 Датотека"); }
    }
}
