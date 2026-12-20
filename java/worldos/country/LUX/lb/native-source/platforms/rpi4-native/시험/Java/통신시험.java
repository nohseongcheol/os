// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.Kommunikatioun;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = Kommunikatioun.ariichten(9431), Zeréck_VALUE = Kommunikatioun.ariichten(9432);
        try {
            Kommunikatioun.mailen(앞, 9432, "Java UDP 한글😀"); System.out.println(Kommunikatioun.받기(Zeréck_VALUE));
            byte[] Quell = 문자.부호화("회신"); 앞.send(new DatagramPacket(Quell, Quell.length, InetAddress.getByName("localhost"), 9432));
            byte[] RECEIVED_VALUE = new byte[32]; DatagramPacket 전문 = new DatagramPacket(RECEIVED_VALUE, RECEIVED_VALUE.length); Zeréck_VALUE.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(Zeréck_VALUE.getLocalPort());
            Zeréck_VALUE.setSoTimeout(10);
            try { Zeréck_VALUE.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 TIME_VALUE 초과"); }
            Zeréck_VALUE.close();
            try { Zeréck_VALUE.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 Kommunikatioun"); }
        } finally { 앞.close(); Zeréck_VALUE.close(); }
    }
}
