// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.سنچار;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = سنچار.ٺاھيو(9431), واپس_قدر = سنچار.ٺاھيو(9432);
        try {
            سنچار.اي_ميل(앞, 9432, "جاوا UDP 한글😀"); System.out.println(سنچار.받기(واپس_قدر));
            byte[] ماخذ = 문자.부호화("회신"); 앞.send(new DatagramPacket(ماخذ, ماخذ.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); واپس_قدر.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(واپس_قدر.getLocalPort());
            واپس_قدر.setSoTimeout(10);
            try { واپس_قدر.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 وقت 초과"); }
            واپس_قدر.close();
            try { واپس_قدر.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 سنچار"); }
        } finally { 앞.close(); واپس_قدر.close(); }
    }
}
