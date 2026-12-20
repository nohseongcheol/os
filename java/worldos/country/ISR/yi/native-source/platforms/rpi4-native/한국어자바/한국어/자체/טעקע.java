// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 사용자 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class טעקע {
    private טעקע() {}
    public static byte[] 바이트읽기(String נאָמען) throws 입출력예외 {
        try {
        FileInputStream 흐름 = new FileInputStream(נאָמען);
        try {
            byte[] 임시 = new byte[16384]; int 수 = 0, ווערט;
            while ((ווערט = 흐름.read()) != -1) { if (수 == 임시.length) throw new 입출력예외("טעקע גרײס 제한"); 임시[수++] = (byte)ווערט; }
            byte[] רעזולטאַט = new byte[수]; System.arraycopy(임시, 0, רעזולטאַט, 0, 수); return רעזולטאַט;
        } finally { 흐름.close(); }
        } catch (java.io.IOException טעות) { throw 예외변환.입출력(טעות); }
        catch (RuntimeException טעות) { throw 예외변환.실행(טעות); }
    }
    public static void 바이트쓰기(String נאָמען, byte[] אינהאַלט) throws 입출력예외 {
        try {
        FileOutputStream 흐름 = new FileOutputStream(נאָמען);
        try { for (int 반복자리 = 0; 반복자리 < אינהאַלט.length; 반복자리++) 흐름.write(אינהאַלט[반복자리] & 255); } finally { 흐름.close(); }
        } catch (java.io.IOException טעות) { throw 예외변환.입출력(טעות); }
        catch (RuntimeException טעות) { throw 예외변환.실행(טעות); }
    }
    public static String 읽기(String נאָמען) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(נאָמען));
        } catch (java.io.IOException טעות) { throw 예외변환.입출력(טעות); }
        catch (RuntimeException טעות) { throw 예외변환.실행(טעות); }
    }
    public static void 쓰기(String נאָמען, String אינהאַלט) throws 입출력예외 {
        try { 바이트쓰기(נאָמען, 문자.부호화(אינהאַלט));
        } catch (java.io.IOException טעות) { throw 예외변환.입출력(טעות); }
        catch (RuntimeException טעות) { throw 예외변환.실행(טעות); }
    }
}
