// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Uzanto 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Dosiero {
    private Dosiero() {}
    public static byte[] 바이트읽기(String Nomo) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Nomo);
        try {
            byte[] 임시 = new byte[16384]; int nombro = 0, Valoro;
            while ((Valoro = 흐름.read()) != -1) { if (nombro == 임시.length) throw new 입출력예외("Dosiero Amplekso Limo"); 임시[nombro++] = (byte)Valoro; }
            byte[] rezulto = new byte[nombro]; System.arraycopy(임시, 0, rezulto, 0, nombro); return rezulto;
        } finally { 흐름.close(); }
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static void 바이트쓰기(String Nomo, byte[] enhavo) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Nomo);
        try { for (int 반복자리 = 0; 반복자리 < enhavo.length; 반복자리++) 흐름.write(enhavo[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static String Lego(String Nomo) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nomo));
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static void Skribo(String Nomo, String enhavo) throws 입출력예외 {
        try { 바이트쓰기(Nomo, 문자.부호화(enhavo));
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
}
