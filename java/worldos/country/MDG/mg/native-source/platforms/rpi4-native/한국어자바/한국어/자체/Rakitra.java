// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Rakitra {
    private Rakitra() {}
    public static byte[] 바이트읽기(String Anarana) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Anarana);
        try {
            byte[] 임시 = new byte[16384]; int nomerao = 0, Sanda;
            while ((Sanda = 흐름.read()) != -1) { if (nomerao == 임시.length) throw new 입출력예외("Rakitra Habe 제한"); 임시[nomerao++] = (byte)Sanda; }
            byte[] vokatra = new byte[nomerao]; System.arraycopy(임시, 0, vokatra, 0, nomerao); return vokatra;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Tsy_fetezana) { throw 예외변환.입출력(Tsy_fetezana); }
        catch (RuntimeException Tsy_fetezana) { throw 예외변환.실행(Tsy_fetezana); }
    }
    public static void 바이트쓰기(String Anarana, byte[] finaritra) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Anarana);
        try { for (int 반복자리 = 0; 반복자리 < finaritra.length; 반복자리++) 흐름.write(finaritra[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Tsy_fetezana) { throw 예외변환.입출력(Tsy_fetezana); }
        catch (RuntimeException Tsy_fetezana) { throw 예외변환.실행(Tsy_fetezana); }
    }
    public static String Mamaky(String Anarana) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Anarana));
        } catch (java.io.IOException Tsy_fetezana) { throw 예외변환.입출력(Tsy_fetezana); }
        catch (RuntimeException Tsy_fetezana) { throw 예외변환.실행(Tsy_fetezana); }
    }
    public static void Manoratra(String Anarana, String finaritra) throws 입출력예외 {
        try { 바이트쓰기(Anarana, 문자.부호화(finaritra));
        } catch (java.io.IOException Tsy_fetezana) { throw 예외변환.입출력(Tsy_fetezana); }
        catch (RuntimeException Tsy_fetezana) { throw 예외변환.실행(Tsy_fetezana); }
    }
}
