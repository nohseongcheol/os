// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int methiant_VALUE() { throw new IllegalStateException("작업 중 eithriad"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] annilys_mesur = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ARAE_VALUE CONVERT_VALUE 검사"); }
        Object[] SMS_Rhestr = new String[2];
        try { SMS_Rhestr[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ARAE_VALUE TYPE_VALUE 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Rhestr, 0, 2); } catch (ArrayStoreException e) { System.out.println("copïo_VALUE TYPE_VALUE 검사"); }
        System.out.println((String)SMS_Rhestr[0]);
        try { "Testun".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 clip"); }
        Integer un = Integer.valueOf(127), dau = Integer.valueOf(127); System.out.println(un == dau);
        Object Cloi = new Object(); try { synchronized (Cloi) { methiant_VALUE(); } } catch (IllegalStateException e) { System.out.println("Cloi eithriad"); }
        synchronized (Cloi) { System.out.println("Cloi 회수"); }
        byte[] data = {0, (byte)128, (byte)255, 10};
        FileOutputStream Allbwn = new FileOutputStream("beit_VALUE.bin"); Allbwn.write(data); Allbwn.flush(); Allbwn.close();
        FileInputStream mewnbwn = new FileInputStream("beit_VALUE.bin"); byte[] 읽음 = new byte[8];
        System.out.println(mewnbwn.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(mewnbwn.read(읽음)); System.out.println(mewnbwn.read(읽음, 0, 0)); mewnbwn.close();
        try { mewnbwn.read(); } catch (IOException e) { System.out.println("닫힌 Ffeil"); }
    }
}
