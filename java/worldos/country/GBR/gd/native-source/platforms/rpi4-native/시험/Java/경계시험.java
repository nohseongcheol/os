// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int fàilligeadh_VALUE() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] mì_dhligheach_tomhas = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ARRAY_VALUE CONVERT_VALUE 검사"); }
        Object[] SMS_Liosta = new String[2];
        try { SMS_Liosta[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ARRAY_VALUE TYPE_VALUE 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Liosta, 0, 2); } catch (ArrayStoreException e) { System.out.println("ionstans_VALUE TYPE_VALUE 검사"); }
        System.out.println((String)SMS_Liosta[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 cliop"); }
        Integer aon = Integer.valueOf(127), dà = Integer.valueOf(127); System.out.println(aon == dà);
        Object Glais = new Object(); try { synchronized (Glais) { fàilligeadh_VALUE(); } } catch (IllegalStateException e) { System.out.println("Glais 예외"); }
        synchronized (Glais) { System.out.println("Glais 회수"); }
        byte[] dàta = {0, (byte)128, (byte)255, 10};
        FileOutputStream às_chur = new FileOutputStream("baidht_VALUE.bin"); às_chur.write(dàta); às_chur.flush(); às_chur.close();
        FileInputStream Innteart = new FileInputStream("baidht_VALUE.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Innteart.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Innteart.read(읽음)); System.out.println(Innteart.read(읽음, 0, 0)); Innteart.close();
        try { Innteart.read(); } catch (IOException e) { System.out.println("닫힌 faidhle"); }
    }
}
