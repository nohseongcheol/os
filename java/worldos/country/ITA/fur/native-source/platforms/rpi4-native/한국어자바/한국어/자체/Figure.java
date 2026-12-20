// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Figure {
    private Figure() {}
    public static byte[] 바이트읽기(String Nom) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Nom);
        try {
            byte[] 임시 = new byte[16384]; int numar = 0, Valôr;
            while ((Valôr = 흐름.read()) != -1) { if (numar == 임시.length) throw new 입출력예외("Figure Dimension 제한"); 임시[numar++] = (byte)Valôr; }
            byte[] ôfrin = new byte[numar]; System.arraycopy(임시, 0, ôfrin, 0, numar); return ôfrin;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Erôr) { throw 예외변환.입출력(Erôr); }
        catch (RuntimeException Erôr) { throw 예외변환.실행(Erôr); }
    }
    public static void 바이트쓰기(String Nom, byte[] 내용) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Nom);
        try { for (int 반복자리 = 0; 반복자리 < 내용.length; 반복자리++) 흐름.write(내용[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Erôr) { throw 예외변환.입출력(Erôr); }
        catch (RuntimeException Erôr) { throw 예외변환.실행(Erôr); }
    }
    public static String Lei(String Nom) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nom));
        } catch (java.io.IOException Erôr) { throw 예외변환.입출력(Erôr); }
        catch (RuntimeException Erôr) { throw 예외변환.실행(Erôr); }
    }
    public static void Scrivi(String Nom, String 내용) throws 입출력예외 {
        try { 바이트쓰기(Nom, 문자.부호화(내용));
        } catch (java.io.IOException Erôr) { throw 예외변환.입출력(Erôr); }
        catch (RuntimeException Erôr) { throw 예외변환.실행(Erôr); }
    }
}
