// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** Komunikacija(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class Komunikacija {
    private Komunikacija() {}
    public static DatagramSocket Wočinić(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public static void Pósłać(DatagramSocket 종단, int 창구, String Wobsah) throws 입출력예외 {
        try {
        Pósłać(종단, "127.0.0.1", 창구, Wobsah);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public static void Pósłać(DatagramSocket 종단, String Adresa, int 창구, String Wobsah) throws 입출력예외 {
        try {
        byte[] byteow = 문자.부호화(Wobsah);
        종단.send(new DatagramPacket(byteow, byteow.length, InetAddress.getByName(Adresa), 창구));
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] byteow = new byte[512]; DatagramPacket 전문 = new DatagramPacket(byteow, byteow.length); 종단.receive(전문);
        byte[] Wuslědk = new byte[전문.getLength()]; System.arraycopy(byteow, 0, Wuslědk, 0, Wuslědk.length); return 문자.복호화(Wuslědk);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public static void 대기시간(DatagramSocket 종단, int milisekunda) throws 입출력예외 {
        try { 종단.setSoTimeout(milisekunda);
        } catch (java.io.IOException Zmylk) { throw 예외변환.입출력(Zmylk); }
        catch (RuntimeException Zmylk) { throw 예외변환.실행(Zmylk); }
    }
    public static void Začinić(DatagramSocket 종단) { 종단.close(); }
}
