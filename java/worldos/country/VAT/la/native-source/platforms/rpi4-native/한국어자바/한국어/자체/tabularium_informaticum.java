// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class tabularium_informaticum {
    private tabularium_informaticum() {}
    public static byte[] 바이트읽기(String Nomen) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Nomen);
        try {
            byte[] 임시 = new byte[16384]; int numerus = 0, 값;
            while ((값 = 흐름.read()) != -1) { if (numerus == 임시.length) throw new 입출력예외("tabularium_informaticum Magnitudo 제한"); 임시[numerus++] = (byte)값; }
            byte[] frūctus = new byte[numerus]; System.arraycopy(임시, 0, frūctus, 0, numerus); return frūctus;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Erratum) { throw 예외변환.입출력(Erratum); }
        catch (RuntimeException Erratum) { throw 예외변환.실행(Erratum); }
    }
    public static void 바이트쓰기(String Nomen, byte[] 내용) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Nomen);
        try { for (int 반복자리 = 0; 반복자리 < 내용.length; 반복자리++) 흐름.write(내용[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Erratum) { throw 예외변환.입출력(Erratum); }
        catch (RuntimeException Erratum) { throw 예외변환.실행(Erratum); }
    }
    public static String 읽기(String Nomen) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nomen));
        } catch (java.io.IOException Erratum) { throw 예외변환.입출력(Erratum); }
        catch (RuntimeException Erratum) { throw 예외변환.실행(Erratum); }
    }
    public static void 쓰기(String Nomen, String 내용) throws 입출력예외 {
        try { 바이트쓰기(Nomen, 문자.부호화(내용));
        } catch (java.io.IOException Erratum) { throw 예외변환.입출력(Erratum); }
        catch (RuntimeException Erratum) { throw 예외변환.실행(Erratum); }
    }
}
