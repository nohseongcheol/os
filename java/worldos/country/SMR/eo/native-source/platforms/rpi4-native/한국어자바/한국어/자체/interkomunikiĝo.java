// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** interkomunikiĝo(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class interkomunikiĝo {
    private interkomunikiĝo() {}
    public static DatagramSocket Malfermu(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static void Sendi(DatagramSocket 종단, int 창구, String enhavo) throws 입출력예외 {
        try {
        Sendi(종단, "127.0.0.1", 창구, enhavo);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static void Sendi(DatagramSocket 종단, String adreso, int 창구, String enhavo) throws 입출력예외 {
        try {
        byte[] bitoko = 문자.부호화(enhavo);
        종단.send(new DatagramPacket(bitoko, bitoko.length, InetAddress.getByName(adreso), 창구));
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] bitoko = new byte[512]; DatagramPacket 전문 = new DatagramPacket(bitoko, bitoko.length); 종단.receive(전문);
        byte[] rezulto = new byte[전문.getLength()]; System.arraycopy(bitoko, 0, rezulto, 0, rezulto.length); return 문자.복호화(rezulto);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static void 대기시간(DatagramSocket 종단, int milisekundo) throws 입출력예외 {
        try { 종단.setSoTimeout(milisekundo);
        } catch (java.io.IOException eraro) { throw 예외변환.입출력(eraro); }
        catch (RuntimeException eraro) { throw 예외변환.실행(eraro); }
    }
    public static void Fermu(DatagramSocket 종단) { 종단.close(); }
}
