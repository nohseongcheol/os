// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** Comunicasion(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class Comunicasion {
    private Comunicasion() {}
    public static DatagramSocket Verzi(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static void Invia(DatagramSocket 종단, int 창구, String Contenjùo) throws 입출력예외 {
        try {
        Invia(종단, "127.0.0.1", 창구, Contenjùo);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static void Invia(DatagramSocket 종단, String Indariso, int 창구, String Contenjùo) throws 입출력예외 {
        try {
        byte[] 바이트 = 문자.부호화(Contenjùo);
        종단.send(new DatagramPacket(바이트, 바이트.length, InetAddress.getByName(Indariso), 창구));
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] 바이트 = new byte[512]; DatagramPacket 전문 = new DatagramPacket(바이트, 바이트.length); 종단.receive(전문);
        byte[] rexultà = new byte[전문.getLength()]; System.arraycopy(바이트, 0, rexultà, 0, rexultà.length); return 문자.복호화(rexultà);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static void 대기시간(DatagramSocket 종단, int milisegondo) throws 입출력예외 {
        try { 종단.setSoTimeout(milisegondo);
        } catch (java.io.IOException Erore) { throw 예외변환.입출력(Erore); }
        catch (RuntimeException Erore) { throw 예외변환.실행(Erore); }
    }
    public static void Sara_sù(DatagramSocket 종단) { 종단.close(); }
}
