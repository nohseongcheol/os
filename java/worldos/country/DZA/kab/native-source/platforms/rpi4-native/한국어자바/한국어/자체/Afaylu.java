// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Aseqdac 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Afaylu {
    private Afaylu() {}
    public static byte[] 바이트읽기(String Isem) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Isem);
        try {
            byte[] 임시 = new byte[16384]; int 수 = 0, Azal;
            while ((Azal = 흐름.read()) != -1) { if (수 == 임시.length) throw new 입출력예외("Afaylu Teɣzi Talast"); 임시[수++] = (byte)Azal; }
            byte[] Agmuḍ = new byte[수]; System.arraycopy(임시, 0, Agmuḍ, 0, 수); return Agmuḍ;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static void 바이트쓰기(String Isem, byte[] Agbur) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Isem);
        try { for (int 반복자리 = 0; 반복자리 < Agbur.length; 반복자리++) 흐름.write(Agbur[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static String 읽기(String Isem) throws 입출력예외 {
        try { return asekkil.복호화(바이트읽기(Isem));
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static void 쓰기(String Isem, String Agbur) throws 입출력예외 {
        try { 바이트쓰기(Isem, asekkil.부호화(Agbur));
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
}
