// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int go_palelwa_boleng() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("arei_boleng 변환 검사"); }
        Object[] SMS_Lenaneo = new String[2];
        try { SMS_Lenaneo[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("arei_boleng thaepa_boleng 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Lenaneo, 0, 2); } catch (ArrayStoreException e) { System.out.println("kopiša_boleng thaepa_boleng 검사"); }
        System.out.println((String)SMS_Lenaneo[0]);
        try { "Sengwalwa".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 setsopolwa"); }
        Integer tee = Integer.valueOf(127), 둘 = Integer.valueOf(127); System.out.println(tee == 둘);
        Object 잠금 = new Object(); try { synchronized (잠금) { go_palelwa_boleng(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] data = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("paete_boleng.bin"); 출력.write(data); 출력.flush(); 출력.close();
        FileInputStream Tlaleletšo = new FileInputStream("paete_boleng.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Tlaleletšo.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Tlaleletšo.read(읽음)); System.out.println(Tlaleletšo.read(읽음, 0, 0)); Tlaleletšo.close();
        try { Tlaleletšo.read(); } catch (IOException e) { System.out.println("닫힌 Faele"); }
    }
}
