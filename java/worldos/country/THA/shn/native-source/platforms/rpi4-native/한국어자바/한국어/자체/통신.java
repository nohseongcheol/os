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
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public static void 보내기(DatagramSocket 종단, int 창구, String 내용) throws 입출력예외 {
        try {
        보내기(종단, "127.0.0.1", 창구, 내용);
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public static void 보내기(DatagramSocket 종단, String 주소, int 창구, String 내용) throws 입출력예외 {
        try {
        byte[] ပၢႆႉ = 문자.부호화(내용);
        종단.send(new DatagramPacket(ပၢႆႉ, ပၢႆႉ.length, InetAddress.getByName(주소), 창구));
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] ပၢႆႉ = new byte[512]; DatagramPacket 전문 = new DatagramPacket(ပၢႆႉ, ပၢႆႉ.length); 종단.receive(전문);
        byte[] 결과 = new byte[전문.getLength()]; System.arraycopy(ပၢႆႉ, 0, 결과, 0, 결과.length); return 문자.복호화(결과);
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public static void 대기시간(DatagramSocket 종단, int မီႇလီႇၸႅၵ်ႉၵၢၼ်ႉ) throws 입출력예외 {
        try { 종단.setSoTimeout(မီႇလီႇၸႅၵ်ႉၵၢၼ်ႉ);
        } catch (java.io.IOException ၽိတ်းပိူင်ႈ) { throw 예외변환.입출력(ၽိတ်းပိူင်ႈ); }
        catch (RuntimeException ၽိတ်းပိူင်ႈ) { throw 예외변환.실행(ၽိတ်းပိူင်ႈ); }
    }
    public static void ပိၵ်ႉ(DatagramSocket 종단) { 종단.close(); }
}
