// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** Comunicación(通信): IPv4 UDP 전문. 외부 주소는 숫자 주소를 사용한다. */
public final class Comunicación {
    private Comunicación() {}
    public static DatagramSocket Abrir(int 창구) throws 입출력예외 {
        try { return new DatagramSocket(창구);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static void Unviar(DatagramSocket 종단, int 창구, String Conteníu) throws 입출력예외 {
        try {
        Unviar(종단, "127.0.0.1", 창구, Conteníu);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static void Unviar(DatagramSocket 종단, String Señes, int 창구, String Conteníu) throws 입출력예외 {
        try {
        byte[] 바이트 = 문자.부호화(Conteníu);
        종단.send(new DatagramPacket(바이트, 바이트.length, InetAddress.getByName(Señes), 창구));
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] 바이트 = new byte[512]; DatagramPacket 전문 = new DatagramPacket(바이트, 바이트.length); 종단.receive(전문);
        byte[] resultáu = new byte[전문.getLength()]; System.arraycopy(바이트, 0, resultáu, 0, resultáu.length); return 문자.복호화(resultáu);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static void 대기시간(DatagramSocket 종단, int milisegundu) throws 입출력예외 {
        try { 종단.setSoTimeout(milisegundu);
        } catch (java.io.IOException Fallu) { throw 예외변환.입출력(Fallu); }
        catch (RuntimeException Fallu) { throw 예외변환.실행(Fallu); }
    }
    public static void Zarrar(DatagramSocket 종단) { 종단.close(); }
}
