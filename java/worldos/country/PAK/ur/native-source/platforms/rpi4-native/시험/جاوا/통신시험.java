// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import اردو.اپنا.문자;
import اردو.اپنا.통신;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = 통신.کھولیں(9431), واپس_قدر = 통신.کھولیں(9432);
        try {
            통신.بھیجیں(앞, 9432, "جاوا UDP 한글😀"); System.out.println(통신.받기(واپس_قدر));
            byte[] ماخذ_فائل = 문자.부호화("회신"); 앞.send(new DatagramPacket(ماخذ_فائل, ماخذ_فائل.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); واپس_قدر.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(واپس_قدر.getLocalPort());
            واپس_قدر.setSoTimeout(10);
            try { واپس_قدر.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 وقت_قدر 초과"); }
            واپس_قدر.close();
            try { واپس_قدر.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 통신"); }
        } finally { 앞.close(); واپس_قدر.close(); }
    }
}
