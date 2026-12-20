// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** комуникација(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class комуникација {
    private комуникација() {}
    public static DatagramSocket Отвори(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static void Пошаљи(DatagramSocket 종단, int 창구, String Садржај) throws 입출력예외 {
        try {
        Пошаљи(종단, "127.0.0.1", 창구, Садржај);
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static void Пошаљи(DatagramSocket 종단, String Адреса, int 창구, String Садржај) throws 입출력예외 {
        try {
        byte[] бајт = 문자.부호화(Садржај);
        종단.send(new DatagramPacket(бајт, бајт.length, InetAddress.getByName(Адреса), 창구));
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] бајт = new byte[512]; DatagramPacket 전문 = new DatagramPacket(бајт, бајт.length); 종단.receive(전문);
        byte[] ИСХОД = new byte[전문.getLength()]; System.arraycopy(бајт, 0, ИСХОД, 0, ИСХОД.length); return 문자.복호화(ИСХОД);
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static void 대기시간(DatagramSocket 종단, int милисекунда) throws 입출력예외 {
        try { 종단.setSoTimeout(милисекунда);
        } catch (java.io.IOException ГРЕШКА) { throw 예외변환.입출력(ГРЕШКА); }
        catch (RuntimeException ГРЕШКА) { throw 예외변환.실행(ГРЕШКА); }
    }
    public static void Затворен(DatagramSocket 종단) { 종단.close(); }
}
