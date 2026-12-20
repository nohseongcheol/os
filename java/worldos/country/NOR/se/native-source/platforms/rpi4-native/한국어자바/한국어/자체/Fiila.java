// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Fiila {
    private Fiila() {}
    public static byte[] 바이트읽기(String Namma) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Namma);
        try {
            byte[] 임시 = new byte[16384]; int nummar = 0, Árvu;
            while ((Árvu = 흐름.read()) != -1) { if (nummar == 임시.length) throw new 입출력예외("Fiila Sturrodat 제한"); 임시[nummar++] = (byte)Árvu; }
            byte[] boađus = new byte[nummar]; System.arraycopy(임시, 0, boađus, 0, nummar); return boađus;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static void 바이트쓰기(String Namma, byte[] sisdoallu) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Namma);
        try { for (int 반복자리 = 0; 반복자리 < sisdoallu.length; 반복자리++) 흐름.write(sisdoallu[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static String Loga(String Namma) throws 입출력예외 {
        try { return čálamearka.복호화(바이트읽기(Namma));
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static void Čále(String Namma, String sisdoallu) throws 입출력예외 {
        try { 바이트쓰기(Namma, čálamearka.부호화(sisdoallu));
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
}
