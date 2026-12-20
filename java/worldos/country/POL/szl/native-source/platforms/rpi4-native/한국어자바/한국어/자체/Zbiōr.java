// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Używocz 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Zbiōr {
    private Zbiōr() {}
    public static byte[] 바이트읽기(String miano) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(miano);
        try {
            byte[] 임시 = new byte[16384]; int ličba = 0, Werta;
            while ((Werta = 흐름.read()) != -1) { if (ličba == 임시.length) throw new 입출력예외("Zbiōr Rozmior_bajty Limit"); 임시[ličba++] = (byte)Werta; }
            byte[] Wynik = new byte[ličba]; System.arraycopy(임시, 0, Wynik, 0, ličba); return Wynik;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public static void 바이트쓰기(String miano, byte[] Zawartość) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(miano);
        try { for (int 반복자리 = 0; 반복자리 < Zawartość.length; 반복자리++) 흐름.write(Zawartość[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public static String 읽기(String miano) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(miano));
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
    public static void 쓰기(String miano, String Zawartość) throws 입출력예외 {
        try { 바이트쓰기(miano, 문자.부호화(Zawartość));
        } catch (java.io.IOException Feler) { throw 예외변환.입출력(Feler); }
        catch (RuntimeException Feler) { throw 예외변환.실행(Feler); }
    }
}
