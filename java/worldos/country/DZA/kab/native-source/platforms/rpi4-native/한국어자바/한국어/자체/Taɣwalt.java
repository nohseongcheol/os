// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** Taɣwalt(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class Taɣwalt {
    private Taɣwalt() {}
    public static DatagramSocket Ldi(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static void Azen(DatagramSocket 종단, int 창구, String Agbur) throws 입출력예외 {
        try {
        Azen(종단, "127.0.0.1", 창구, Agbur);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static void Azen(DatagramSocket 종단, String Tansa, int 창구, String Agbur) throws 입출력예외 {
        try {
        byte[] aṭamdan = asekkil.부호화(Agbur);
        종단.send(new DatagramPacket(aṭamdan, aṭamdan.length, InetAddress.getByName(Tansa), 창구));
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] aṭamdan = new byte[512]; DatagramPacket 전문 = new DatagramPacket(aṭamdan, aṭamdan.length); 종단.receive(전문);
        byte[] Agmuḍ = new byte[전문.getLength()]; System.arraycopy(aṭamdan, 0, Agmuḍ, 0, Agmuḍ.length); return asekkil.복호화(Agmuḍ);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static void 대기시간(DatagramSocket 종단, int n_tmilisint) throws 입출력예외 {
        try { 종단.setSoTimeout(n_tmilisint);
        } catch (java.io.IOException Agul) { throw 예외변환.입출력(Agul); }
        catch (RuntimeException Agul) { throw 예외변환.실행(Agul); }
    }
    public static void Mdel(DatagramSocket 종단) { 종단.close(); }
}
