// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int itigaqtuq_atuutilik() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("array_atuutilik 변환 검사"); }
        Object[] titiqqaq_Titiqpalliagaq = new String[2];
        try { titiqqaq_Titiqpalliagaq[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("array_atuutilik qanuittuuninga_atuutilik 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, titiqqaq_Titiqpalliagaq, 0, 2); } catch (ArrayStoreException e) { System.out.println("ijjuarli_atuutilik qanuittuuninga_atuutilik 검사"); }
        System.out.println((String)titiqqaq_Titiqpalliagaq[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 Nakatigat"); }
        Integer ᐊᑕᐅᓯᖅ = Integer.valueOf(127), ᒪᕐᕉᒃ = Integer.valueOf(127); System.out.println(ᐊᑕᐅᓯᖅ == ᒪᕐᕉᒃ);
        Object 잠금 = new Object(); try { synchronized (잠금) { itigaqtuq_atuutilik(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] titiqqat = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("byte_atuutilik.bin"); 출력.write(titiqqat); 출력.flush(); 출력.close();
        FileInputStream 입력 = new FileInputStream("byte_atuutilik.bin"); byte[] 읽음 = new byte[8];
        System.out.println(입력.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(입력.read(읽음)); System.out.println(입력.read(읽음, 0, 0)); 입력.close();
        try { 입력.read(); } catch (IOException e) { System.out.println("닫힌 ini"); }
    }
}
