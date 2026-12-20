// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Documënt {
    private Documënt() {}
    public static byte[] 바이트읽기(String inom) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(inom);
        try {
            byte[] 임시 = new byte[16384]; int numer = 0, Valur;
            while ((Valur = 흐름.read()) != -1) { if (numer == 임시.length) throw new 입출력예외("Documënt Grandëza 제한"); 임시[numer++] = (byte)Valur; }
            byte[] 결과 = new byte[numer]; System.arraycopy(임시, 0, 결과, 0, numer); return 결과;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Fal) { throw 예외변환.입출력(Fal); }
        catch (RuntimeException Fal) { throw 예외변환.실행(Fal); }
    }
    public static void 바이트쓰기(String inom, byte[] 내용) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(inom);
        try { for (int 반복자리 = 0; 반복자리 < 내용.length; 반복자리++) 흐름.write(내용[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Fal) { throw 예외변환.입출력(Fal); }
        catch (RuntimeException Fal) { throw 예외변환.실행(Fal); }
    }
    public static String 읽기(String inom) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(inom));
        } catch (java.io.IOException Fal) { throw 예외변환.입출력(Fal); }
        catch (RuntimeException Fal) { throw 예외변환.실행(Fal); }
    }
    public static void 쓰기(String inom, String 내용) throws 입출력예외 {
        try { 바이트쓰기(inom, 문자.부호화(내용));
        } catch (java.io.IOException Fal) { throw 예외변환.입출력(Fal); }
        catch (RuntimeException Fal) { throw 예외변환.실행(Fal); }
    }
}
