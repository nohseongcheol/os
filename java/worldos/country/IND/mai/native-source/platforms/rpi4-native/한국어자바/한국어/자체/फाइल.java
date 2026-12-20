// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class फाइल {
    private फाइल() {}
    public static byte[] 바이트읽기(String नाम) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(नाम);
        try {
            byte[] 임시 = new byte[16384]; int 수 = 0, मूल्य;
            while ((मूल्य = 흐름.read()) != -1) { if (수 == 임시.length) throw new 입출력예외("फाइल आकार 제한"); 임시[수++] = (byte)मूल्य; }
            byte[] नतीजा = new byte[수]; System.arraycopy(임시, 0, नतीजा, 0, 수); return नतीजा;
        } finally { 흐름.close(); }
        } catch (java.io.IOException त्रुटि) { throw 예외변환.입출력(त्रुटि); }
        catch (RuntimeException त्रुटि) { throw 예외변환.실행(त्रुटि); }
    }
    public static void 바이트쓰기(String नाम, byte[] विषय) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(नाम);
        try { for (int 반복자리 = 0; 반복자리 < विषय.length; 반복자리++) 흐름.write(विषय[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException त्रुटि) { throw 예외변환.입출력(त्रुटि); }
        catch (RuntimeException त्रुटि) { throw 예외변환.실행(त्रुटि); }
    }
    public static String पढ़ू(String नाम) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(नाम));
        } catch (java.io.IOException त्रुटि) { throw 예외변환.입출력(त्रुटि); }
        catch (RuntimeException त्रुटि) { throw 예외변환.실행(त्रुटि); }
    }
    public static void लिखू(String नाम, String विषय) throws 입출력예외 {
        try { 바이트쓰기(नाम, 문자.부호화(विषय));
        } catch (java.io.IOException त्रुटि) { throw 예외변환.입출력(त्रुटि); }
        catch (RuntimeException त्रुटि) { throw 예외변환.실행(त्रुटि); }
    }
}
