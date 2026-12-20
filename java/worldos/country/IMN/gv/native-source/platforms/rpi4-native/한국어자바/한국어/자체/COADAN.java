// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class COADAN {
    private COADAN() {}
    public static byte[] 바이트읽기(String ennym) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(ennym);
        try {
            byte[] 임시 = new byte[16384]; int earroo = 0, 값;
            while ((값 = 흐름.read()) != -1) { if (earroo == 임시.length) throw new 입출력예외("COADAN Mooadys 제한"); 임시[earroo++] = (byte)값; }
            byte[] 결과 = new byte[earroo]; System.arraycopy(임시, 0, 결과, 0, earroo); return 결과;
        } finally { 흐름.close(); }
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public static void 바이트쓰기(String ennym, byte[] cummal) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(ennym);
        try { for (int 반복자리 = 0; 반복자리 < cummal.length; 반복자리++) 흐름.write(cummal[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public static String 읽기(String ennym) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(ennym));
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
    public static void 쓰기(String ennym, String cummal) throws 입출력예외 {
        try { 바이트쓰기(ennym, 문자.부호화(cummal));
        } catch (java.io.IOException Doilleid) { throw 예외변환.입출력(Doilleid); }
        catch (RuntimeException Doilleid) { throw 예외변환.실행(Doilleid); }
    }
}
