// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int to_xtab_qolish_VALUE() { throw new IllegalStateException("작업 중 istisno"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] xato_o_lchov = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ARRAY_VALUE CONVERT_VALUE 검사"); }
        Object[] SMS_Ro_yxat = new String[2];
        try { SMS_Ro_yxat[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ARRAY_VALUE TYPE_VALUE 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Ro_yxat, 0, 2); } catch (ArrayStoreException e) { System.out.println("namuna_VALUE TYPE_VALUE 검사"); }
        System.out.println((String)SMS_Ro_yxat[0]);
        try { "Matn".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 klip"); }
        Integer bir = Integer.valueOf(127), ikki = Integer.valueOf(127); System.out.println(bir == ikki);
        Object 잠금 = new Object(); try { synchronized (잠금) { to_xtab_qolish_VALUE(); } } catch (IllegalStateException e) { System.out.println("잠금 istisno"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] ma_lumotlar = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("bayt_VALUE.bin"); 출력.write(ma_lumotlar); 출력.flush(); 출력.close();
        FileInputStream Kiritish = new FileInputStream("bayt_VALUE.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Kiritish.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Kiritish.read(읽음)); System.out.println(Kiritish.read(읽음, 0, 0)); Kiritish.close();
        try { Kiritish.read(); } catch (IOException e) { System.out.println("닫힌 Fayl"); }
    }
}
