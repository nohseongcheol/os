// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int teip_VALUE() { throw new IllegalStateException("작업 중 eisceacht"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] neamhbhailí_tomhas = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ARRAY_VALUE CONVERT_VALUE 검사"); }
        Object[] SMS_Liosta = new String[2];
        try { SMS_Liosta[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ARRAY_VALUE TYPE_VALUE 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Liosta, 0, 2); } catch (ArrayStoreException e) { System.out.println("ásc_VALUE TYPE_VALUE 검사"); }
        System.out.println((String)SMS_Liosta[0]);
        try { "Téacs".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 gearrthóg"); }
        Integer aon = Integer.valueOf(127), dó = Integer.valueOf(127); System.out.println(aon == dó);
        Object Cuir_Faoi_Ghlas = new Object(); try { synchronized (Cuir_Faoi_Ghlas) { teip_VALUE(); } } catch (IllegalStateException e) { System.out.println("Cuir_Faoi_Ghlas eisceacht"); }
        synchronized (Cuir_Faoi_Ghlas) { System.out.println("Cuir_Faoi_Ghlas 회수"); }
        byte[] sonraí = {0, (byte)128, (byte)255, 10};
        FileOutputStream Aschur = new FileOutputStream("beart_VALUE.bin"); Aschur.write(sonraí); Aschur.flush(); Aschur.close();
        FileInputStream ionchur = new FileInputStream("beart_VALUE.bin"); byte[] 읽음 = new byte[8];
        System.out.println(ionchur.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(ionchur.read(읽음)); System.out.println(ionchur.read(읽음, 0, 0)); ionchur.close();
        try { ionchur.read(); } catch (IOException e) { System.out.println("닫힌 Comhad"); }
    }
}
