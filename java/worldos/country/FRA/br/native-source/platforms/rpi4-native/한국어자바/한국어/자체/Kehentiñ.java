// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** Kehentiñ(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class Kehentiñ {
    private Kehentiñ() {}
    public static DatagramSocket Digeriñ(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static void Kas(DatagramSocket 종단, int 창구, String Endalc_had) throws 입출력예외 {
        try {
        Kas(종단, "127.0.0.1", 창구, Endalc_had);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static void Kas(DatagramSocket 종단, String Chomlec_h, int 창구, String Endalc_had) throws 입출력예외 {
        try {
        byte[] okted = 문자.부호화(Endalc_had);
        종단.send(new DatagramPacket(okted, okted.length, InetAddress.getByName(Chomlec_h), 창구));
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] okted = new byte[512]; DatagramPacket 전문 = new DatagramPacket(okted, okted.length); 종단.receive(전문);
        byte[] disoc_h = new byte[전문.getLength()]; System.arraycopy(okted, 0, disoc_h, 0, disoc_h.length); return 문자.복호화(disoc_h);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static void 대기시간(DatagramSocket 종단, int milieilenn) throws 입출력예외 {
        try { 종단.setSoTimeout(milieilenn);
        } catch (java.io.IOException Fazi) { throw 예외변환.입출력(Fazi); }
        catch (RuntimeException Fazi) { throw 예외변환.실행(Fazi); }
    }
    public static void Serriñ(DatagramSocket 종단) { 종단.close(); }
}
