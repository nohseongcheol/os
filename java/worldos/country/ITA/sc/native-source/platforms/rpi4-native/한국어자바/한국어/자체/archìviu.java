// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class archìviu {
    private archìviu() {}
    public static byte[] 바이트읽기(String Nùmene) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Nùmene);
        try {
            byte[] 임시 = new byte[16384]; int numeru = 0, Valore;
            while ((Valore = 흐름.read()) != -1) { if (numeru == 임시.length) throw new 입출력예외("archìviu Mannària 제한"); 임시[numeru++] = (byte)Valore; }
            byte[] efetu = new byte[numeru]; System.arraycopy(임시, 0, efetu, 0, numeru); return efetu;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Faddina) { throw 예외변환.입출력(Faddina); }
        catch (RuntimeException Faddina) { throw 예외변환.실행(Faddina); }
    }
    public static void 바이트쓰기(String Nùmene, byte[] 내용) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Nùmene);
        try { for (int 반복자리 = 0; 반복자리 < 내용.length; 반복자리++) 흐름.write(내용[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Faddina) { throw 예외변환.입출력(Faddina); }
        catch (RuntimeException Faddina) { throw 예외변환.실행(Faddina); }
    }
    public static String 읽기(String Nùmene) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nùmene));
        } catch (java.io.IOException Faddina) { throw 예외변환.입출력(Faddina); }
        catch (RuntimeException Faddina) { throw 예외변환.실행(Faddina); }
    }
    public static void 쓰기(String Nùmene, String 내용) throws 입출력예외 {
        try { 바이트쓰기(Nùmene, 문자.부호화(내용));
        } catch (java.io.IOException Faddina) { throw 예외변환.입출력(Faddina); }
        catch (RuntimeException Faddina) { throw 예외변환.실행(Faddina); }
    }
}
