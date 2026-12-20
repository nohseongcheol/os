// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Arveriad 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Restr {
    private Restr() {}
    public static byte[] 바이트읽기(String Anv) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Anv);
        try {
            byte[] 임시 = new byte[16384]; int niver = 0, Talvoud;
            while ((Talvoud = 흐름.read()) != -1) { if (niver == 임시.length) throw new 입출력예외("Restr Ment 제한"); 임시[niver++] = (byte)Talvoud; }
            byte[] disoc_h = new byte[niver]; System.arraycopy(임시, 0, disoc_h, 0, niver); return disoc_h;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static void 바이트쓰기(String Anv, byte[] Endalc_had) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Anv);
        try { for (int 반복자리 = 0; 반복자리 < Endalc_had.length; 반복자리++) 흐름.write(Endalc_had[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static String Lenn(String Anv) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Anv));
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static void Skrivañ(String Anv, String Endalc_had) throws 입출력예외 {
        try { 바이트쓰기(Anv, 문자.부호화(Endalc_had));
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
}
