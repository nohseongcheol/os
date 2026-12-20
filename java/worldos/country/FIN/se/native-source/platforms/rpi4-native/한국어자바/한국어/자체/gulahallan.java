// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** gulahallan(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class gulahallan {
    private gulahallan() {}
    public static DatagramSocket Raba(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static void 보내기(DatagramSocket 종단, int 창구, String sisdoallu) throws 입출력예외 {
        try {
        보내기(종단, "127.0.0.1", 창구, sisdoallu);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static void 보내기(DatagramSocket 종단, String 주소, int 창구, String sisdoallu) throws 입출력예외 {
        try {
        byte[] 바이트 = čálamearka.부호화(sisdoallu);
        종단.send(new DatagramPacket(바이트, 바이트.length, InetAddress.getByName(주소), 창구));
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] 바이트 = new byte[512]; DatagramPacket 전문 = new DatagramPacket(바이트, 바이트.length); 종단.receive(전문);
        byte[] boađus = new byte[전문.getLength()]; System.arraycopy(바이트, 0, boađus, 0, boađus.length); return čálamearka.복호화(boađus);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static void 대기시간(DatagramSocket 종단, int millisekunda) throws 입출력예외 {
        try { 종단.setSoTimeout(millisekunda);
        } catch (java.io.IOException Meattáhus) { throw 예외변환.입출력(Meattáhus); }
        catch (RuntimeException Meattáhus) { throw 예외변환.실행(Meattáhus); }
    }
    public static void Gidde(DatagramSocket 종단) { 종단.close(); }
}
