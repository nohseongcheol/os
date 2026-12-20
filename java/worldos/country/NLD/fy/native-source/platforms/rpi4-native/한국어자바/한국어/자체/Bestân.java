// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Brûker 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Bestân {
    private Bestân() {}
    public static byte[] 바이트읽기(String Namme) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Namme);
        try {
            byte[] 임시 = new byte[16384]; int nûmer = 0, Wearde;
            while ((Wearde = 흐름.read()) != -1) { if (nûmer == 임시.length) throw new 입출력예외("Bestân Grutte Limyt"); 임시[nûmer++] = (byte)Wearde; }
            byte[] ôfrin = new byte[nûmer]; System.arraycopy(임시, 0, ôfrin, 0, nûmer); return ôfrin;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public static void 바이트쓰기(String Namme, byte[] Ynhâld) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Namme);
        try { for (int 반복자리 = 0; 반복자리 < Ynhâld.length; 반복자리++) 흐름.write(Ynhâld[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public static String Lêze(String Namme) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Namme));
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
    public static void Skriuwe(String Namme, String Ynhâld) throws 입출력예외 {
        try { 바이트쓰기(Namme, 문자.부호화(Ynhâld));
        } catch (java.io.IOException Flater) { throw 예외변환.입출력(Flater); }
        catch (RuntimeException Flater) { throw 예외변환.실행(Flater); }
    }
}
