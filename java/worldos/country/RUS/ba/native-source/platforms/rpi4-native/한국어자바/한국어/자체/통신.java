// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** 통신(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class 통신 {
    private 통신() {}
    public static DatagramSocket 열기(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException Хата) { throw 예외변환.입출력(Хата); }
        catch (RuntimeException Хата) { throw 예외변환.실행(Хата); }
    }
    public static void 보내기(DatagramSocket 종단, int 창구, String эстәлек) throws 입출력예외 {
        try {
        보내기(종단, "127.0.0.1", 창구, эстәлек);
        } catch (java.io.IOException Хата) { throw 예외변환.입출력(Хата); }
        catch (RuntimeException Хата) { throw 예외변환.실행(Хата); }
    }
    public static void 보내기(DatagramSocket 종단, String адрес, int 창구, String эстәлек) throws 입출력예외 {
        try {
        byte[] байт = 문자.부호화(эстәлек);
        종단.send(new DatagramPacket(байт, байт.length, InetAddress.getByName(адрес), 창구));
        } catch (java.io.IOException Хата) { throw 예외변환.입출력(Хата); }
        catch (RuntimeException Хата) { throw 예외변환.실행(Хата); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] байт = new byte[512]; DatagramPacket 전문 = new DatagramPacket(байт, байт.length); 종단.receive(전문);
        byte[] һөҙөмтә = new byte[전문.getLength()]; System.arraycopy(байт, 0, һөҙөмтә, 0, һөҙөмтә.length); return 문자.복호화(һөҙөмтә);
        } catch (java.io.IOException Хата) { throw 예외변환.입출력(Хата); }
        catch (RuntimeException Хата) { throw 예외변환.실행(Хата); }
    }
    public static void 대기시간(DatagramSocket 종단, int миллисекунд) throws 입출력예외 {
        try { 종단.setSoTimeout(миллисекунд);
        } catch (java.io.IOException Хата) { throw 예외변환.입출력(Хата); }
        catch (RuntimeException Хата) { throw 예외변환.실행(Хата); }
    }
    public static void Ябыу(DatagramSocket 종단) { 종단.close(); }
}
