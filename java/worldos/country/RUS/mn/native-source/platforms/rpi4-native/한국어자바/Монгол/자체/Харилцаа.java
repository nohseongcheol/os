// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Монгол.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** Харилцаа(通信): IPv4 UDP 전문. 외부 주소는 тоо_утга 주소를 사용한다. */
public final class Харилцаа {
    private Харилцаа() {}
    public static DatagramSocket Нээх(int порт_утга) throws 입출력예외 {
        try { return new DatagramSocket(порт_утга);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public static void илгээх(DatagramSocket 종단, int порт_утга, String Агуулга_утга) throws 입출력예외 {
        try {
        илгээх(종단, "127.0.0.1", порт_утга, Агуулга_утга);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public static void илгээх(DatagramSocket 종단, String хаяг, int порт_утга, String Агуулга_утга) throws 입출력예외 {
        try {
        byte[] байт_утга = 문자.부호화(Агуулга_утга);
        종단.send(new DatagramPacket(байт_утга, байт_утга.length, InetAddress.getByName(хаяг), порт_утга));
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] байт_утга = new byte[512]; DatagramPacket 전문 = new DatagramPacket(байт_утга, байт_утга.length); 종단.receive(전문);
        byte[] дүн = new byte[전문.getLength()]; System.arraycopy(байт_утга, 0, дүн, 0, дүн.length); return 문자.шифрийг_задлах_өгөгдөл(дүн);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public static void 대기시간(DatagramSocket 종단, int миллисекунд) throws 입출력예외 {
        try { 종단.setSoTimeout(миллисекунд);
        } catch (java.io.IOException Алдаа) { throw 예외변환.оролт_гаралт(Алдаа); }
        catch (RuntimeException Алдаа) { throw 예외변환.Гүйцэтгэх_команд(Алдаа); }
    }
    public static void Хаах(DatagramSocket 종단) { 종단.close(); }
}
