// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int अपेस_मोल() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] अवैध_मेजप = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("क्रम_मोल_ed437109 CONVERT_मोल 검사"); }
        Object[] SMS_सुची = new String[2];
        try { SMS_सुची[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("क्रम_मोल_ed437109 TYPE_मोल 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, SMS_सुची, 0, 2); } catch (ArrayStoreException e) { System.out.println("इन्सटन्स_मोल TYPE_मोल 검사"); }
        System.out.println((String)SMS_सुची[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 क्लिप"); }
        Integer एक = Integer.valueOf(127), दोन = Integer.valueOf(127); System.out.println(एक == दोन);
        Object 잠금 = new Object(); try { synchronized (잠금) { अपेस_मोल(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] डेटा = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("बायट_मोल.bin"); 출력.write(डेटा); 출력.flush(); 출력.close();
        FileInputStream आदान = new FileInputStream("बायट_मोल.bin"); byte[] 읽음 = new byte[8];
        System.out.println(आदान.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(आदान.read(읽음)); System.out.println(आदान.read(읽음, 0, 0)); आदान.close();
        try { आदान.read(); } catch (IOException e) { System.out.println("닫힌 फायल"); }
    }
}
