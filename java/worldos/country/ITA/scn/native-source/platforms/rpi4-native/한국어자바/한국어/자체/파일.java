// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class 파일 {
    private 파일() {}
    public static byte[] 바이트읽기(String Nomu) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Nomu);
        try {
            byte[] 임시 = new byte[16384]; int nummuru = 0, Cu_valuri;
            while ((Cu_valuri = 흐름.read()) != -1) { if (nummuru == 임시.length) throw new 입출력예외("파일 Grannizza 제한"); 임시[nummuru++] = (byte)Cu_valuri; }
            byte[] dicisioni = new byte[nummuru]; System.arraycopy(임시, 0, dicisioni, 0, nummuru); return dicisioni;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Erruri) { throw 예외변환.입출력(Erruri); }
        catch (RuntimeException Erruri) { throw 예외변환.실행(Erruri); }
    }
    public static void 바이트쓰기(String Nomu, byte[] 내용) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Nomu);
        try { for (int 반복자리 = 0; 반복자리 < 내용.length; 반복자리++) 흐름.write(내용[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Erruri) { throw 예외변환.입출력(Erruri); }
        catch (RuntimeException Erruri) { throw 예외변환.실행(Erruri); }
    }
    public static String 읽기(String Nomu) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nomu));
        } catch (java.io.IOException Erruri) { throw 예외변환.입출력(Erruri); }
        catch (RuntimeException Erruri) { throw 예외변환.실행(Erruri); }
    }
    public static void 쓰기(String Nomu, String 내용) throws 입출력예외 {
        try { 바이트쓰기(Nomu, 문자.부호화(내용));
        } catch (java.io.IOException Erruri) { throw 예외변환.입출력(Erruri); }
        catch (RuntimeException Erruri) { throw 예외변환.실행(Erruri); }
    }
}
