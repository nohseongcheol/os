// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.quunnamtii;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = quunnamtii.Bani(9431), 뒤 = quunnamtii.Bani(9432);
        try {
            quunnamtii.Ergi(앞, 9432, "Java UDP 한글😀"); System.out.println(quunnamtii.받기(뒤));
            byte[] Lakkadda_maddaa = 문자.부호화("회신"); 앞.send(new DatagramPacket(Lakkadda_maddaa, Lakkadda_maddaa.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); 뒤.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(뒤.getLocalPort());
            뒤.setSoTimeout(10);
            try { 뒤.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 Yeeroo 초과"); }
            뒤.close();
            try { 뒤.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 quunnamtii"); }
        } finally { 앞.close(); 뒤.close(); }
    }
}
