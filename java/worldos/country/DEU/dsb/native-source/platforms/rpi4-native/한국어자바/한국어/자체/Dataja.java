// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Wužywaŕ 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Dataja {
    private Dataja() {}
    public static byte[] 바이트읽기(String mě) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(mě);
        try {
            byte[] 임시 = new byte[16384]; int numer = 0, Gódnota;
            while ((Gódnota = 흐름.read()) != -1) { if (numer == 임시.length) throw new 입출력예외("Dataja Wjelikosć_byte Limit"); 임시[numer++] = (byte)Gódnota; }
            byte[] wuslědk = new byte[numer]; System.arraycopy(임시, 0, wuslědk, 0, numer); return wuslědk;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
    public static void 바이트쓰기(String mě, byte[] Wopśimjeśe) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(mě);
        try { for (int 반복자리 = 0; 반복자리 < Wopśimjeśe.length; 반복자리++) 흐름.write(Wopśimjeśe[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
    public static String 읽기(String mě) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(mě));
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
    public static void 쓰기(String mě, String Wopśimjeśe) throws 입출력예외 {
        try { 바이트쓰기(mě, 문자.부호화(Wopśimjeśe));
        } catch (java.io.IOException Zmólka) { throw 예외변환.입출력(Zmólka); }
        catch (RuntimeException Zmólka) { throw 예외변환.실행(Zmólka); }
    }
}
