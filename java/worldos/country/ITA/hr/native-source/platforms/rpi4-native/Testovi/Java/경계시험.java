// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int kvar_VALUE() { throw new IllegalStateException("작업 중 iznimka"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] nevaljan_KR = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ARRAY_VALUE CONVERT_VALUE 검사"); }
        Object[] SMS_Popis = new String[2];
        try { SMS_Popis[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ARRAY_VALUE TYPE_VALUE 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Popis, 0, 2); } catch (ArrayStoreException e) { System.out.println("instanca_VALUE TYPE_VALUE 검사"); }
        System.out.println((String)SMS_Popis[0]);
        try { "Tekst".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 isječak"); }
        Integer jedan = Integer.valueOf(127), dva = Integer.valueOf(127); System.out.println(jedan == dva);
        Object zaključati_VALUE = new Object(); try { synchronized (zaključati_VALUE) { kvar_VALUE(); } } catch (IllegalStateException e) { System.out.println("zaključati_VALUE iznimka"); }
        synchronized (zaključati_VALUE) { System.out.println("zaključati_VALUE 회수"); }
        byte[] podaci = {0, (byte)128, (byte)255, 10};
        FileOutputStream Izlaz = new FileOutputStream("bajt_VALUE.bin"); Izlaz.write(podaci); Izlaz.flush(); Izlaz.close();
        FileInputStream Unos = new FileInputStream("bajt_VALUE.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Unos.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Unos.read(읽음)); System.out.println(Unos.read(읽음, 0, 0)); Unos.close();
        try { Unos.read(); } catch (IOException e) { System.out.println("닫힌 Datoteka"); }
    }
}
