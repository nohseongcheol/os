// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int ìkùnà_iye() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("ÀRÉÈ_iye 변환 검사"); }
        Object[] SMS_Àtòkọ = new String[2];
        try { SMS_Àtòkọ[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("ÀRÉÈ_iye irú_iye 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_Àtòkọ, 0, 2); } catch (ArrayStoreException e) { System.out.println("ṣẹ̀dà_iye irú_iye 검사"); }
        System.out.println((String)SMS_Àtòkọ[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 ní_ṣókí"); }
        Integer ọ̀kan = Integer.valueOf(127), èjì = Integer.valueOf(127); System.out.println(ọ̀kan == èjì);
        Object 잠금 = new Object(); try { synchronized (잠금) { ìkùnà_iye(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] détà = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("báìtì_iye.bin"); 출력.write(détà); 출력.flush(); 출력.close();
        FileInputStream 입력 = new FileInputStream("báìtì_iye.bin"); byte[] 읽음 = new byte[8];
        System.out.println(입력.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(입력.read(읽음)); System.out.println(입력.read(읽음, 0, 0)); 입력.close();
        try { 입력.read(); } catch (IOException e) { System.out.println("닫힌 Fáìlì"); }
    }
}
