// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import Cymraeg.자체.문자;
import Cymraeg.자체.Cyfathrebu;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = Cyfathrebu.Agor(9431), BACK_VALUE = Cyfathrebu.Agor(9432);
        try {
            Cyfathrebu.anfon(앞, 9432, "Java UDP 한글😀"); System.out.println(Cyfathrebu.받기(BACK_VALUE));
            byte[] FFYNHONNELL = 문자.부호화("회신"); 앞.send(new DatagramPacket(FFYNHONNELL, FFYNHONNELL.length, InetAddress.getByName("localhost"), 9432));
            byte[] RECEIVED_VALUE = new byte[32]; DatagramPacket 전문 = new DatagramPacket(RECEIVED_VALUE, RECEIVED_VALUE.length); BACK_VALUE.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(BACK_VALUE.getLocalPort());
            BACK_VALUE.setSoTimeout(10);
            try { BACK_VALUE.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 TIME_VALUE 초과"); }
            BACK_VALUE.close();
            try { BACK_VALUE.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 Cyfathrebu"); }
        } finally { 앞.close(); BACK_VALUE.close(); }
    }
}
