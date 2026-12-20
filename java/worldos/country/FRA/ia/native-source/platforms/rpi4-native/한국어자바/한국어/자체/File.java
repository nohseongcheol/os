// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class File {
    private File() {}
    public static byte[] 바이트읽기(String Nomine) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Nomine);
        try {
            byte[] 임시 = new byte[16384]; int numero = 0, Valor;
            while ((Valor = 흐름.read()) != -1) { if (numero == 임시.length) throw new 입출력예외("File Grandor 제한"); 임시[numero++] = (byte)Valor; }
            byte[] resultato = new byte[numero]; System.arraycopy(임시, 0, resultato, 0, numero); return resultato;
        } finally { 흐름.close(); }
        } catch (java.io.IOException 오류) { throw 예외변환.입출력(오류); }
        catch (RuntimeException 오류) { throw 예외변환.실행(오류); }
    }
    public static void 바이트쓰기(String Nomine, byte[] 내용) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Nomine);
        try { for (int 반복자리 = 0; 반복자리 < 내용.length; 반복자리++) 흐름.write(내용[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException 오류) { throw 예외변환.입출력(오류); }
        catch (RuntimeException 오류) { throw 예외변환.실행(오류); }
    }
    public static String Lege(String Nomine) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nomine));
        } catch (java.io.IOException 오류) { throw 예외변환.입출력(오류); }
        catch (RuntimeException 오류) { throw 예외변환.실행(오류); }
    }
    public static void Scribe(String Nomine, String 내용) throws 입출력예외 {
        try { 바이트쓰기(Nomine, 문자.부호화(내용));
        } catch (java.io.IOException 오류) { throw 예외변환.입출력(오류); }
        catch (RuntimeException 오류) { throw 예외변환.실행(오류); }
    }
}
