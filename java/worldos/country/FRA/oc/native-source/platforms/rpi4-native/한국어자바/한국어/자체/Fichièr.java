// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Utilizaire 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Fichièr {
    private Fichièr() {}
    public static byte[] 바이트읽기(String Nom) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Nom);
        try {
            byte[] 임시 = new byte[16384]; int 수 = 0, Valor;
            while ((Valor = 흐름.read()) != -1) { if (수 == 임시.length) throw new 입출력예외("Fichièr Talha Limit"); 임시[수++] = (byte)Valor; }
            byte[] resultat = new byte[수]; System.arraycopy(임시, 0, resultat, 0, 수); return resultat;
        } finally { 흐름.close(); }
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static void 바이트쓰기(String Nom, byte[] Contengut) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Nom);
        try { for (int 반복자리 = 0; 반복자리 < Contengut.length; 반복자리++) 흐름.write(Contengut[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static String Lectura(String Nom) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nom));
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static void Escritura(String Nom, String Contengut) throws 입출력예외 {
        try { 바이트쓰기(Nom, 문자.부호화(Contengut));
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
}
