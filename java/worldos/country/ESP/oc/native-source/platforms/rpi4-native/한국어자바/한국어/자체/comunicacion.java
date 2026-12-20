// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** comunicacion(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class comunicacion {
    private comunicacion() {}
    public static DatagramSocket Dobrir(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static void Mandar(DatagramSocket 종단, int 창구, String Contengut) throws 입출력예외 {
        try {
        Mandar(종단, "127.0.0.1", 창구, Contengut);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static void Mandar(DatagramSocket 종단, String Adreça, int 창구, String Contengut) throws 입출력예외 {
        try {
        byte[] octets = 문자.부호화(Contengut);
        종단.send(new DatagramPacket(octets, octets.length, InetAddress.getByName(Adreça), 창구));
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] octets = new byte[512]; DatagramPacket 전문 = new DatagramPacket(octets, octets.length); 종단.receive(전문);
        byte[] resultat = new byte[전문.getLength()]; System.arraycopy(octets, 0, resultat, 0, resultat.length); return 문자.복호화(resultat);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static void 대기시간(DatagramSocket 종단, int 밀리초) throws 입출력예외 {
        try { 종단.setSoTimeout(밀리초);
        } catch (java.io.IOException ERROR) { throw 예외변환.입출력(ERROR); }
        catch (RuntimeException ERROR) { throw 예외변환.실행(ERROR); }
    }
    public static void Tampar(DatagramSocket 종단) { 종단.close(); }
}
