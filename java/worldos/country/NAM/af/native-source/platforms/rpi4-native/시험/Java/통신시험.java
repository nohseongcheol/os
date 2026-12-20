// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.Kommunikasie;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket voor_VALUE = Kommunikasie.skep(9431), TERUG_VALUE = Kommunikasie.skep(9432);
        try {
            Kommunikasie.e_pos(voor_VALUE, 9432, "Java UDP 한글😀"); System.out.println(Kommunikasie.받기(TERUG_VALUE));
            byte[] Bron = 문자.부호화("회신"); voor_VALUE.send(new DatagramPacket(Bron, Bron.length, InetAddress.getByName("localhost"), 9432));
            byte[] RECEIVED_VALUE = new byte[32]; DatagramPacket 전문 = new DatagramPacket(RECEIVED_VALUE, RECEIVED_VALUE.length); TERUG_VALUE.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(TERUG_VALUE.getLocalPort());
            TERUG_VALUE.setSoTimeout(10);
            try { TERUG_VALUE.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 tyd_VALUE 초과"); }
            TERUG_VALUE.close();
            try { TERUG_VALUE.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 Kommunikasie"); }
        } finally { voor_VALUE.close(); TERUG_VALUE.close(); }
    }
}
