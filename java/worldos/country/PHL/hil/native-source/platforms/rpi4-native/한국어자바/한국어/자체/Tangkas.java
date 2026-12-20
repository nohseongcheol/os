// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Tangkas {
    private Tangkas() {}
    public static byte[] 바이트읽기(String Ngalan) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(Ngalan);
        try {
            byte[] 임시 = new byte[16384]; int 수 = 0, Balor;
            while ((Balor = 흐름.read()) != -1) { if (수 == 임시.length) throw new 입출력예외("Tangkas Kadakuon 제한"); 임시[수++] = (byte)Balor; }
            byte[] hinimulatan = new byte[수]; System.arraycopy(임시, 0, hinimulatan, 0, 수); return hinimulatan;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Sala_Eror) { throw 예외변환.입출력(Sala_Eror); }
        catch (RuntimeException Sala_Eror) { throw 예외변환.실행(Sala_Eror); }
    }
    public static void 바이트쓰기(String Ngalan, byte[] sulud) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(Ngalan);
        try { for (int 반복자리 = 0; 반복자리 < sulud.length; 반복자리++) 흐름.write(sulud[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Sala_Eror) { throw 예외변환.입출력(Sala_Eror); }
        catch (RuntimeException Sala_Eror) { throw 예외변환.실행(Sala_Eror); }
    }
    public static String 읽기(String Ngalan) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Ngalan));
        } catch (java.io.IOException Sala_Eror) { throw 예외변환.입출력(Sala_Eror); }
        catch (RuntimeException Sala_Eror) { throw 예외변환.실행(Sala_Eror); }
    }
    public static void 쓰기(String Ngalan, String sulud) throws 입출력예외 {
        try { 바이트쓰기(Ngalan, 문자.부호화(sulud));
        } catch (java.io.IOException Sala_Eror) { throw 예외변환.입출력(Sala_Eror); }
        catch (RuntimeException Sala_Eror) { throw 예외변환.실행(Sala_Eror); }
    }
}
