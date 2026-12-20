// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int kudakora_agaciro() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ARRAY_agaciro 변환 검사"); }
        Object[] SMS_Urutonde = new String[2];
        try { SMS_Urutonde[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ARRAY_agaciro 형 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Urutonde, 0, 2); } catch (ArrayStoreException e) { System.out.println("kopi_agaciro 형 검사"); }
        System.out.println((String)SMS_Urutonde[0]);
        try { "Umwandiko".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 kiripu"); }
        Integer rimwe = Integer.valueOf(127), kabiri = Integer.valueOf(127); System.out.println(rimwe == kabiri);
        Object 잠금 = new Object(); try { synchronized (잠금) { kudakora_agaciro(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] amakurushingiro = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("bayiti_agaciro.bin"); 출력.write(amakurushingiro); 출력.flush(); 출력.close();
        FileInputStream Iyinjiza = new FileInputStream("bayiti_agaciro.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Iyinjiza.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Iyinjiza.read(읽음)); System.out.println(Iyinjiza.read(읽음, 0, 0)); Iyinjiza.close();
        try { Iyinjiza.read(); } catch (IOException e) { System.out.println("닫힌 Idosiye"); }
    }
}
