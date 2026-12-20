// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
/** 통신(通信): IPv4 UDP 전문. 외부 주소는 ڕه_نووس_نرخ 주소를 사용한다. */
public final class 통신 {
    private 통신() {}
    public static DatagramSocket کردنەوە(int دەرگا_نرخ) throws 입출력예외 {
        try { return new DatagramSocket(دەرگا_نرخ);
        } catch (java.io.IOException هەڵە) { throw 예외변환.I_O(هەڵە); }
        catch (RuntimeException هەڵە) { throw 예외변환.جێبەجێکردن_فەرمان(هەڵە); }
    }
    public static void ناردن(DatagramSocket 종단, int دەرگا_نرخ, String ناوەرۆک_نرخ) throws 입출력예외 {
        try {
        ناردن(종단, "127.0.0.1", دەرگا_نرخ, ناوەرۆک_نرخ);
        } catch (java.io.IOException هەڵە) { throw 예외변환.I_O(هەڵە); }
        catch (RuntimeException هەڵە) { throw 예외변환.جێبەجێکردن_فەرمان(هەڵە); }
    }
    public static void ناردن(DatagramSocket 종단, String ناونیشان, int دەرگا_نرخ, String ناوەرۆک_نرخ) throws 입출력예외 {
        try {
        byte[] بایت_نرخ = 문자.부호화(ناوەرۆک_نرخ);
        종단.send(new DatagramPacket(بایت_نرخ, بایت_نرخ.length, InetAddress.getByName(ناونیشان), دەرگا_نرخ));
        } catch (java.io.IOException هەڵە) { throw 예외변환.I_O(هەڵە); }
        catch (RuntimeException هەڵە) { throw 예외변환.جێبەجێکردن_فەرمان(هەڵە); }
    }
    public static String 받기(DatagramSocket 종단) throws 입출력예외 {
        try {
        byte[] بایت_نرخ = new byte[512]; DatagramPacket 전문 = new DatagramPacket(بایت_نرخ, بایت_نرخ.length); 종단.receive(전문);
        byte[] ئەنجام = new byte[전문.getLength()]; System.arraycopy(بایت_نرخ, 0, ئەنجام, 0, ئەنجام.length); return 문자.بێڕەمز_کردن_دەیتا(ئەنجام);
        } catch (java.io.IOException هەڵە) { throw 예외변환.I_O(هەڵە); }
        catch (RuntimeException هەڵە) { throw 예외변환.جێبەجێکردن_فەرمان(هەڵە); }
    }
    public static void 대기시간(DatagramSocket 종단, int 밀리초) throws 입출력예외 {
        try { 종단.setSoTimeout(밀리초);
        } catch (java.io.IOException هەڵە) { throw 예외변환.I_O(هەڵە); }
        catch (RuntimeException هەڵە) { throw 예외변환.جێبەجێکردن_فەرمان(هەڵە); }
    }
    public static void داخستن(DatagramSocket 종단) { 종단.close(); }
}
