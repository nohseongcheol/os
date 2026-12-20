// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int 실패() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("Isirew Selket 검사"); }
        Object[] 글들 = new String[2];
        try { 글들[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("Isirew 형 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, 글들, 0, 2); } catch (ArrayStoreException e) { System.out.println("Nɣel 형 검사"); }
        System.out.println((String)글들[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("asekkil 범위"); }
        Integer yiwen = Integer.valueOf(127), sin = Integer.valueOf(127); System.out.println(yiwen == sin);
        Object Sekkeṛ = new Object(); try { synchronized (Sekkeṛ) { 실패(); } } catch (IllegalStateException e) { System.out.println("Sekkeṛ 예외"); }
        synchronized (Sekkeṛ) { System.out.println("Sekkeṛ 회수"); }
        byte[] 자료 = {0, (byte)128, (byte)255, 10};
        FileOutputStream tuffɣa = new FileOutputStream("aṭamdan.bin"); tuffɣa.write(자료); tuffɣa.flush(); tuffɣa.close();
        FileInputStream Anekcam = new FileInputStream("aṭamdan.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Anekcam.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Anekcam.read(읽음)); System.out.println(Anekcam.read(읽음, 0, 0)); Anekcam.close();
        try { Anekcam.read(); } catch (IOException e) { System.out.println("닫힌 Afaylu"); }
    }
}
