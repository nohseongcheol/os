// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.ئالاقە;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = ئالاقە.ئاچ(9431), ئارقىغا_قىممىتى = ئالاقە.ئاچ(9432);
        try {
            ئالاقە.ئەۋەتمەك(앞, 9432, "Java UDP 한글😀"); System.out.println(ئالاقە.받기(ئارقىغا_قىممىتى));
            byte[] مەنبە = 문자.부호화("회신"); 앞.send(new DatagramPacket(مەنبە, مەنبە.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); ئارقىغا_قىممىتى.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(ئارقىغا_قىممىتى.getLocalPort());
            ئارقىغا_قىممىتى.setSoTimeout(10);
            try { ئارقىغا_قىممىتى.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 زامان 초과"); }
            ئارقىغا_قىممىتى.close();
            try { ئارقىغا_قىممىتى.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 ئالاقە"); }
        } finally { 앞.close(); ئارقىغا_قىممىتى.close(); }
    }
}
