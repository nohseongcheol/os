// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.io.*;
public class 경계시험 {
    static int fallu() { throw new IllegalStateException("작업 중 예외"); }
    public static void main(String[] a) throws Exception {
        Object 그냥배열 = new Object[2]; System.out.println(그냥배열 instanceof String[]);
        try { String[] 잘못 = (String[])그냥배열; } catch (ClassCastException e) { System.out.println("Matriz Convertir 검사"); }
        Object[] 글들 = new String[2];
        try { 글들[0] = Integer.valueOf(1); } catch (ArrayStoreException e) { System.out.println("Matriz 형 검사"); }
        try { System.arraycopy(new Object[] {"앞", Integer.valueOf(1)}, 0, 글들, 0, 2); } catch (ArrayStoreException e) { System.out.println("Copiar 형 검사"); }
        System.out.println((String)글들[0]);
        try { "Testu".substring(0, -1); } catch (StringIndexOutOfBoundsException e) { System.out.println("문자 범위"); }
        Integer un = Integer.valueOf(127), dos = Integer.valueOf(127); System.out.println(un == dos);
        Object Candar = new Object(); try { synchronized (Candar) { fallu(); } } catch (IllegalStateException e) { System.out.println("Candar 예외"); }
        synchronized (Candar) { System.out.println("Candar 회수"); }
        byte[] 자료 = {0, (byte)128, (byte)255, 10};
        FileOutputStream Salida = new FileOutputStream("바이트.bin"); Salida.write(자료); Salida.flush(); Salida.close();
        FileInputStream Entrada = new FileInputStream("바이트.bin"); byte[] 읽음 = new byte[8];
        System.out.println(Entrada.read(읽음, 2, 4)); System.out.println(읽음[3] + ":" + 읽음[4]);
        System.out.println(Entrada.read(읽음)); System.out.println(Entrada.read(읽음, 0, 0)); Entrada.close();
        try { Entrada.read(); } catch (IOException e) { System.out.println("닫힌 Ficheru"); }
    }
}
