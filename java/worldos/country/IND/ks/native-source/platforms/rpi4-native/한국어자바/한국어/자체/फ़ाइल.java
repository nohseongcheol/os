// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class फ़ाइल {
    private फ़ाइल() {}
    public static byte[] 바이트읽기(String ناو) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(ناو);
        try {
            byte[] 임시 = new byte[16384]; int 수 = 0, قئمتھ;
            while ((قئمتھ = 흐름.read()) != -1) { if (수 == 임시.length) throw new 입출력예외("फ़ाइल नाप 제한"); 임시[수++] = (byte)قئمتھ; }
            byte[] نتیجئ = new byte[수]; System.arraycopy(임시, 0, نتیجئ, 0, 수); return نتیجئ;
        } finally { 흐름.close(); }
        } catch (java.io.IOException نُقُص) { throw 예외변환.입출력(نُقُص); }
        catch (RuntimeException نُقُص) { throw 예외변환.실행(نُقُص); }
    }
    public static void 바이트쓰기(String ناو, byte[] مشمولہ) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(ناو);
        try { for (int 반복자리 = 0; 반복자리 < مشمولہ.length; 반복자리++) 흐름.write(مشمولہ[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException نُقُص) { throw 예외변환.입출력(نُقُص); }
        catch (RuntimeException نُقُص) { throw 예외변환.실행(نُقُص); }
    }
    public static String 읽기(String ناو) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(ناو));
        } catch (java.io.IOException نُقُص) { throw 예외변환.입출력(نُقُص); }
        catch (RuntimeException نُقُص) { throw 예외변환.실행(نُقُص); }
    }
    public static void 쓰기(String ناو, String مشمولہ) throws 입출력예외 {
        try { 바이트쓰기(ناو, 문자.부호화(مشمولہ));
        } catch (java.io.IOException نُقُص) { throw 예외변환.입출력(نُقُص); }
        catch (RuntimeException نُقُص) { throw 예외변환.실행(نُقُص); }
    }
}
