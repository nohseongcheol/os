// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int нокомӣ_қимат() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("қатор_қимат Табдил_додан 검사"); }
        Object[] Матн_Рӯйхат = new String[2];
        try { Матн_Рӯйхат[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("қатор_қимат навъ_қимат 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, Матн_Рӯйхат, 0, 2); } catch (ArrayStoreException e) { System.out.println("ҳолат_қимат навъ_қимат 검사"); }
        System.out.println((String)Матн_Рӯйхат[0]);
        try { "글".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 клип"); }
        Integer як = Integer.valueOf(127), ду = Integer.valueOf(127); System.out.println(як == ду);
        Object 잠금 = new Object(); try { synchronized (잠금) { нокомӣ_қимат(); } } catch (IllegalStateException e) { System.out.println("잠금 예외"); }
        synchronized (잠금) { System.out.println("잠금 회수"); }
        byte[] иттилоот = {0, (byte)128, (byte)255, 10};
        FileOutputStream 출력 = new FileOutputStream("байт_қимат.bin"); 출력.write(иттилоот); 출력.flush(); 출력.close();
        FileInputStream Дохилкунӣ = new FileInputStream("байт_қимат.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Дохилкунӣ.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Дохилкунӣ.read(읽음)); System.out.println(Дохилкунӣ.read(읽음, 0, 0)); Дохилкунӣ.close();
        try { Дохилкунӣ.read(); } catch (IOException e) { System.out.println("닫힌 Файл"); }
    }
}
