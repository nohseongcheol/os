// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Ахапхәаҩ_иитәу 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Афаил {
    private Афаил() {}
    public static byte[] 바이트읽기(String Ахьӡ) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Ахьӡ);
        try {
            byte[] 임시 = new byte[16384]; int аномер = 0, Аҵакы;
            while ((Аҵакы = 흐름.read()) != -1) { if (аномер == 임시.length) throw new 입출력예외("Афаил Ашәага Аҳәааркра"); 임시[аномер++] = (byte)Аҵакы; }
            byte[] Алҵшәа = new byte[аномер]; System.arraycopy(임시, 0, Алҵшәа, 0, аномер); return Алҵшәа;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static void 바이트쓰기(String Ахьӡ, byte[] Иаҵанакуа) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Ахьӡ);
        try { for (int 반복자리 = 0; 반복자리 < Иаҵанакуа.length; 반복자리++) 흐름.write(Иаҵанакуа[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static String 읽기(String Ахьӡ) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Ахьӡ));
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
    public static void 쓰기(String Ахьӡ, String Иаҵанакуа) throws 입출력예외 {
        try { 바이트쓰기(Ахьӡ, 문자.부호화(Иаҵанакуа));
        } catch (java.io.IOException Агха) { throw 예외변환.입출력(Агха); }
        catch (RuntimeException Агха) { throw 예외변환.실행(Агха); }
    }
}
