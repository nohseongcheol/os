// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Корисник 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Датотека {
    private Датотека() {}
    public static byte[] 바이트읽기(String Назив) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Назив);
        try {
            byte[] 임시 = new byte[16384]; int број = 0, Вредност;
            while ((Вредност = 흐름.read()) != -1) { if (број == 임시.length) throw new 입출력예외("Датотека Величина 제한"); 임시[број++] = (byte)Вредност; }
            byte[] ИСХОД = new byte[број]; System.arraycopy(임시, 0, ИСХОД, 0, број); return ИСХОД;
        } finally { 흐름.close(); }
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static void 바이트쓰기(String Назив, byte[] Садржај) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Назив);
        try { for (int 반복자리 = 0; 반복자리 < Садржај.length; 반복자리++) 흐름.write(Садржај[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static String Чита(String Назив) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Назив));
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static void Пише(String Назив, String Садржај) throws 입출력예외 {
        try { 바이트쓰기(Назив, 문자.부호화(Садржај));
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
}
