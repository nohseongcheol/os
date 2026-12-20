// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int rahunga_uara() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] muhu_mēhua = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("HUĀNGA_uara CONVERT_uara 검사"); }
        Object[] TEXT_Rārangi = new String[2];
        try { TEXT_Rārangi[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("HUĀNGA_uara TYPE_uara 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, TEXT_Rārangi, 0, 2); } catch (ArrayStoreException e) { System.out.println("tārua_uara TYPE_uara 검사"); }
        System.out.println((String)TEXT_Rārangi[0]);
        try { "Ngā_kupu".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 topenga"); }
        Integer tahi = Integer.valueOf(127), rua = Integer.valueOf(127); System.out.println(tahi == rua);
        Object 잠금 = new Object(); try { synchronized (잠금) { rahunga_uara(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] raraunga = {0, (byte)128, (byte)255, 10};
        FileOutputStream huaputa = new FileOutputStream("paita_uara.bin"); huaputa.write(raraunga); huaputa.flush(); huaputa.close();
        FileInputStream kōkuhunga = new FileInputStream("paita_uara.bin"); byte[] 읽음 = new byte[8];
        System.out.println(kōkuhunga.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(kōkuhunga.read(읽음)); System.out.println(kōkuhunga.read(읽음, 0, 0)); kōkuhunga.close();
        try { kōkuhunga.read(); } catch (IOException e) { System.out.println("닫힌 Kōnae"); }
    }
}
