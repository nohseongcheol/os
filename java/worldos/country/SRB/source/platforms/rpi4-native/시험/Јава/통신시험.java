// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import java.net.*;
import 한국어.자체.문자;
import 한국어.자체.комуникација;
public class 통신시험 {
    public static void main(String[] args) throws Exception {
        DatagramSocket 앞 = комуникација.Отвори(9431), НАЗАД_вриједност = комуникација.Отвори(9432);
        try {
            комуникација.послати(앞, 9432, "Јава UDP 한글😀"); System.out.println(комуникација.받기(НАЗАД_вриједност));
            byte[] ИЗВОР = 문자.부호화("회신"); 앞.send(new DatagramPacket(ИЗВОР, ИЗВОР.length, InetAddress.getByName("localhost"), 9432));
            byte[] 받은값 = new byte[32]; DatagramPacket 전문 = new DatagramPacket(받은값, 받은값.length); НАЗАД_вриједност.receive(전문);
            System.out.println(전문.getLength()); System.out.println(전문.getPort()); System.out.println(전문.getAddress().getHostAddress());
            System.out.println(НАЗАД_вриједност.getLocalPort());
            НАЗАД_вриједност.setSoTimeout(10);
            try { НАЗАД_вриједност.receive(전문); } catch (SocketTimeoutException e) { System.out.println("수신 време_вриједност 초과"); }
            НАЗАД_вриједност.close();
            try { НАЗАД_вриједност.receive(전문); } catch (java.io.IOException e) { System.out.println("닫힌 комуникација"); }
        } finally { 앞.close(); НАЗАД_вриједност.close(); }
    }
}
