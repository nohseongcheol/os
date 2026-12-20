// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.io.FileInputStream;
import java.io.FileOutputStream;
/** 파일은 기존 Usuariu 용어를 보존한다. 현재 저장소는 재부팅 시 사라지는 RAM 파일이다. */
public final class Ficheru {
    private Ficheru() {}
    public static byte[] 바이트읽기(String Nome) throws 입출력예외 {
        try {
        FileInputStream fluxu = new FileInputStream(Nome);
        try {
            byte[] 임시 = new byte[16384]; int 수 = 0, Valor;
            while ((Valor = fluxu.read()) != -1) { if (수 == 임시.length) throw new 입출력예외("Ficheru Tamañu Llende"); 임시[수++] = (byte)Valor; }
            byte[] resultáu = new byte[수]; System.arraycopy(임시, 0, resultáu, 0, 수); return resultáu;
        } finally { fluxu.close(); }
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static void 바이트쓰기(String Nome, byte[] Conteníu) throws 입출력예외 {
        try {
        FileOutputStream fluxu = new FileOutputStream(Nome);
        try { for (int 반복자리 = 0; 반복자리 < Conteníu.length; 반복자리++) fluxu.write(Conteníu[반복자리] & 255); } finally { fluxu.close(); }
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static String Llectura(String Nome) throws 입출력예외 {
        try { return 문자.복호화(바이트읽기(Nome));
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static void Escritura(String Nome, String Conteníu) throws 입출력예외 {
        try { 바이트쓰기(Nome, 문자.부호화(Conteníu));
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
}
