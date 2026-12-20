// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Utente 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class File {
    private File() {}
    public static byte[] 바이트읽기(String nome) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(nome);
        try {
            byte[] 임시 = new byte[16384]; int nùmaro = 0, Vałore;
            while ((Vałore = 흐름.read()) != -1) { if (nùmaro == 임시.length) throw new 입출력예외("File Dimension_in_byte Łìmite"); 임시[nùmaro++] = (byte)Vałore; }
            byte[] rexultà = new byte[nùmaro]; System.arraycopy(임시, 0, rexultà, 0, nùmaro); return rexultà;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static void 바이트쓰기(String nome, byte[] Contenjùo) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(nome);
        try { for (int 반복자리 = 0; 반복자리 < Contenjùo.length; 반복자리++) 흐름.write(Contenjùo[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static String 읽기(String nome) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(nome));
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static void 쓰기(String nome, String Contenjùo) throws 입출력예외 {
        try { 바이트쓰기(nome, 문자.부호화(Contenjùo));
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
}
