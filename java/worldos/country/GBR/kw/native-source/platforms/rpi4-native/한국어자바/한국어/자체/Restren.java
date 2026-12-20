// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Restren {
    private Restren() {}
    public static byte[] 바이트읽기(String hanow) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(hanow);
        try {
            byte[] 임시 = new byte[16384]; int niver = 0, 값;
            while ((값 = 흐름.read()) != -1) { if (niver == 임시.length) throw new 입출력예외("Restren Myns 제한"); 임시[niver++] = (byte)값; }
            byte[] holyans = new byte[niver]; System.arraycopy(임시, 0, holyans, 0, niver); return holyans;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Gwall) { throw 예외변환.입출력(Gwall); }
        catch (RuntimeException Gwall) { throw 예외변환.실행(Gwall); }
    }
    public static void 바이트쓰기(String hanow, byte[] dalgh) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(hanow);
        try { for (int 반복자리 = 0; 반복자리 < dalgh.length; 반복자리++) 흐름.write(dalgh[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Gwall) { throw 예외변환.입출력(Gwall); }
        catch (RuntimeException Gwall) { throw 예외변환.실행(Gwall); }
    }
    public static String 읽기(String hanow) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(hanow));
        } catch (java.io.IOException Gwall) { throw 예외변환.입출력(Gwall); }
        catch (RuntimeException Gwall) { throw 예외변환.실행(Gwall); }
    }
    public static void 쓰기(String hanow, String dalgh) throws 입출력예외 {
        try { 바이트쓰기(hanow, 문자.부호화(dalgh));
        } catch (java.io.IOException Gwall) { throw 예외변환.입출력(Gwall); }
        catch (RuntimeException Gwall) { throw 예외변환.실행(Gwall); }
    }
}
